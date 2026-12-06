/**
 * Transactional Outbox Worker (REM-048 / AGENTS.md Section 4):
 * Polls unpublished outbox_events, enforces idempotent consumer delivery, and marks published_at.
 */
export class TransactionalOutboxWorker {
  constructor({ fetchPendingEvents, publishEvent, markPublished, markFailed } = {}) {
    this.fetchPendingEvents = fetchPendingEvents;
    this.publishEvent = publishEvent;
    this.markPublished = markPublished;
    this.markFailed = markFailed;
    this.deliveredEventIds = new Set();
  }

  async runOnce(batchSize = 50) {
    const events = await this.fetchPendingEvents(batchSize);
    let published = 0;
    let failed = 0;

    for (const evt of events) {
      if (this.deliveredEventIds.has(evt.id)) {
        await this.markPublished(evt.id);
        continue;
      }
      try {
        await this.publishEvent(evt);
        this.deliveredEventIds.add(evt.id);
        await this.markPublished(evt.id);
        published += 1;
      } catch (err) {
        failed += 1;
        if (this.markFailed) {
          await this.markFailed(evt.id, err?.message ?? "Outbox publish failed");
        }
      }
    }
    return { scanned: events.length, published, failed };
  }
}
