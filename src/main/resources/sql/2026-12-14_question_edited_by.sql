-- Auteur et date de la dernière modification du contenu d'une question
-- (Question.editedBy / editedAt). modified_at, lui, est mis à jour par trigger à
-- chaque UPDATE, validation et rejet compris : il ne dit pas qui a modifié.
-- À exécuter une fois sur la base ageofquizz (MySQL 8 / MariaDB), idempotent.
-- edited_by en INT comme user.id.
--
-- Pas de reprise de l'historique (question_review) : un UPDATE sur question
-- déclencherait le trigger question_before_update et remettrait modified_at à
-- maintenant, ce qui fausserait le tri par date de la page de relecture.

SET @has_edited_by := (SELECT COUNT(*) FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'question' AND COLUMN_NAME = 'edited_by');
SET @sql := IF(@has_edited_by = 0,
    'ALTER TABLE question
        ADD COLUMN edited_by INT NULL,
        ADD COLUMN edited_at DATETIME(6) NULL,
        ADD CONSTRAINT fk_question_edited_by FOREIGN KEY (edited_by)
            REFERENCES `user` (id) ON DELETE SET NULL',
    'SELECT 1');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
