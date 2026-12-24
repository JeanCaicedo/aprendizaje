# Diagramas y normalización

Los diagramas entidad-relación de práctica están en [`diagramas/`](diagramas) y se abren con [draw.io](https://app.diagrams.net/):

- `GA.drawio`: gabinete de abogados, con asuntos, clientes y procuradores.
- `zoo.drawio`: zoológicos, animales, ubicaciones y presupuesto.

## Primera forma normal (1FN)

- Eliminar los grupos repetidos de las tablas individuales.
- Crear una tabla independiente para cada conjunto de datos relacionados.
- Identificar cada conjunto con una **clave principal**.
- No usar varios campos en una sola tabla para almacenar datos similares.

## Segunda forma normal (2FN)

- Crear tablas independientes para conjuntos de valores que se apliquen a varios registros.
- Relacionar estas tablas mediante **claves externas** (foreign keys).
- Los registros no deben depender de nada que no sea la clave principal.

## Tercera forma normal (3FN)

- Eliminar los campos que no dependan de la clave.
- Los valores que no son parte de la clave no pertenecen a esa tabla.
- Si un grupo de campos puede aplicarse a varios registros, conviene separarlos en su propia tabla.

> En la práctica, aplicar 3FN de forma estricta no siempre es conveniente: muchas tablas pequeñas pueden degradar el rendimiento. Suele aplicarse con criterio, priorizando los datos que cambian con frecuencia.
