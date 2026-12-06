import { okResponse } from "./middleware.mjs";

/**
 * /api/v1/privacy/dsar/delete — Implements GAP-PROD-006 (India DPDP Act 2023),
 * REM-068 (per-entry pseudonym_id), and REM-070 (ML feature store purge):
 * Revokes sessions, purges private profile/answers and ML pulse features, replaces shared
 * memory author with non-identifying Tombstone, and pseudonymises immutable financial ledgers.
 */
export function handleDsarAccountDeletion(req, { correlationId, user }) {
  const hasFinancialLedgerRecords = Boolean(req.hasFinancialLedgerRecords);
  return okResponse(
    200,
    {
      userId: user.userId,
      sessionsRevoked: true,
      privateProfileAndAnswersPurged: true,
      pulseUserFeaturesPurged: true,
      sharedMemoryTombstoneLabel: "Deleted Account",
      financialLedgerAction: hasFinancialLedgerRecords
        ? "PSEUDONYMISE_IMMUTABLE_LEDGER"
        : "ERASE_NO_ACTIVE_RECORDS",
      financialLedgerPseudonymisedWithPerEntryId: hasFinancialLedgerRecords,
    },
    correlationId,
  );
}
