# 📘 Configuración Inicial — Spring Boot + PostgreSQL + Docker

## 📌 Archivo `.env`

Este archivo centraliza las variables de entorno del proyecto.

```env
SPRING_PROFILES_ACTIVE=local

DB_URL=jdbc:postgresql://localhost:55432/pagoya_db
DB_USERNAME=postgres
DB_PASSWORD=postgres
```

### 🔹 Explicación rápida
| Variable | Descripción |
|---|---|
| `SPRING_PROFILES_ACTIVE` | Perfil activo de Spring Boot |
| `DB_URL` | URL de conexión a PostgreSQL |
| `DB_USERNAME` | Usuario de la base de datos |
| `DB_PASSWORD` | Contraseña de la base de datos |

---

# 📌 Archivo `compose.yaml`

Permite levantar PostgreSQL y PgAdmin usando Docker.

```yaml
services:
  postgres:
    image: postgres:16
    container_name: pagoya_db
    environment:
      POSTGRES_DB: pagoya_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - '55432:5432'
    volumes:
      - pgdata:/var/lib/postgresql/data

  pgadmin:
    image: dpage/pgadmin4
    container_name: pagoya_pgadmin
    environment:
      PGADMIN_DEFAULT_EMAIL: admin@pagoya.com
      PGADMIN_DEFAULT_PASSWORD: admin
    ports:
      - '8082:80'
    depends_on:
      - postgres

volumes:
  pgdata:
```

---

# 📌 Comandos Docker útiles

## 🔹 Levantar contenedores

```bash
docker compose up -d
```

## 🔹 Detener contenedores

```bash
docker compose down
```

## 🔹 Ver contenedores activos

```bash
docker ps
```

## 🔹 Ver logs

```bash
docker compose logs -f
```

---

# 📌 Archivo `application.properties`

Configuración principal de Spring Boot.

```properties
spring.application.name=prac-pagoya-api
spring.profiles.active=${SPRING_PROFILES_ACTIVE:local}
```

---

# 📌 Archivo `application-local.properties`

Configuración específica para entorno local.

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:55432/pagoya_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.defer-datasource-initialization=true

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

spring.sql.init.mode=always
spring.sql.init.platform=postgres
```

---

# 📌 Explicación de propiedades JPA

| Propiedad | Función |
|---|---|
| `ddl-auto=update` | Actualiza tablas automáticamente |
| `show-sql=true` | Muestra SQL en consola |
| `format_sql=true` | Formatea el SQL |
| `dialect` | Dialecto de PostgreSQL |
| `sql.init.mode=always` | Ejecuta scripts SQL automáticamente |

---

# 🔹 Cómo usar esta plantilla

1. Copiar los archivos al proyecto.
2. Reemplazar los placeholders:
   - `<DB_NAME>`
   - `<USUARIO>`
   - `<CONTRASEÑA>`
   - `<PUERTO>`
3. Ejecutar Docker.
4. Levantar Spring Boot.

---

# 📌 Dependencias Maven

## 🔹 MapStruct (Entity ↔ DTO)

```xml
<dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct</artifactId>
    <version>1.6.3</version>
</dependency>

<dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct-processor</artifactId>
    <version>1.6.3</version>
    <scope>provided</scope>
</dependency>
```

---

## 🔹 Validación de DTOs

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

---

# 📌 Annotation Processor de MapStruct

Agregar dentro de:

```xml
<annotationProcessorPaths>
```

```xml
<path>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct-processor</artifactId>
    <version>1.6.3</version>
</path>
```

---

# 📌 Dependencias recomendadas para APIs REST

## 🔹 Spring Web

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

## 🔹 Spring Data JPA

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

## 🔹 PostgreSQL Driver

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
</dependency>
```

## 🔹 Lombok

```xml
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>
```

---

# 📌 Sincronizar Maven

## IntelliJ IDEA

```text
Click derecho al proyecto
→ Maven
→ Sync Project
```

---

# 📌 Verificar SDK Java

Ir a:

```text
Project Structure → SDK
```

Usar:

```text
Java 21
```

---

# 📘 Spring Data JPA — Consultas Derivadas

Spring genera automáticamente las consultas SQL según el nombre del método.

---

# 1️⃣ Operadores básicos

```java
findById(Long id)

findByEmail(String email)

existsByEmail(String email)

countByRole(Role role)
```

---

# 2️⃣ Condiciones lógicas

