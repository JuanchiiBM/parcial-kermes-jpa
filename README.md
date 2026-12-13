# Parcial Kermés Tecnológica - Punto 2B

Este repo es la persistencia en JPA del punto 2B del segundo parcial de Diseño de Sistemas.
El punto da un fragmento del diagrama de clases del Servicio III (Partidas y Puntajes) y pide el DER resultante y las anotaciones JPA de cada clase.
Acá está resuelto en código: solo las entidades mapeadas, sin services, controllers ni front.

## Stack

Java 21, Spring Boot 4.0.5, Spring Data JPA (Hibernate), PostgreSQL 16 y Lombok.

## Cómo levantarlo

```bash
docker compose up -d      # Postgres en el puerto 5499
mvn spring-boot:run       # Hibernate crea las tablas y termina
```


## Decisiones

- **Partida duplicada:** `codigo_local` tiene una restricción UNIQUE. Si la terminal reenvía la misma partida, trae el mismo UUID y la base rechaza el segundo insert.
- **Herencia de Juego:** JOINED. Juego tiene los campos comunes y cada subclase tiene su tabla (`juego_arcade`, `juego_preguntas`) con solo sus campos. La PK de cada subtabla es `juego_id`, que también es FK a `juego.id` (`@PrimaryKeyJoinColumn`), así que un juego tiene como mucho una fila en cada subtabla y no quedan columnas nulas que no le corresponden. Para leer un juego completo hay que hacer un join, y es el costo que acepto a cambio de que cada tabla tenga solo lo suyo.
- **JugadorRef:** es embebido (`+@Embeddable`). Es una referencia al visitante del Servicio I, que está en otra base, así que no puede ser una FK.
- **ReglaPuntaje:** no es entidad. Es una estrategia sin estado, se guarda como texto en `juego.regla` con un `AttributeConverter` y al leer se vuelve a armar el objeto.
- **EstadoSincronizacion:** `@Enumerated(EnumType.STRING)`, para que reordenar el enum no rompa los datos.
- **Logros:** `@ManyToMany` con tabla intermedia `partida_logro`, con UNIQUE (partida_id, logro_id).
- El atributo `resultado` está tachado en el enunciado, por eso no se mapea.

## DER

```mermaid
erDiagram
    TERMINAL ||--o{ PARTIDA : ""
    JUEGO ||--o{ PARTIDA : ""
    PARTIDA ||--o{ PARTIDA_LOGRO : ""
    LOGRO ||--o{ PARTIDA_LOGRO : ""
    JUEGO ||--o| JUEGO_ARCADE : ""
    JUEGO ||--o| JUEGO_PREGUNTAS : ""

    PARTIDA {
        bigint id PK
        uuid codigo_local UK
        bigint terminal_id FK
        bigint juego_id FK
        bigint jugador_pasaporte_id
        varchar jugador_codigo_qr
        varchar jugador_apodo
        timestamp inicio
        timestamp fin
        integer puntaje
        varchar estado_sync
    }
    TERMINAL {
        bigint id PK
        varchar codigo UK
        bigint stand_id
        varchar stand_nombre
        timestamp ultima_sincronizacion
    }
    JUEGO {
        bigint id PK
        varchar nombre
        bigint stand_id
        varchar stand_nombre
        varchar color_hex
        integer puntaje_maximo
        varchar regla
    }
    JUEGO_ARCADE {
        bigint juego_id PK, FK
        integer vidas
        double velocidad_inicial
    }
    JUEGO_PREGUNTAS {
        bigint juego_id PK, FK
        integer cantidad_preguntas
        integer segundos_por_pregunta
    }
    LOGRO {
        bigint id PK
        varchar nombre UK
        varchar descripcion
        integer puntos_extra
    }
    PARTIDA_LOGRO {
        bigint partida_id FK
        bigint logro_id FK
    }
```

## Cambios respecto del DER que entregué en el parcial

Este DER no es el mismo que hice en el parcial. Corrigiendo la foto me fui dando cuenta de errores, y los arreglé acá:

- **Partida no tenía `juego_id`.** El diagrama dice que cada partida es de un juego, y en mi DER Partida no apuntaba a Juego. Sin eso no se puede saber a qué juego corresponde una partida.
- **La herencia estaba mal armada.** La hice JOINED, que está bien, pero cada subtabla tenía su propio `id` como PK y además un `juego_id` FK sin UNIQUE. Así la base dejaba cargar varias filas de `juego_arcade` para el mismo juego, o sea que la relación quedaba 1 a N cuando tiene que ser 1 a 0..1. En JOINED la subtabla no lleva id propio: su PK es la misma FK al padre. Corregido así.
- **`stand_id` estaba marcado como FK en Terminal y en Juego.** No hay tabla Stand en este servicio: los stands son del Servicio II, que tiene otra base. La columna `stand_id` (junto con `stand_nombre`) queda, pero sin FK.
- **Tabla `Regla`.** ReglaPuntaje es una interfaz con tres implementaciones sin atributos. Hacerla tabla obliga a que sean entidades sin datos. La consigna pide converters, y es lo que corresponde acá: una columna `regla` en Juego.
- **`codigo` de Partida era `bigint`.** En el diagrama `codigoLocal` es un UUID, así que la columna es `uuid`.
- **`fec_inicio` tenía DEFAULT now().** La terminal registra la partida sin conexión y la sincroniza después, así que `now()` sería la hora de sincronización y no la de inicio. Lo saqué.
- **`fec_fin` y `puntaje` eran NOT NULL.** Una partida en curso todavía no tiene fin ni puntaje, así que pueden ser nulos.

Lo que sí estaba bien y quedó igual: la tabla intermedia `partida_logro` con UNIQUE (partida, logro), el UNIQUE en el código de la partida para no registrarla dos veces, los datos del jugador como columnas de Partida, y `stand_id` + `stand_nombre` en Terminal y Juego para referenciar el stand del otro servicio.
