# Hotellbokning – REST API

Backend för ett hotell byggt med Spring Boot och Spring Security. Bokningar sparas i minnet medan programmet körs.

## Teknik

Java 17, Spring Boot 4, Spring Security, Bean Validation, JWT (jjwt) och Maven. API:et är testat i Postman.

## Struktur

| Paket | Innehåll |
| --- | --- |
| `model` | `Booking`, `RoomType`, `LoginRequest` |
| `repository` | `BookingRepository` – lagrar bokningar i en lista i minnet |
| `service` | `BookingService` – pris, kapacitet och lediga rum |
| `controller` | `RoomController`, `BookingController`, `AuthController` |
| `security` | `SecurityConfig`, `JwtService`, `JwtFilter` |
| `exception` | Egna exceptions, `ErrorResponse` och `GlobalExceptionHandler` |

## Endpoints

| Metod | Endpoint | Roll | Beskrivning |
| --- | --- | --- | --- |
| POST | `/login` | Alla | Returnerar en JWT-token |
| GET | `/api/rooms` | USER, ADMIN | Rumstyper, pris och antal lediga rum |
| POST | `/api/bookings` | USER, ADMIN | Skapar en bokning |
| GET | `/api/bookings` | ADMIN | Listar alla bokningar |
| DELETE | `/api/bookings/{id}` | ADMIN | Raderar en bokning |

## Användare

| Användarnamn | Lösenord | Roll |
| --- | --- | --- |
| user | user123 | USER |
| admin | admin123 | ADMIN |

Användarna finns bara i minnet och är till för test.

## Rum och priser

| Rumstyp | Pris | Max gäster | Antal rum |
| --- | --- | --- | --- |
| Enkelrum | 500 kr | 1 | 10 |
| Dubbelrum | 1000 kr | 2 | 7 |
| Svit | 2000 kr | 3 | 3 |

## Affärslogik

- `totalPrice` räknas ut i servicen utifrån rumstypen.
- Antal gäster kontrolleras mot rummets kapacitet.
- Lediga rum räknas som totalt antal minus bokade. När en rumstyp är slut kastas `RoomFullyBookedException`, även om andra rumstyper har lediga rum.

## Validering

- `guestName` får inte vara tomt (`@NotBlank`).
- `roomType` måste vara Enkelrum, Dubbelrum eller Svit (`@NotBlank`, `@Pattern`).
- `numberOfGuests` måste vara mellan 1 och 3 (`@Min`, `@Max`).

## Säkerhet

- `/login` kontrollerar användarnamn och lösenord och returnerar en token som gäller i en timme.
- Övriga endpoints kräver headern `Authorization: Bearer <token>`.
- `JwtFilter` kontrollerar token vid varje anrop och sätter användarens roll.
- Lösenorden krypteras med BCrypt och servern sparar ingen session.

## Felhantering

Fel fångas av `GlobalExceptionHandler` (`@RestControllerAdvice`) och returneras som JSON med `timestamp`, `status` och `message`.

| Fel | Status |
| --- | --- |
| `RoomFullyBookedException` | 409 |
| `GuestCapacityException` | 400 |
| `BookingNotFoundException` | 404 |
| Felaktig inmatning (validering) | 400 |
| Fel användarnamn eller lösenord | 401 |