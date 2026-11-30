# Ecosistema Fintech de clientes y productos

Proyecto de práctica con Java 21, Spring Boot y Spring Cloud. Se separó la API
original de clientes y cuentas, y se agregaron servicios sencillos para
productos, descubrimiento y configuración.

## Servicios

| Proyecto | Puerto | Para qué sirve |
| --- | ---: | --- |
| `customer-service/` | 8080 | Guarda clientes en MySQL y consulta sus productos con Feign. |
| `product-service/` | 8081 | Administra productos asociados a un cliente. Los ejemplos se guardan en memoria. |
| `eureka-server/` | 8761 | Permite que los servicios se registren y se encuentren por nombre. |
| `config-server/` | 8888 | Lee la configuración de los servicios desde un repositorio Git remoto. |

El recorrido para consultar productos es: el cliente llama a
`customer-service`, Feign busca `product-service` en Eureka y devuelve los
productos asociados al cliente.

## Requisitos

- Java 21
- MySQL en ejecución
- Git
- Maven (se puede usar el wrapper `mvnw.cmd` incluido)

## Configuración remota

El Config Server apunta por defecto a este repositorio remoto:
`https://github.com/juanpablobazan/Entrega_Final.git`, rama `main`, carpeta
`configuracion-remota/`. Para que la configuración centralizada funcione,
primero hay que subir a GitHub los archivos de esa carpeta. El servidor expone
la configuración, por ejemplo, en
`http://localhost:8888/customer-service/default`.

Si se usa otro repositorio, establecer `CONFIG_GIT_URI` antes de iniciar el
Config Server. Para un repositorio privado, también se pueden pasar
`CONFIG_GIT_USERNAME` y `CONFIG_GIT_TOKEN`. No guardar contraseñas en los
archivos: las credenciales de MySQL se pueden pasar como `DB_PASSWORD` y
`DB_USERNAME`.

## Preparar MySQL

Crear la base de datos:

```sql
CREATE DATABASE clientes;
```

La configuración inicial usa `root` sin contraseña. Si MySQL tiene otros datos,
definir `DB_USERNAME`, `DB_PASSWORD` y, si hace falta, `DB_URL` en la terminal
antes de iniciar `customer-service`.

## Iniciar los servicios

Abrir cuatro terminales en la carpeta raíz del repositorio. Iniciar en este
orden y dejar cada proceso ejecutándose:

```powershell
.\mvnw.cmd -f config-server\pom.xml spring-boot:run
```

```powershell
.\mvnw.cmd -f eureka-server\pom.xml spring-boot:run
```

```powershell
.\mvnw.cmd -f product-service\pom.xml spring-boot:run
```

```powershell
.\mvnw.cmd -f customer-service\pom.xml spring-boot:run
```

Si todavía no se publicó la carpeta `configuracion-remota` en GitHub, los
servicios pueden iniciar con la configuración local de respaldo. Para probar
el uso del Config Server, subir primero la carpeta al repositorio remoto y
reiniciar los servicios. La consola de Eureka está en
`http://localhost:8761`.

## Endpoints principales

### Clientes (`customer-service`)

| Método | URL | Acción |
| --- | --- | --- |
| `GET` | `/usuarios` | Lista clientes. |
| `GET` | `/usuarios/{id}` | Busca un cliente. |
| `POST` | `/usuarios/guardar` | Crea un cliente. |
| `PUT` | `/usuarios/editar/{id}` | Actualiza un cliente. |
| `DELETE` | `/usuarios/eliminar/{id}` | Elimina un cliente. |
| `GET` | `/usuarios/{id}/productos` | Devuelve al cliente junto con sus productos usando Feign. |

Ejemplo de cliente para `POST /usuarios/guardar`:

```json
{
  "nombre": "Ana",
  "apellido": "Lopez",
  "dni": "12345678",
  "email": "ana@example.com",
  "saldo": 1500.0
}
```

### Productos (`product-service`)

| Método | URL | Acción |
| --- | --- | --- |
| `GET` | `/productos` | Lista todos los productos. |
| `GET` | `/productos/{id}` | Busca un producto. |
| `GET` | `/productos/cliente/{clienteId}` | Lista productos de un cliente (también lo usa Feign). |
| `POST` | `/productos` | Agrega un producto en memoria. |
| `PUT` | `/productos/{id}` | Actualiza un producto. |
| `DELETE` | `/productos/{id}` | Elimina un producto. |

Ejemplo de producto para `POST /productos`:

```json
{
  "clienteId": 1,
  "nombre": "Tarjeta clásica",
  "tipo": "TARJETA",
  "saldo": 0.0
}
```

Los productos de ejemplo corresponden a los clientes con ID `1` y `2`. Como
están en memoria, al reiniciar `product-service` se vuelven a cargar los
ejemplos.

## Organización y notas de código

- `controllers`: reciben las llamadas REST.
- `services`: contienen las operaciones principales.
- `repositories`: conectan los clientes y cuentas con MySQL mediante JPA.
- `entities`: representan datos guardados en la base.
- `dto` y `mappers`: reciben y devuelven los datos del cliente sin exponer
  directamente la entidad JPA; el mapper convierte en ambos sentidos.
- `clients/ProductoClient`: declara la llamada Feign a `product-service`.
- `exceptions`: convierten errores conocidos en respuestas HTTP.

Las clases nuevas tienen comentarios breves para recordar el objetivo de cada
parte. Los endpoints de clientes y cuentas existentes también mantienen su
documentación Swagger.

## Pruebas y documentación de API

Las pruebas unitarias no requieren iniciar MySQL:

```powershell
.\mvnw.cmd -f customer-service\pom.xml test
.\mvnw.cmd -f product-service\pom.xml test
```

Con `customer-service` iniciado:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI: `http://localhost:8080/v3/api-docs`

## Alcance

La persistencia MySQL existente se usa para los clientes y las cuentas. El
servicio de productos usa una lista en memoria para que el ejemplo de
comunicación entre microservicios sea fácil de ejecutar; cambiarla por una base
de datos sería una mejora opcional. La consigna menciona inteligencia artificial
en sus objetivos, pero no define una función concreta ni un proveedor; por eso
esta versión implementa los servicios y endpoints especificados sin inventar
una integración externa.
