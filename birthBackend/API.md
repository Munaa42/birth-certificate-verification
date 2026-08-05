# Birth Verification Backend API

Base URL: `http://localhost:8080/api`

## Default Accounts

- Admin: `admin@birth.local` / `123456`
- Staff: `staff@birth.local` / `123456`

## Auth

`POST /auth/register`

```json
{
  "fullName": "Citizen Name",
  "email": "citizen@example.com",
  "username": "citizen1",
  "zanId": "ZAN-1001",
  "gender": "male",
  "password": "123456",
  "address": "Zanzibar",
  "role": "USER"
}
```

`POST /auth/login`

```json
{
  "email": "citizen@example.com",
  "password": "123456"
}
```

## Verification

`POST /verifications`

```json
{
  "userId": 1,
  "description": "Birth certificate details",
  "filePath": "content://certificate-image",
  "mimeType": "image/*",
  "url": "content://certificate-image"
}
```

`GET /verifications`

`GET /verifications/user/{userId}`

`GET /verifications/pending`

`PUT /verifications/{id}/review`

```json
{
  "status": "VALID",
  "staffDescription": "Certificate is valid"
}
```
