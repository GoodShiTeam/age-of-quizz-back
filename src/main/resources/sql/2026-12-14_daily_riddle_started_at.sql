-- Départ du chrono de l'énigme du jour (DailyRiddleResult.startedAt) : première
-- ouverture de l'énigme par un joueur connecté. Sert au classement du jour
-- (indices utilisés, puis durée de résolution).
-- À exécuter une fois sur la base ageofquizz (MySQL 8 / MariaDB), idempotent.
-- Les parties existantes gardent started_at NULL : durée inconnue, classées
-- après celles dont la durée est connue, à nombre d'indices égal.

SET @has_started_at := (SELECT COUNT(*) FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'daily_riddle_result' AND COLUMN_NAME = 'started_at');
SET @sql := IF(@has_started_at = 0,
    'ALTER TABLE daily_riddle_result ADD COLUMN started_at DATETIME(6) NULL AFTER updated_at',
    'SELECT 1');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
