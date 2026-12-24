# Items REST API

The API is rooted at `/api/items`. Requests and responses use JSON. Each item
has a MongoDB-generated `id`, a required non-blank `name`, and an optional
`description`.

| Method | Path | Result |
| --- | --- | --- |
| `POST` | `/api/items` | Create an item; returns `201 Created` |
| `GET` | `/api/items` | List all items |
| `GET` | `/api/items/{id}` | Fetch an item; returns `404` when absent |
| `PUT` | `/api/items/{id}` | Replace an item; returns `404` when absent |
| `DELETE` | `/api/items/{id}` | Delete an item; returns `204 No Content` or `404` |

Example create request:

```json
{
  "name": "Arrays",
  "description": "Interview practice topic"
}
```
