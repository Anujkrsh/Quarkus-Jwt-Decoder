# Quarkus JWT Decoder

A lightweight Quarkus application for decoding JWT tokens.

## Features

- Decode JWT tokens and extract payload claims
- RESTful API endpoint for JWT processing
- Built with Quarkus reactive programming using Mutiny

## API Endpoint

### POST /decode/jwt

Decodes a JWT token and returns the payload claims.

**Request:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

**Response:**
```json
{
  "sub": "1234567890",
  "name": "John Doe",
  "iat": 1516239022
}
```

## Running the Application

```bash
./mvnw quarkus:dev
```

The application will be available at `http://localhost:8080`

## Usage Example

```bash
curl -X POST http://localhost:8080/decode/jwt \
  -H "Content-Type: application/json" \
  -d '{"token": "your-jwt-token-here"}'
```

## Building

```bash
./mvnw package
```

## Tech Stack

- Quarkus
- Jakarta REST
- Mutiny (Reactive Programming)
- Jackson (JSON Processing)