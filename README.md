# Instrucciones para levantar el proyecto

## Requisitos
- Java 17 o superior
- Gradle (wrapper incluido)

## Pasos para levantar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/JeremiasSantacruz/UserLogin
   cd user
   ```
2. Compila el proyecto:
   ```bash
   ./gradlew build
   ```
3. Ejecuta la aplicación:
   ```bash
   ./gradlew bootRun
   ```
   Por defecto, la aplicación se levanta en `http://localhost:8080`.

## Pruebas
Para ejecutar los tests y ver el reporte de cobertura:
```bash
./gradlew test
open build/reports/jacoco/test/html/index.html
```

## Endpoints principales
- `POST /sign-up` — Registro de usuario
- `POST /login` — Login de usuario

---
Las claves se podrian agrgar en variables de entorno, pero no se hicieron para simplificar el ejemplo.
---
# Diagramas UML

## Secuencia: Sign-Up

```mermaid
sequenceDiagram
autonumber
actor C as Cliente
participant W as UserController
participant U as UserSignUpUseCase
participant V as SignUpValidationService
participant J as JWTUseCase
participant E as AESEncryptor
participant M as UserMapper
participant PM as PhonesMapper
participant P as UserRepositoryPort
participant A as UserRepository (Adapter)
participant D as H2 DB

C->>W: POST /sign-up (SignUpDto)
W->>U: signUp(signUpDto)

U->>V: validate(signUpDto)
V-->>U: ok

U->>P: findByEmail(email)
P->>A: findByEmail(email)
A->>D: SELECT ... WHERE email=?
D-->>A: resultado (0 o 1)
A-->>P: Optional<User>
P-->>U: Optional.empty (si no existe)

alt Usuario ya existe
U->>W: throw IllegalArgumentException("El usuario ya existe")
W->>+GlobalExceptionHandler: maneja excepción
GlobalExceptionHandler-->>-C: 409 Conflict\n{ "error":[{timestamp,codigo,detail}] }
else Usuario no existe
U->>J: generateToken()
J-->>U: token

    U->>E: encrypt(plainPassword)
    E-->>U: encryptedPassword

    U->>M: toUser(signUpDto, encryptedPassword, token)
    M-->>U: User

    opt Con teléfonos en la solicitud
      U->>PM: mapear cada PhonesDto a Phones
      PM-->>U: List<Phones>
      U->>U: user.setPhones(phones)
    end

    U->>P: save(user)
    P->>A: save(user)
    A->>D: INSERT User INSERT Phones (FK);
    D-->>A: OK
    A-->>P: User persistido
    P-->>U: User persistido

    U-->>W: SignUpResponseDto
    W-->>C: 201 Created / 200 OK (según política)\nSignUpResponseDto
end
```

## Secuencia: Login

```mermaid
sequenceDiagram
autonumber
actor C as Cliente
participant W as UserController
participant U as LoginUseCase
participant V as SignUpValidationService
participant J as JWTUseCase
participant E as AESEncryptor
participant P as UserRepositoryPort
participant A as UserRepository (Adapter)
participant D as H2 DB

C->>W: POST /login (LoginDto)
W->>U: login(loginDto)

U->>V: validateLogin(loginDto)
V-->>U: ok

U->>P: findByEmail(email)
P->>A: findByEmail(email)
A->>D: SELECT ... WHERE email=?
D-->>A: resultado (0 o 1)
A-->>P: Optional<User>
P-->>U: User (si existe)

alt Usuario no existe
U->>W: throw IllegalArgumentException("Usuario o contraseña inválidos")
W->>+GlobalExceptionHandler: maneja excepción
GlobalExceptionHandler-->>-C: 401 Unauthorized\n{ "error":[{timestamp,codigo,detail}] }
else Usuario existe
U->>E: matches(rawPassword, encryptedPassword)
E-->>U: true/false
alt Contraseña incorrecta
U->>W: throw IllegalArgumentException("Usuario o contraseña inválidos")
W->>+GlobalExceptionHandler: maneja excepción
GlobalExceptionHandler-->>-C: 401 Unauthorized\n{ "error":[{timestamp,codigo,detail}] }
else Contraseña correcta
U->>J: generateToken()
J-->>U: token
U-->>W: LoginResponseDto
W-->>C: 200 OK\nLoginResponseDto
end
end
```
```mermaid
flowchart TB
  %% Estereotipos entre comillas para legibilidad UML
  subgraph Client["Cliente"]
    UI[":UI Web/Mobile"]
  end

  subgraph Web["Capa Web"]
    Controller["UserController <<Controller>>"]
    GlobalEx["GlobalExceptionHandler <<Advice>>"]
  end

  subgraph Application["Capa de Aplicación"]
    UseCase["UserSignUpUseCase <<UseCase>>"]
    Validation["SignUpValidationService <<Service>>"]
    JWT["JWTUseCase <<Service>>"]
    Mapper["UserMapper <<Mapper>>"]
    PhonesMapper["PhonesMapper <<Mapper>>"]
    PortRepo["UserRepositoryPort <<Port>>"]
    Crypto["AESEncryptor <<Component>>"]
  end

  subgraph Domain["Capa de Dominio"]
    EntityUser["User <<Entity>>"]
    EntityPhones["Phones <<Entity>>"]
  end

  subgraph Infra["Infraestructura"]
    AdapterRepo["UserRepository <<Adapter>>"]
    DB[("H2 Database <<DB>>")]
  end

  %% Relaciones
  UI -->|HTTP/JSON| Controller
  Controller -->|SignUpDto| UseCase
  Controller <-->|Errores estandarizados| GlobalEx

  UseCase --> Validation
  UseCase --> JWT
  UseCase --> Crypto
  UseCase --> Mapper
  UseCase --> PhonesMapper
  UseCase --> PortRepo
  UseCase --> EntityUser
  UseCase --> EntityPhones

  PortRepo -->|SPI| AdapterRepo
  AdapterRepo -->|SQL/JPA| DB
```
