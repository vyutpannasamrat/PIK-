import test from "node:test";
import assert from "node:assert/strict";
import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const registryPath = path.resolve(
  __dirname,
  "../../../docs/04_ANALYTICS_AND_RESEARCH/research_to_product_registry.json",
);
const sourceCataloguePath = path.resolve(
  __dirname,
  "../../../docs/04_ANALYTICS_AND_RESEARCH/research_source_catalogue.json",
);

test("PIK Research-to-Product Engine registry is valid, searchable, and excludes AI chatbots/F-25", () => {
  const raw = fs.readFileSync(registryPath, "utf8");
  const registry = JSON.parse(raw);

  assert.equal(registry.engine, "PIK Research-to-Product Engine");
  assert.ok(Array.isArray(registry.records) && registry.records.length >= 12);

  const seenIds = new Set();
  for (const rec of registry.records) {
    assert.match(rec.research_id, /^PIK-PSY-\d{4}$/);
    assert.equal(seenIds.has(rec.research_id), false);
    seenIds.add(rec.research_id);

    assert.ok(Array.isArray(rec.sources) && rec.sources.length > 0);
    assert.ok(rec.evidence?.trim());
    assert.ok(rec.limitations?.trim());
    assert.ok(rec.validation?.trim());
    assert.ok(rec.missing_evidence?.trim());
    assert.ok(Array.isArray(rec.pik_features) && rec.pik_features.length > 0);
    assert.equal(rec.pik_features.includes("F-25"), false);
  }
});

test("Individual Research Source Catalogue extracts all 74 SRC-0001..SRC-0074 records", () => {
  const catalogue = JSON.parse(fs.readFileSync(sourceCataloguePath, "utf8"));
  assert.equal(catalogue.total_sources_extracted, 74);
  assert.equal(catalogue.sources.length, 74);

  const ids = new Set(catalogue.sources.map((s) => s.source_id));
  assert.equal(ids.size, 74);
  assert.ok(ids.has("SRC-0001"));
  assert.ok(ids.has("SRC-0074"));
});
