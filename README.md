# Sistema de Gestión Salmontt - EFT

## Descripción General

Sistema prototipo desarrollado para **Salmontt**, empresa salmonera ubicada en Puerto Montt con más de 15 años de experiencia en producción, procesamiento y exportación de salmón.

El sistema permite administrar empleados, clientes, proveedores, productos y órdenes de compra, aplicando los principios fundamentales de la Programación Orientada a Objetos.

## Autor

- **Nombre:** Fuad Oñate
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Evaluación:** EFT - Semana 9
- **Institución:** DuocUC

## Clases Implementadas

| Clase | Tipo | Descripción |
|-------|------|-------------|
| `Registrable` | Interfaz | Define métodos `registrar()`, `mostrarDatos()`, `getIdentificador()` |
| `ValidacionException` | Excepción | Manejo de errores personalizado |
| `Rut` | Clase | Representa y valida RUT chileno |
| `Direccion` | Clase | Composición para direcciones |
| `Persona` | Abstracta | Clase base con atributos comunes |
| `Empleado` | Hereda Persona | Atributos: cargo, sueldo |
| `Cliente` | Hereda Persona | Atributos: tipo, empresa |
| `Proveedor` | Hereda Persona | Atributos: empresa, rubro |
| `Producto` | Implementa Registrable | Atributos: código, nombre, precio, stock |
| `OrdenDeCompra` | Implementa Registrable | Composición con Cliente y DetalleOrden |

## Principios POO Aplicados

- **Encapsulamiento:** Atributos privados con getters/setters públicos
- **Herencia:** `Persona` → `Empleado`, `Cliente`, `Proveedor`
- **Polimorfismo:** `List<Registrable>` con diferentes tipos, uso de `instanceof`
- **Interfaces:** `Registrable` implementada por todas las entidades
- **Composición:** `Persona` contiene `Rut` y `Direccion`; `OrdenDeCompra` contiene `DetalleOrden`
- **Colecciones:** `ArrayList` y `HashMap` para gestión de datos
- **Excepciones:** `ValidacionException` para validaciones

## Funcionalidades

1. Listar empleados, clientes, proveedores y productos
2. Crear órdenes de compra
3. Buscar registros por RUT (usando HashMap)
4. Mostrar estadísticas del sistema
5. Demostrar polimorfismo con lista de Registrables

## Instrucciones para Ejecutar

### Requisitos
- Java JDK 8 o superior
- NetBeans IDE (recomendado)

### Pasos
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/fos-duoc/SalmonttAppS9.git
   ```
2. Abrir el proyecto en NetBeans
3. Ejecutar la clase principal `SalmnottAppS9.java`

## Estructura del Proyecto

```
SalmnottAppS9/
├── src/
│   └── com/mycompany/salmnottapps9/
│       └── SalmnottAppS9.java
└── README.md
```

## Video Demostrativo

[Enlace al video en Kaltura]
