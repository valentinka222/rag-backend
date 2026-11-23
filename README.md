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
Добавление, загрузка файла и удаление материалов (`POST /api/materials`, `POST /api/materials/{id}/file`, `DELETE /api/materials/{id}`) доступны только админу. 
Авторизация HTTP Basic: заголовок `Authorization: Basic <base64 от "логин:пароль">`, в JavaScript — `"Basic " + btoa("admin:admin123")`. 
Логин и пароль для разработки: `admin` / `admin123`. Без авторизации эти запросы возвращают `401`. Остальные запросы открыты для всех.

### Каталог
- `GET /api/materials` - все материалы
- `GET /api/materials?search=текст` - поиск по названию
- `GET /api/materials/{id}` - один материал (404, если не найден)
- `POST /api/materials/{id}/file` - загрузить PDF к материалу (multipart/form-data, файл в поле `file`, до 50 МБ)
- `GET /api/materials/{id}/file` - открыть PDF материала в браузере; `#page=3` в конце адреса открывает нужную страницу

Пример материала:
```json
{
   "id": 2, 
   "title": "Элементы линейной алгебры", 
   "subject": "Линейная алгебра", 
   "topic": "Матрицы и действия над ними", 
   "type": "LECTURE", 
   "description": "Основные действия над матрицами", 
   "videoUrl": null, 
   "fileName": "2.pdf", 
   "fileUrl": "/api/materials/2/file"
}
```
`type`: `LECTURE`, `GUIDE`, `PROBLEM_BOOK`, `CHEAT_SHEET`. 
Поля `description` и `videoUrl` могут быть `null`.
`fileName` и `fileUrl` равны `null`, если у материала нет файла. Для ссылки на PDF используйте `fileURL`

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
Пустой вопрос - статус 400. Сейчас ответы дает заглушка, но формат окончательный.

### CORS
Запросы из браузера разрешены с адресов `http://localhost:5500`, `http://127.0.0.1:5500`, `http://localhost:5173`, `http://localhost:3000`.

## Возможные проблемы

- **Порт 8080 занят.** Остановите программу, которая его использует (например, другой запущенный бэкенд), и запустите снова.
- **После обновления репозитория бэкенд падает с ошибкой про столбец в базе.** Структура базы изменилась, а старая база осталась. Пересоздайте ее: `docker compose down -v`, затем `docker compose up --build`.