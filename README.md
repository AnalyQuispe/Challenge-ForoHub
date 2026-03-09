# 📌 ForoHub API

API REST desarrollada con **Spring Boot** para la gestión de un foro. Permite registrar usuarios, autenticarse mediante **JWT (JSON Web Token)** y realizar operaciones CRUD sobre los **tópicos** del foro.

El sistema implementa **Spring Security** para proteger los endpoints y utiliza **BCrypt** para la encriptación de contraseñas.

---

# 🚀 Tecnologías utilizadas

- Java 25
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- MySQL
- BCrypt Password Encoder
- Insomnia para pruebas de API

---

# 📂 Estructura del proyecto

```
src
 └── main
     └── java
         └── com.foroHub.Api
             ├── config
             │    ├── SecurityConfigurations.java
             │    └── SecurityFilter.java
             │
             ├── Controller
             │    ├── AutenticacionController.java
             │    └── TopicoController.java
             │
             ├── dto
             │    ├── DatosActualizarTopico.java
             │    ├── DatosAutenticacionUsuario.java
             │    ├── DatosListarTopicos.java
             │    └── DatosRegistroTopico.java
             │
             ├── Model
             │    ├── Curso.java
             │    ├── Respuesta.java
             │    ├── Topico.java
             │    └── Usuario.java
             │
             ├── Repository
             │    ├── CursoRepository.java
             │    ├── TopicoRepository.java
             │    └── UsuarioRepository.java
             │
             └── Service
                  ├── AutenticacionService.java
                  ├── TokenService.java
                  └── TopicoService.java
```

---

# 🔐 Autenticación

La API utiliza **JWT (JSON Web Token)** para la autenticación.

### Flujo de autenticación

1. El usuario inicia sesión con su correo y contraseña.
2. El servidor valida las credenciales.
3. Si son correctas, se genera un **token JWT**.
4. El cliente debe enviar ese token en cada petición protegida.

---

# 🔑 Login

### Endpoint

```
POST /login
```

### Body

```json
{
  "usuario": "correo@email.com",
  "contrasena": "123456"
}
```

### Respuesta

```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

# 🪪 Uso del Token

Para acceder a los endpoints protegidos se debe enviar el token en el **Header**.

```
Authorization: Bearer TOKEN
```

Ejemplo:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

# 📚 Endpoints de la API

## 🧾 Registrar tópico

```
POST /topicos
```

### Body

```json
{
  "titulo": "Error en Spring Boot",
  "mensaje": "No puedo conectar con la base de datos",
  "curso": "Spring Boot"
}
```

---

## 📄 Listar tópicos

```
GET /topicos
```

Retorna todos los tópicos registrados.

---

## ✏ Actualizar tópico

```
PUT /topicos/{id}
```

### Body

```json
{
  "titulo": "Nuevo titulo",
  "mensaje": "Mensaje actualizado"
}
```

---

## ❌ Eliminar tópico

```
DELETE /topicos/{id}
```

---

# 🔑 Seguridad

El proyecto implementa:

- Spring Security
- JWT Token
- BCrypt Password Encoder
- Filtros personalizados de autenticación

### Características

- Protección de endpoints
- Autenticación stateless
- Encriptación segura de contraseñas
- Validación de token en cada request

---

# ⚙ Configuración del proyecto

## 1️⃣ Clonar repositorio

```
git clone https://github.com/tu-usuario/forohub-api.git
```

---

## 2️⃣ Configurar base de datos

Editar el archivo `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost/forohub
spring.datasource.username=root
spring.datasource.password=123456

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 3️⃣ Ejecutar aplicación

Desde terminal:

```
mvn spring-boot:run
```

O desde tu IDE favorito (IntelliJ, VS Code, Eclipse).

---

# 🧪 Pruebas de la API

Puedes probar los endpoints usando:

- Insomnia

### Flujo recomendado

1. Registrar usuario
2. Realizar login
3. Copiar el token generado
4. Usar el token en el header `Authorization`

---

# 👨‍💻 Autor

Desarrollado por **Garlet Analy Quispe Bejar**

Proyecto realizado como práctica de **Spring Boot + Spring Security + JWT**.
