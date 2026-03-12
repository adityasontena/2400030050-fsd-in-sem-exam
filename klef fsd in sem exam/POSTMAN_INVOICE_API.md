# Invoice API – Postman Request Examples

## 1. POST – Add Invoice

**Method:** `POST`  
**URL:** `http://localhost:8080/invoice/add`

**Headers:**
| Key            | Value           |
|----------------|-----------------|
| Content-Type   | application/json |

**Body (raw, JSON):**
```json
{
  "invoiceId": 101,
  "name": "Laptop Purchase",
  "date": "2026-03-12",
  "status": "Paid"
}
```

**Steps in Postman:**
1. Create a new request.
2. Set method to **POST**.
3. Enter URL: `http://localhost:8080/invoice/add`.
4. Go to **Headers** and add `Content-Type: application/json` (or choose **Body → raw → JSON**; Postman often adds this header automatically).
5. Go to **Body** → select **raw** → choose **JSON**.
6. Paste the JSON above and click **Send**.

---

## 2. GET – View All Invoices

**Method:** `GET`  
**URL:** `http://localhost:8080/invoice/viewall`

**Steps in Postman:**
1. Create a new request.
2. Set method to **GET**.
3. Enter URL: `http://localhost:8080/invoice/viewall`.
4. No body required. Click **Send**.

Response will be a JSON array of all invoices, for example:
```json
[
  {
    "invoiceId": 101,
    "name": "Laptop Purchase",
    "date": "2026-03-12",
    "status": "Paid"
  }
]
```

---

**Note:** Start the Spring Boot application (`FsadExamApplication`) and ensure MySQL is running before sending these requests.
