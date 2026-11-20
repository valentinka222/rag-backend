# rag-backend

Бэкенд RAG-ассистента кафедры: каталог учебных материалов и чат.

## Запуск

1. Запустите Docker Desktop и дождитесь статуса «Engine running».
2. Скачайте репозиторий и перейдите в его папку:
   ```bash
   git clone https://github.com/valentinka222/rag-backend.git
   cd rag-backend
   ```
3. Запустите базу и бэкенд:
   ```bash
   docker compose up --build
   ```
4. Когда в логах появится `Started RagBackendApplication`, бэкенд доступен на `http://localhost:8080`.

Остановить: `Ctrl+C` в том же терминале. Остановить и удалить контейнеры (данные в томе сохраняются): `docker compose down`. Удалить контейнеры вместе с базой (при следующем запуске база создастся заново): `docker compose down -v`.

## API

Интерактивная документация: после запуска откройте http://localhost:8080/swagger-ui.html - там описаны все запросы и их можно отправить прямо из браузера.

### Каталог
- `GET /api/materials` - все материалы
- `GET /api/materials?search=текст` - поиск по названию
- `GET /api/materials/{id}` - один материал (404, если не найден)

Пример материала:
```json
{"id": 2, "title": "Элементы линейной алгебры", "subject": "Линейная алгебра", "topic": "Матрицы и действия над ними", "type": "LECTURE", "description": "Основные действия над матрицами", "videoUrl": null}
```
`type`: `LECTURE`, `GUIDE`, `PROBLEM_BOOK`, `CHEAT_SHEET`. Поля `description` и `videoUrl` могут быть `null`.

### Чат
`POST /api/chat`

Запрос:
```json
{"question": "как найти обратную матрицу?", "mode": "explain"}
```
`mode`: `explain` - объяснение, `hint` - подсказка.

Ответ:
```json
{"answer": "текст ответа", "sources": [{"materialId": 2, "title": "Элементы линейной алгебры", "page": 1, "fragment": "..."}]}
```
Пустой вопрос - статус 400. Сейчас ответы даёт заглушка, но формат окончательный.

### CORS
Запросы из браузера разрешены с адресов `http://localhost:5500`, `http://127.0.0.1:5500`, `http://localhost:5173`, `http://localhost:3000`.
