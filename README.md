# ShopMS - Gateway Service

API Gateway com autenticação JWT.

## Tecnologias
- Java 17
- Spring Boot 3.3.0
- Spring Cloud Gateway
- JWT

## Como executar
```bash
mvn spring-boot:run
```

## Configuração
- Porta: 8087
- JWT Secret: deve ser igual ao Auth service

## Rotas
- `/api/auth/**` → Auth Service (porta 8084)
- `/api/customers/**` → Customer Service (porta 8085)
- `/api/products/**` → Product Service (porta 8086)
- `/api/purchases/**` → Product Service (porta 8086)

## Segurança
- `POST /api/auth/login` - Público
- `GET /api/customers`, `GET /api/customers/{id}` - Público
- Demais endpoints - Requerem autenticação JWT

## Como usar
1. Faça login: `POST /api/auth/login`
2. Use o token em `Authorization: Bearer <token>`
3. Acesse os endpoints via porta 8087

## Exemplo
```bash
# Login
curl -X POST http://localhost:8087/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Usar token
curl -X GET http://localhost:8087/api/customers \
  -H "Authorization: Bearer <token>"
```