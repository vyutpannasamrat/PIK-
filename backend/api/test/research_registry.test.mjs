import test from "node:test";
import assert from "node:assert/strict";
import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const repoRoot = path.resolve(__dirname, "../../..");
const registryPath = path.join(repoRoot, "docs/04_ANALYTICS_AND_RESEARCH/research_to_product_registry.json");
const sourceCataloguePath = path.join(repoRoot, "docs/04_ANALYTICS_AND_RESEARCH/research_source_catalogue.json");
const featureCatalogPath = path.join(repoRoot, "docs/01_PRODUCT/FEATURE_MASTER_CATALOG.md");

test("PIK Research-to-Product Engine enforces referential integrity, real file paths, and zero F-25/AI", () => {
  const registry = JSON.parse(fs.readFileSync(registryPath, "utf8"));
  const catalogue = JSON.parse(fs.readFileSync(sourceCataloguePath, "utf8"));
  const featureCatalogMd = fs.readFileSync(featureCatalogPath, "utf8");

  const validSourceIds = new Set(catalogue.sources.map((s) => s.source_id));
  const validFeatureIds = new Set([...featureCatalogMd.matchAll(/\*\*(F-\d{2})\*\*/g)].map((m) => m[1]));

  assert.equal(registry.engine, "PIK Research-to-Product Engine");
  assert.ok(Array.isArray(registry.records) && registry.records.length >= 12);

  const seenIds = new Set();
  for (const rec of registry.records) {
    assert.match(rec.research_id, /^PIK-PSY-\d{4}$/);
    assert.equal(seenIds.has(rec.research_id), false);
    seenIds.add(rec.research_id);

    assert.ok(Array.isArray(rec.sources) && rec.sources.length > 0);
    for (const srcId of rec.sources) {
      assert.ok(validSourceIds.has(srcId), `Unknown source ${srcId} in ${rec.research_id}`);
    }

    assert.ok(Array.isArray(rec.pik_features) && rec.pik_features.length > 0);
    assert.equal(rec.pik_features.includes("F-25"), false);
    for (const fId of rec.pik_features) {
      assert.ok(validFeatureIds.has(fId), `Unknown feature ${fId} in ${rec.research_id}`);
    }

    assert.ok(Array.isArray(rec.implementation?.code) && rec.implementation.code.length > 0);
    for (const relPath of rec.implementation.code) {
      const absPath = path.join(repoRoot, relPath);
      assert.ok(fs.existsSync(absPath), `Missing code path ${relPath} referenced by ${rec.research_id}`);
    }

    assert.ok(rec.evidence?.trim());
    assert.ok(rec.limitations?.trim());
    assert.ok(rec.validation?.trim());
    assert.ok(rec.missing_evidence?.trim());
  }
});

test("Individual Research Source Catalogue maps all 74 SRC-0001..0074 entries to apps, features, and honest depth", () => {
  const catalogue = JSON.parse(fs.readFileSync(sourceCataloguePath, "utf8"));
  const featureCatalogMd = fs.readFileSync(featureCatalogPath, "utf8");
  const validFeatureIds = new Set([...featureCatalogMd.matchAll(/\*\*(F-\d{2})\*\*/g)].map((m) => m[1]));

  assert.equal(catalogue.total_sources_extracted, 74);
  assert.equal(catalogue.sources.length, 74);

  const ids = new Set();
  for (const src of catalogue.sources) {
    assert.match(src.source_id, /^SRC-\d{4}$/);
    assert.equal(ids.has(src.source_id), false);
    ids.add(src.source_id);

    assert.equal(src.verification_depth, "CATALOGUE_SUMMARY_ONLY");
    assert.ok(Array.isArray(src.mapped_application_ids) && src.mapped_application_ids.length > 0);
    assert.ok(Array.isArray(src.mapped_feature_ids) && src.mapped_feature_ids.length > 0);
    for (const fId of src.mapped_feature_ids) {
      assert.ok(validFeatureIds.has(fId), `Unknown feature ${fId} in ${src.source_id}`);
    }
    assert.ok(src.application_assessment?.trim());
  }
});