```java
findByEmailAndVerified(String email, Boolean verified)

findByEmailOrRoleName(String email, String roleName)
```

---

# 3️⃣ Comparaciones

```java
findByIdGreaterThan(Long id)

findByIdBetween(Long start, Long end)

findByCreatedAtBefore(LocalDate date)
```

---

# 4️⃣ Orden y límite

```java
findTop5ByOrderByCreatedAtDesc()

findFirstByEmailOrderByIdAsc(String email)
```

---

# 5️⃣ Like y búsquedas parciales

```java
findByEmailContaining(String fragment)

findByEmailStartsWith(String prefix)

findByEmailEndsWith(String suffix)
```

---

# 6️⃣ Booleanos

```java
findByVerifiedTrue()

findByVerifiedFalse()
```

---

# 📌 Ejemplo práctico

```java
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByRoleName(String roleName);

    List<User> findTop10ByVerifiedFalseOrderByIdDesc();

    boolean existsByEmailAndVerifiedTrue(String email);
}
```

Spring Data JPA generará automáticamente las consultas SQL.

---

# 📘 Flujo típico en Spring Boot

```text
Controller
   ↓
Service
   ↓
Repository
   ↓
Database
```

---

# 📌 Arquitectura recomendada

```text
src/main/java/com/example/app
│
├── controller
├── service
├── repository
├── entity
├── dto
├── mapper
├── config
└── exception
```

---

# 📘 DTOs y Validaciones

## 🔹 Ejemplo DTO

```java
public class UserRequestDto {

    @NotBlank
    private String name;

    @Email
    private String email;

    @Size(min = 8)
    private String password;
}
```

---

# 📘 MapStruct — Mapper básico

```java
@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserRequestDto dto);

    UserResponseDto toDto(User user);
}
```

---

# 📘 HTTP Status más usados

| Código | Significado |
|---|---|
| `200 OK` | Correcto |
| `201 CREATED` | Recurso creado |
| `400 BAD REQUEST` | Datos inválidos |
| `401 UNAUTHORIZED` | No autenticado |
| `403 FORBIDDEN` | Sin permisos |
| `404 NOT FOUND` | Recurso no encontrado |
| `500 INTERNAL SERVER ERROR` | Error interno |

---

# 📘 Anotaciones importantes de Spring

| Anotación | Uso |
|---|---|
| `@RestController` | Define controlador REST |
| `@RequestMapping` | Ruta base |
| `@GetMapping` | Endpoint GET |
| `@PostMapping` | Endpoint POST |
| `@PutMapping` | Endpoint PUT |
| `@DeleteMapping` | Endpoint DELETE |
| `@Service` | Lógica de negocio |
| `@Repository` | Acceso a datos |
| `@Entity` | Tabla de BD |
| `@Id` | Primary Key |
| `@GeneratedValue` | ID autogenerado |

---

# 📘 Comandos Git útiles

## 🔹 Inicializar repositorio

```bash
git init
```

## 🔹 Agregar cambios

```bash
git add .
```

## 🔹 Commit

```bash
git commit -m "feat: initial setup"
```

## 🔹 Subir cambios

```bash
git push origin main
```

---

# 📘 Buenas prácticas para el examen

## ✅ Siempre verificar

- SDK correcto
- Docker levantado
- Puerto libre
- Dependencias sincronizadas
- Variables `.env`

---

## ✅ Naming recomendado

| Elemento | Convención |
|---|---|
| Clase | PascalCase |
| Variables | camelCase |
| Constantes | UPPER_CASE |
| Endpoints | kebab-case |

---

# 📘 Errores comunes

| Error | Solución |
|---|---|
| `Connection refused` | Docker apagado |
| `Port already in use` | Cambiar puerto |
| `Bean not found` | Falta `@Service` o `@Component` |
| `Table not found` | Revisar `ddl-auto` |
| `Cannot resolve symbol` | Sync Maven |

---

# 📘 Checklist rápido para examen

## 🔹 Backend

- [ ] Docker funcionando
- [ ] PostgreSQL conectado
- [ ] Spring Boot corre
- [ ] Endpoints responden
- [ ] DTOs validados
- [ ] MapStruct funcionando
- [ ] Repository correcto

## 🔹 Base de datos

- [ ] Tablas creadas
- [ ] Relaciones correctas
- [ ] IDs autogenerados

## 🔹 Git

- [ ] Commit realizado
- [ ] Push realizado

