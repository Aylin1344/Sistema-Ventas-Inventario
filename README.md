
# Comercial Fácil – Sistema de Gestión de Ventas e Inventario

## Descripción

Comercial Fácil es un sistema de gestión empresarial desarrollado en Java y MySQL, orientado a la administración de ventas, productos e inventarios.

El proyecto aplica programación orientada a objetos, principios SOLID y patrones de diseño GoF, con el objetivo de mejorar la mantenibilidad, escalabilidad y organización del software.

## Tecnologías utilizadas

- Java 23
- MySQL
- JDBC
- Apache Maven
- MySQL Connector/J 9.3.0
- jBCrypt 0.4
- Programación orientada a objetos
- Principios SOLID
- Patrones de diseño GoF

## Patrones de diseño implementados

El sistema incorpora seis patrones de diseño GoF,
distribuidos en tres categorías, con el objetivo de
reducir el acoplamiento, mejorar la mantenibilidad
y facilitar la ampliación del software.

### Patrones creacionales

- **Singleton:** Control de instancias únicas.
- **Factory:** Centralización de la creación de objetos.

### Patrones estructurales

- **Facade:** Simplificación de operaciones complejas
  mediante una interfaz unificada.
- **Proxy:** Control de acceso a objetos y operaciones.

### Patrones de comportamiento

- **Observer:** Notificación automática de cambios
  entre componentes del sistema.
- **State:** Gestión del comportamiento de los objetos
  según su estado.

## Arquitectura del sistema

El proyecto presenta una organización modular
basada en la separación de responsabilidades.

| Paquete | Responsabilidad |
|---|---|
| dao | Acceso a datos y persistencia |
| modelo | Entidades del dominio |
| patrones | Implementación de patrones GoF |
| principal | Punto de entrada del sistema |
| servicio | Lógica de negocio |
| vista | Interfaz gráfica de usuario |

## Principios de desarrollo

- Programación orientada a objetos.
- Principios SOLID.
- Separación de responsabilidades.
- Bajo acoplamiento.
- Alta cohesión.
- Reutilización de código.
- Arquitectura modular.

## Persistencia y acceso a datos

El sistema utiliza MySQL como gestor de base de datos
y JDBC para la comunicación entre la aplicación y
la base de datos.

La capa de persistencia se organiza mediante el
patrón DAO (Data Access Object), separando el acceso
a datos de la lógica de negocio.

### Módulos de acceso a datos

- Gestión de productos.
- Gestión de ventas y detalle de ventas.
- Gestión de usuarios.
- Gestión de comprobantes.
- Movimientos de inventario.
- Configuración del sistema.

## Configuración de la base de datos

El sistema utiliza MySQL mediante JDBC.

| Parámetro | Valor |
|---|---|
| Servidor | localhost |
| Puerto | 3306 |
| Base de datos | ComercialFacilDB |
| Usuario | comercial_app |
| Zona horaria | America/Lima |
| Variable de entorno | COMERCIAL_DB_PASSWORD |

### Seguridad de credenciales

La contraseña de la base de datos se obtiene mediante
la variable de entorno COMERCIAL_DB_PASSWORD, evitando
almacenar credenciales sensibles en el código fuente.

### Configuración en Windows (PowerShell)

```powershell
$env:COMERCIAL_DB_PASSWORD = "tu_contraseña"
```

### Configuración en Linux o macOS

```bash
export COMERCIAL_DB_PASSWORD="tu_contraseña"
```

La contraseña configurada debe coincidir con la del
usuario comercial_app en MySQL.

La aplicación debe ejecutarse desde la misma terminal
o desde un entorno que tenga configurada esta variable.

## Base de datos

El sistema utiliza MySQL 8.4 como gestor de base
de datos relacional y JDBC para la persistencia
de información.

La base de datos ComercialFacilDB está compuesta
por siete tablas:

- usuario
- producto
- venta
- detalleventa
- comprobante
- movimientoinventario
- configuracion

### Características

- Claves primarias y foráneas.
- Integridad referencial.
- Restricciones CHECK.
- Control de stock y precios.
- Cálculo automático de subtotales.
- Gestión de roles de usuario.
- Control de estados de ventas.
- Almacenamiento de hashes de contraseñas.

### Script SQL

La estructura de la base de datos se encuentra en:

`database/comercialfacil.sql`

El script contiene únicamente la estructura de
la base de datos, sin información personal ni
registros comerciales.

Importar únicamente en una instalación nueva,
ya que contiene instrucciones DROP TABLE.

## Organización del proyecto

| Paquete | Responsabilidad |
|---|---|
| dao | Acceso a datos |
| modelo | Entidades del sistema |
| patrones | Patrones de diseño |
| principal | Inicio de la aplicación |
| servicio | Lógica de negocio |
| vista | Interfaz de usuario |

## Contexto académico

Proyecto desarrollado en el curso de Patrones de Diseño de la carrera de Ingeniería de Sistemas e Informática de la Universidad Tecnológica del Perú (UTP).

## Desarrolladora participante

Aylin Elizabeth Condor Mendez

2026
