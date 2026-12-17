# Security Notes — AutoLoc API

## Route Ordering (`SecurityFilterChain`)
In `SecurityConfig`, `/api/admin/**` is configured before `/api/**` because Spring Security evaluates request matchers in declaration order:
1. `/api/public/**` -> `permitAll()`
2. `/api/admin/**` -> `hasRole("ADMIN")`
3. `/api/**` -> `hasAnyRole("USER", "ADMIN")`
4. `anyRequest()` -> `authenticated()`

If `/api/**` were placed above `/api/admin/**`, any request to `/api/admin/**` by a `USER` or `ADMIN` would match the broader `/api/**` rule first, bypassing the `ADMIN`-only check.

## `401 Unauthorized` vs. `403 Forbidden`
* **401 Unauthorized:** The client is not authenticated (missing credentials, bad Basic Auth header, or invalid password), such as an anonymous request to `/api/hello` or `/api/admin/report`.
* **403 Forbidden:** The client is authenticated (for example, `student` with role `USER`), but does not have sufficient privilege for the requested resource, such as `student` calling `GET /api/admin/report`.

## Password Encoding (`BCrypt`)
Passwords are encoded with `BCryptPasswordEncoder` instead of stored in plain text so raw credentials are never kept in memory or configuration. BCrypt applies a per-password random salt and a configurable work factor, making rainbow-table lookups and brute-force guessing much slower.

## In-Memory Users vs. Production MySQL Storage
`InMemoryUserDetailsManager` (`student` / `student123` with `USER`, `admin` / `admin123` with `ADMIN`) is convenient for local lab testing without database setup, but it resets on restart, lacks dynamic user/role management, and keeps classroom credentials in code.

To load users and roles from MySQL in a real application:
* Create `users` and `roles` (or `authorities`) tables and JPA entities/repositories.
* Implement a custom `UserDetailsService` that queries MySQL and maps stored roles to `GrantedAuthority` instances (`ROLE_USER`, `ROLE_ADMIN`).
* Keep `BCryptPasswordEncoder` for verifying hashed passwords stored in the database, and externalize secrets/environment variables rather than committing credentials.
