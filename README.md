# bioskop-api

Backend sederhana sistem Kasir dan Customer Bioskop menggunakan Spring Boot, PostgreSQL, JWT, dan RBAC.

## Teknologi

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Authentication
- PostgreSQL
- Maven
- Lombok

## Database

Buat database PostgreSQL:

```sql
CREATE DATABASE bioskop_db;
```

Atur username/password PostgreSQL di:

```text
src/main/resources/application.properties
```

Default:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bioskop_db
spring.datasource.username=postgres
spring.datasource.password=
```

## Run

```bash
mvn spring-boot:run
```

## Akun Seeder

### ADMIN

```json
{
  "email": "admin@bioskop.com",
  "password": "password123"
}
```

### KASIR

```json
{
  "email": "kasir@bioskop.com",
  "password": "password123"
}
```

## Login

```bash
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"email":"admin@bioskop.com","password":"password123"}'
```

Response login berisi `token`, `email`, `role`, dan `name`.

## Catatan Security

- `/api/auth/register` dan `/api/auth/login` publik.
- `/api/customers/**` publik supaya customer bisa dibuat tanpa JWT.
- `GET /api/films/**` dan `GET /api/jadwal/**` publik.
- `POST`, `PUT`, `DELETE` film dan jadwal hanya `ADMIN`.
- `/api/transaksi/**` dan `/api/tiket/**` hanya `ADMIN` dan `KASIR`.
- `/api/users/**` hanya `ADMIN`.

## Contoh Create Transaksi

```bash
curl -X POST http://localhost:8080/api/transaksi -H "Content-Type: application/json" -H "Authorization: Bearer TOKEN_KAMU" -d '{
  "customerId": 1,
  "jadwalTayangId": 1,
  "jumlahTiket": 2,
  "nomorKursi": ["A1", "A2"],
  "metodePembayaran": "CASH",
  "statusTransaksi": "BERHASIL"
}'
```

Jika transaksi `BERHASIL`, sistem otomatis:

- menghitung `totalHarga = hargaTiket * jumlahTiket`,
- membuat tiket sesuai jumlah tiket,
- membuat `kodeTiket` unik,
- mengurangi `jumlahKursi` pada jadwal tayang.
