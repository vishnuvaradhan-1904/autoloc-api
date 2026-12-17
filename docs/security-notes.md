# Spring Security Notes — AutoLoc (`fr.ece.autoloc`)

## Route Rule Ordering
- Spring Security evaluates `.requestMatchers(...)` rules in declaration order and applies the first match.
- `/api/admin/**` must be declared before `/api/**` because `/api/**` is broader and would otherwise match `/api/admin/**` requests and allow `USER` accounts through without an `ADMIN` role check.

## 401 Unauthorized vs. 403 Forbidden
- `401 Unauthorized` means the caller is unauthenticated (missing or invalid credentials).
- `403 Forbidden` means the caller is authenticated (valid credentials), but lacks the required authority/role (for example, `student` with role `USER` calling `/api/admin/report`).

## Why Passwords Use BCrypt
- `BCryptPasswordEncoder` hashes passwords using a per-user random salt and an intentional work factor, making rainbow-table lookups and fast brute-force guessing much harder than plain text or fast unsalted hashes.

## In-Memory Users vs. Production / MySQL
- `InMemoryUserDetailsManager` is convenient for local lab exercises and quick verification, but users are hardcoded, lost on restart, and not centrally managed.
- To load users and roles from MySQL in production, implement a JPA `User` entity (with username, BCrypt password hash, enabled flag, and roles/authorities), a Spring Data JPA repository, and a custom `UserDetailsService` (or `AuthenticationProvider`) backed by the database.
