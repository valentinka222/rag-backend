CREATE TABLE IF NOT EXISTS materials (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    subject     VARCHAR(100),
    topic       VARCHAR(100),
    type        VARCHAR(30),
    description TEXT,
    video_url   VARCHAR(500),
    file_name   VARCHAR(255)
);

INSERT INTO materials (title, subject, topic, type, description) VALUES
('Математический анализ-3 семестр Лекция 2', 'Математический анализ',
 'Числовые ряды с положительными членами', 'LECTURE', 'Исследование на сходимость положительных рядов'),
('Элементы линейной алгебры', 'Линейная алгебра',
 'Матрицы и действия над ними', 'LECTURE', 'Основные действия над матрицами');