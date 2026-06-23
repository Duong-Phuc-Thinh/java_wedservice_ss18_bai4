# Bai 4 - Quan ly tai khoan va phan quyen dong

## Chay project

```bash
mvnw.cmd spring-boot:run
```

## Tai khoan mau

Mat khau cua tat ca tai khoan mau: `123456`

- `admin@milktea.com` - `ROLE_ADMIN`
- `staff@milktea.com` - `ROLE_STAFF`
- `customer@milktea.com` - `ROLE_USER`

## API

- `POST /api/auth/register`: dang ky customer moi.
- `POST /api/auth/login`: dang nhap, nhan access token va refresh token.
- `GET /api/users/me`: user da dang nhap xem thong tin ban than.
- `PUT /api/users/{id}/role`: chi `ROLE_ADMIN` duoc cap nhat role cua user khac.

Body cap nhat role:

```json
{
  "role": "ROLE_STAFF"
}
```

Chap nhan `ROLE_USER`, `ROLE_STAFF`, `ROLE_ADMIN` hoac dang ngan `USER`, `STAFF`, `ADMIN`.

Header cho API can xac thuc:

```http
Authorization: Bearer <accessToken>
```
