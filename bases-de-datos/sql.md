# Apuntes de SQL

Consultas de práctica sobre la base de datos de ejemplo **Northwind**, siguiendo el [curso de SQL de Dalto](https://www.youtube.com/watch?v=DFg1V-rO6Pg).

Para probarlas hace falta una copia de Northwind para SQLite, por ejemplo [jpwhite3/northwind-SQLite3](https://github.com/jpwhite3/northwind-SQLite3), y un visor como [DB Browser for SQLite](https://sqlitebrowser.org/). Los nombres de columnas pueden variar un poco entre versiones: en algunas el precio es `UnitPrice` y no `Price`.

## Comandos DDL (definir la estructura)

Definiendo cómo se almacena la información.

```sql
CREATE DATABASE nombre_bd;   -- crea una nueva base de datos vacía
DROP DATABASE nombre_bd;     -- elimina completamente una base de datos
CREATE TABLE nombre_tabla (id INTEGER PRIMARY KEY); -- crea una tabla donde se almacena la información
ALTER TABLE nombre_tabla ADD COLUMN nombre TEXT;    -- modifica una tabla existente
DROP TABLE nombre_tabla;     -- elimina por completo una tabla existente
```

## Comandos DML (manipular los datos)

```sql
SELECT   -- leer o seleccionar datos
INSERT   -- añadir nuevos datos
UPDATE   -- cambiar datos existentes
DELETE   -- eliminar datos existentes
REPLACE  -- añadir o cambiar datos nuevos o existentes
TRUNCATE -- vaciar todos los datos de una tabla
SET      -- establecer cambios
LIMIT    -- limitar el número de resultados
```

## Cláusula WHERE

Restringe el número de filas afectadas por una consulta `SELECT`, `UPDATE` o `DELETE`. Se puede combinar con operadores lógicos (`AND`, `OR`) y operadores de comparación (`=`, `!=`, `<`, `>`, etc.).

```sql
SELECT * FROM Customers
WHERE Country = 'Germany' AND City = 'Berlin';
```

## DISTINCT vs NOT (!=)

- `DISTINCT`: devuelve valores únicos, sin duplicados.
- `!=` / `NOT`: excluye los registros que cumplen una condición.

## Operadores lógicos

```sql
-- OR: el resultado es verdadero si alguna expresión es verdadera
SELECT * FROM Products WHERE CategoryID = 1 OR CategoryID = 2;

-- AND: el resultado es verdadero si ambas expresiones son verdaderas
SELECT * FROM Orders WHERE CustomerID = 'ALFKI' AND ShipCountry = 'Germany';

-- NOT: filtra registros negando una condición
SELECT * FROM Employees WHERE NOT Country = 'USA';
```

Los operadores lógicos se pueden combinar para construir consultas más específicas.

## Operador BETWEEN

Se usa para comparar dentro de un rango.

```sql
SELECT * FROM Products
WHERE Price BETWEEN 20 AND 30;
```
