-- Rollback for 0003_p2_social_portal_finance.sql
DROP POLICY IF EXISTS promises_creator_manage ON promises;
DROP POLICY IF EXISTS stories_author_manage ON stories;
DROP POLICY IF EXISTS posts_author_manage ON social_posts;

DROP TABLE IF EXISTS promises;
DROP TABLE IF EXISTS breakup_settlements;
DROP TABLE IF EXISTS gift_records;
DROP TABLE IF EXISTS financial_expense_shares;
DROP TABLE IF EXISTS financial_expenses;
DROP TABLE IF EXISTS connection_rank_proposals;
DROP TABLE IF EXISTS connections;
DROP TABLE IF EXISTS stories;
DROP TABLE IF EXISTS social_posts;
