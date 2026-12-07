# Banking API — reglas para agentes de código

Proyecto didáctico: API bancaria en Java 25, Spring Boot 4.2, Spring Data JPA y H2 en memoria.
Paquete raíz: `gt.edu.cunoc.banking`. Pruebas: `.\mvnw.cmd test` (PowerShell) o `./mvnw test`.

## Objetivo de la refactorización
Combinar Vertical Slice Architecture, puertos y adaptadores (hexagonal), la regla de dependencias de
Clean Architecture y REPR, con decisiones pragmáticas.

## Reglas
1. Un slice por caso de uso: `<modulo>/features/<caso>/web` (Request, Endpoint, Response, WebMapper) y
   `<modulo>/features/<caso>/application` (Command o Query, UseCase, Result).
2. Lo compartido de un módulo vive en `<modulo>/domain`, `<modulo>/application` (puertos de salida en
   `port/out`; eventos en `event`; excepciones en `exception`; modelos de lectura en `readmodel`) y
   `<modulo>/infrastructure` (`persistence`, `notification`, `storage`: un subpaquete por responsabilidad).
3. El dominio (`domain`) es Java puro: sin Spring, sin Jakarta Persistence, sin Jakarta Validation.
4. Los casos de uso (`<Caso>UseCase`) no reciben Requests ni devuelven Responses HTTP, ni usan entidades JPA, `ResponseEntity`,
   `MultipartFile` o `HttpStatus`. Reciben un Command o Query y devuelven un Result o un modelo de lectura.
5. Decisión pragmática: los casos de uso pueden usar `@Service` y `@Transactional`. Solo `GetCustomerUseCase`
   no tiene anotaciones y se registra con `@Bean` en `configuration/BankingConfiguration`.
6. El dominio está separado de la entidad JPA: `<Entidad>JpaEntity` y su mapper viven en
   `infrastructure/persistence`; el adaptador implementa los puertos de salida.
7. Un slice no llama a otro slice. Entre módulos, `accounts` solo puede usar `ICustomerLookup` de `customers`.
8. Los Endpoints solo traducen HTTP (ruta, código de estado, cabeceras) y conservan sus
   `@ExceptionHandler` locales. No crear un manejador global de errores.
9. Se conserva el comportamiento: rutas, códigos HTTP, JSON y mensajes de error. Las pruebas de
   integración HTTP no se modifican.
10. Sin DDD táctico (value objects, agregados, factories), sin Mediator, sin módulos Maven ni
    dependencias nuevas, sin requisitos funcionales nuevos.
11. Los contratos que son interfaces llevan el prefijo `I` (`ICustomerRepository`, `IEmailSender`,
    `ICustomerLookup`). Los repositorios de Spring Data (`<Entidad>JpaRepository`) no lo llevan: son
    detalle del adaptador.

## Forma de trabajo
- Hacer solo el paso pedido; si algo queda fuera, mencionarlo al final en lugar de hacerlo.
- Al terminar: ejecutar las pruebas, listar los archivos creados, modificados y eliminados, e indicar
  cualquier desviación de estas reglas.
- No hacer commits: los hace la persona.
