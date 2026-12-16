
# Comercial Fácil – Sistema de Gestión de Ventas e Inventario

## Descripción

Comercial Fácil es una aplicación de escritorio desarrollada en Java y MySQL, orientada a la gestión de ventas, productos, inventarios, usuarios y comprobantes comerciales.

El sistema aplica programación orientada a objetos, principios SOLID, patrones de diseño GoF y una arquitectura modular para facilitar la mantenibilidad y ampliación del software.

## Funcionalidades principales

- Inicio de sesión de usuarios.
- Gestión de usuarios y roles.
- Administración de productos.
- Gestión de ventas y detalle de ventas.
- Control de stock.
- Registro de movimientos de inventario.
- Gestión de comprobantes.
- Configuración del sistema.

## Tecnologías utilizadas

| Tecnología | Aplicación |
|---|---|
| Java 23 | Lenguaje de programación |
| Java Swing | Interfaz gráfica |
| MySQL 8.4 | Base de datos relacional |
| JDBC | Conexión y persistencia de datos |
| Apache Maven | Gestión de dependencias y compilación |
| MySQL Connector/J 9.3.0 | Conector de base de datos |
| jBCrypt 0.4 | Dependencia para hashing de contraseñas |
| SQL | Consultas y operaciones de datos |

## Patrones de diseño

El proyecto incorpora seis patrones de diseño, organizados en tres categorías.

### Patrones creacionales

- Singleton: control de instancias únicas.
- Factory: centralización de la creación de objetos.

### Patrones estructurales

- Facade: simplificación de operaciones complejas.
- Proxy: control de acceso a objetos y operaciones.

### Patrones de comportamiento

- Observer: notificación de cambios entre componentes.
- State: gestión del comportamiento según el estado de los objetos.

### Patrón de persistencia

- DAO (Data Access Object): separación del acceso a datos y la lógica de negocio.

## Principios de desarrollo

- Programación orientada a objetos.
- Principios SOLID.
- Separación de responsabilidades.
- Arquitectura modular.
- Bajo acoplamiento.
- Alta cohesión.
- Reutilización de código.

## Organización del proyecto

```text
ComercialFacil/
├── database/
│   └── comercialfacil.sql
├── src/
│   └── main/
│       └── java/
│           └── com/comercialfacil/
│               ├── dao/
│               ├── modelo/
│               ├── patrones/
│               │   ├── facade/
│               │   ├── factory/
│               │   ├── observer/
│               │   ├── proxy/
│               │   ├── singleton/
│               │   └── state/
│               ├── principal/
│               ├── servicio/
│               └── vista/
├── .gitignore
├── pom.xml
└── README.md
```

## Arquitectura del sistema

| Paquete | Responsabilidad |
|---|---|
| dao | Acceso a datos y persistencia |
| modelo | Entidades del dominio |
| patrones | Implementación de patrones de diseño |
| principal | Punto de entrada de la aplicación |
| servicio | Lógica de negocio |
| vista | Interfaces gráficas de usuario |

## Seguridad

El sistema incorpora buenas prácticas de seguridad y gestión de datos:

- Credenciales de MySQL protegidas mediante variables de entorno.
- Consultas parametrizadas mediante PreparedStatement.
- Almacenamiento de hashes de contraseñas.
- Gestión de roles y estados de usuarios.
- Desactivación lógica de cuentas.
- Liberación automática de recursos JDBC.
- Validación de conexión antes de iniciar la aplicación.

## Requisitos del sistema

- JDK 23.
- Apache Maven.
- MySQL Server 8.4.
- Apache NetBeans o IntelliJ IDEA (opcional).
- Git (opcional).

## Instalación y configuración

### 1. Descargar el proyecto

Descargar el repositorio mediante Code > Download ZIP y descomprimirlo en una carpeta local.

### 2. Configurar la base de datos

Importar el archivo:

`database/comercialfacil.sql`

El script contiene la estructura de la base de datos sin registros comerciales ni datos personales.

Importar únicamente en una instalación nueva, ya que contiene instrucciones DROP TABLE.

### 3. Crear el usuario de MySQL

Desde una conexión administrativa de MySQL, crear un usuario local para la aplicación.

```sql
CREATE USER 'comercial_app'@'localhost'
IDENTIFIED BY 'TU_CONTRASENA_SEGURA';

GRANT SELECT, INSERT, UPDATE, DELETE
ON comercialfacildb.*
TO 'comercial_app'@'localhost';
```

Reemplazar TU_CONTRASENA_SEGURA por una contraseña propia.

### 4. Configurar la conexión

| Parámetro | Valor |
|---|---|
| Servidor | localhost |
| Puerto | 3306 |
| Base de datos | ComercialFacilDB |
| Usuario | comercial_app |
| Zona horaria | America/Lima |
| Variable de entorno | COMERCIAL_DB_PASSWORD |

### Windows (PowerShell)

```powershell
$env:COMERCIAL_DB_PASSWORD = "tu_contraseña"
```

### Linux o macOS

```bash
export COMERCIAL_DB_PASSWORD="tu_contraseña"
```

La contraseña debe coincidir con la configurada en MySQL.

En sistemas sensibles a mayúsculas y minúsculas, verificar que el nombre de la base de datos y las tablas coincidan con los utilizados en el código Java.

### 5. Compilar el proyecto

Desde la carpeta principal del proyecto:

```bash
mvn clean package
```

### 6. Ejecutar la aplicación

Desde la misma terminal donde se configuró la variable de entorno:

```bash
mvn exec:java
```

Clase principal:

`com.comercialfacil.principal.ComercialFacil`

También se puede abrir el proyecto Maven desde NetBeans o IntelliJ IDEA y ejecutar la clase principal.


### 7. Acceso inicial

Para probar el sistema, importar el archivo:

`database/datos_demo.sql`

Este script incluye un usuario administrador,
la configuración inicial del comercio y cinco
productos ficticios.

| Credencial | Valor |
|---|---|
| Usuario | admin_demo |
| Contraseña | ComercialDemo2026! |
| Rol | ADMINISTRADOR |

Las credenciales son exclusivamente para
demostraciones en entornos locales.

## Seguridad de contraseñas

El sistema utiliza BCrypt con un factor de costo
de 12 para generar y verificar hashes.

- Longitud mínima de 8 caracteres.
- Longitud máxima de 72 bytes.
- Validación de usuarios duplicados.
- Validación de roles.
- Verificación de cuentas activas.
- Protección de credenciales mediante variables de entorno.

## Contexto académico

Proyecto desarrollado en el curso de Patrones de Diseño de la carrera de Ingeniería de Sistemas e Informática de la Universidad Tecnológica del Perú (UTP).

## Desarrolladora participante

**Aylin Elizabeth Condor Mendez**

- GitHub: https://github.com/Aylin1344
- Universidad Tecnológica del Perú
- Ingeniería de Sistemas e Informática

2026
