# Distributed Login Detector

A Spring Boot application to detect suspicious distributed logins based on user IP addresses.

## Features

- ✅ JWT-based Authentication
- ✅ Redis-based IP session tracking
- ✅ Suspicious login detection
- ✅ Swagger UI for API docs
- ✅ Docker-ready for deployment
- ✅ Postman collection included

## Run with Docker

```
docker build -t login-detector .
docker run -p 8080:8080 login-detector
```

## Swagger UI

Visit: `http://localhost:8080/swagger-ui.html` or `/swagger-ui/index.html`

## Postman

Import the collection from `postman/DistributedLoginDetection.postman_collection.json`

## Notes

- Default database: PostgreSQL
- Redis is used to cache last login IPs
- Replace `admin/admin123` with a real hashed user in your DB
