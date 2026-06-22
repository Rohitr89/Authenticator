# Authenticator
JWT-secured Spring Boot backend with custom auth filter chain — credential validation, signed token issuance with expiry, and per-request SecurityContext propagation for protected endpoints. Built to demonstrate production-grade authentication patterns, not tutorial boilerplate.


## Why this exists
Most JWT tutorials stop at "generate a token." This project handles 
What actually breaks in production: token expiry enforcement, 
rejection of invalid credentials at the auth boundary (not the 
controller), and SecurityContext propagation so downstream services 
know who's making the request without re-validating every time.

## What it does
- Stateless JWT auth (login issues signed token w/ expiry; bad creds → 401, no token)
- Custom OncePerRequestFilter validates signature + expiry on every protected request
- SecurityContext-based request-scoped user context for downstream access

## Tech
Spring Boot, Spring Security, JWT, [DB], [whatever]
