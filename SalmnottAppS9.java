package com.mycompany.salmnottapps9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Sistema de Gestion Salmontt - EFT
 * Desarrollo Orientado a Objetos I
 * @author Fuad Onate
 */
public class SalmnottAppS9 {
    
    // Colecciones del sistema
    private static List<Empleado> empleados = new ArrayList<>();
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Proveedor> proveedores = new ArrayList<>();
    private static List<Producto> productos = new ArrayList<>();
    private static List<OrdenDeCompra> ordenes = new ArrayList<>();
    private static Map<String, Registrable> registroGeneral = new HashMap<>();
    private static List<Registrable> todosRegistrables = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   SISTEMA DE GESTION SALMONTT - EFT");
        System.out.println("   Desarrollo Orientado a Objetos I");
        System.out.println("============================================\n");
        
        cargarDatosPrueba();
        
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1: listarEmpleados(); break;
                case 2: listarClientes(); break;
                case 3: listarProveedores(); break;
                case 4: listarProductos(); break;
                case 5: crearOrdenDeCompra(); break;
                case 6: listarOrdenes(); break;
                case 7: buscarPorRut(); break;
                case 8: mostrarEstadisticas(); break;
                case 9: demostrarPolimorfismo(); break;
                case 0: continuar = false; break;
                default: System.out.println("Opcion no valida");
            }
            
            if (continuar) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }
        System.out.println("\nGracias por usar el Sistema Salmontt!");
    }
    
    private static void cargarDatosPrueba() {
        System.out.println("Cargando datos de prueba...\n");
        
        try {
            // Crear empleados
            empleados.add(new Empleado("Juan", "Perez", "12345678-5", "Gerente General", 2500000));
            empleados.add(new Empleado("Maria", "Gonzalez", "11111111-1", "Jefa Produccion", 1800000));
            empleados.add(new Empleado("Pedro", "Silva", "22222222-2", "Supervisor", 1200000));
            
            // Crear clientes
            clientes.add(new Cliente("Roberto", "Sanchez", "14567890-3", "MAYORISTA", "Distribuidora Sur"));
            clientes.add(new Cliente("Carmen", "Fuentes", "13579246-8", "EXPORTADOR", "Pacific Foods"));
            clientes.add(new Cliente("Luis", "Ramirez", "24681357-1", "MINORISTA", "Pescaderia Don Luis"));
            
            // Crear proveedores
            proveedores.add(new Proveedor("Jorge", "Mendez", "10111213-1", "Alimentos Marinos SA", "ALIMENTOS"));
            proveedores.add(new Proveedor("Patricia", "Rojas", "14151617-1", "Equipos Industriales", "EQUIPOS"));
            
            // Crear productos
            productos.add(new Producto("SAL001", "Salmon Atlantico Fresco", 12500, 500));
            productos.add(new Producto("SAL002", "Salmon Coho Fresco", 11000, 350));
            productos.add(new Producto("SAL003", "Salmon Congelado", 10500, 800));
            productos.add(new Producto("SAL004", "Salmon Ahumado Premium", 18500, 200));
            
            // Registrar en colecciones
            for (Empleado e : empleados) {
                e.registrar();
                registroGeneral.put(e.getIdentificador(), e);
                todosRegistrables.add(e);
            }
            for (Cliente c : clientes) {
                c.registrar();
                registroGeneral.put(c.getIdentificador(), c);
                todosRegistrables.add(c);
            }
            for (Proveedor p : proveedores) {
                p.registrar();
                registroGeneral.put(p.getIdentificador(), p);
                todosRegistrables.add(p);
            }
            for (Producto p : productos) {
                p.registrar();
                registroGeneral.put(p.getIdentificador(), p);
                todosRegistrables.add(p);
            }
            
            System.out.println("\nDatos cargados correctamente!");
            System.out.println("Total registros: " + todosRegistrables.size());
            
        } catch (ValidacionException e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
        }
    }
    
    private static void mostrarMenu() {
        System.out.println("\n========== MENU PRINCIPAL ==========");
        System.out.println("1. Listar Empleados");
        System.out.println("2. Listar Clientes");
        System.out.println("3. Listar Proveedores");
        System.out.println("4. Listar Productos");
        System.out.println("5. Crear Orden de Compra");
        System.out.println("6. Listar Ordenes");
        System.out.println("7. Buscar por RUT");
        System.out.println("8. Estadisticas");
        System.out.println("9. Demostrar Polimorfismo");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }
    
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void listarEmpleados() {
        System.out.println("\n===== EMPLEADOS =====");
        for (Empleado e : empleados) {
            System.out.println(e);
        }
        System.out.println("Total: " + empleados.size());
    }
    
    private static void listarClientes() {
        System.out.println("\n===== CLIENTES =====");
        for (Cliente c : clientes) {
            System.out.println(c);
        }
        System.out.println("Total: " + clientes.size());
    }
    
    private static void listarProveedores() {
        System.out.println("\n===== PROVEEDORES =====");
        for (Proveedor p : proveedores) {
            System.out.println(p);
        }
        System.out.println("Total: " + proveedores.size());
    }
    
    private static void listarProductos() {
        System.out.println("\n===== PRODUCTOS =====");
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("Total: " + productos.size());
    }
    
    private static void crearOrdenDeCompra() {
        System.out.println("\n===== CREAR ORDEN =====");
        
        System.out.println("Seleccione cliente:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i).getNombreCompleto());
        }
        System.out.print("Opcion: ");
        int idx = leerOpcion() - 1;
        
        if (idx < 0 || idx >= clientes.size()) {
            System.out.println("Cliente no valido");
            return;
        }
        
        try {
            OrdenDeCompra orden = new OrdenDeCompra("2024-12-22", clientes.get(idx));
            
            boolean agregar = true;
            while (agregar) {
                System.out.println("\nProductos:");
                for (int i = 0; i < productos.size(); i++) {
                    System.out.println((i + 1) + ". " + productos.get(i));
                }
                System.out.print("Producto (0=terminar): ");
                int pIdx = leerOpcion() - 1;
                
                if (pIdx == -1) {
                    agregar = false;
                } else if (pIdx >= 0 && pIdx < productos.size()) {
                    System.out.print("Cantidad: ");
                    int cant = leerOpcion();
                    if (cant > 0) {
                        orden.agregarProducto(productos.get(pIdx), cant);
                        System.out.println("Agregado!");
                    }
                }
            }
            
            if (orden.getCantidadItems() > 0) {
                orden.registrar();
                ordenes.add(orden);
                todosRegistrables.add(orden);
                System.out.println("\n" + orden.mostrarDatos());
            }
        } catch (ValidacionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void listarOrdenes() {
        System.out.println("\n===== ORDENES =====");
        if (ordenes.isEmpty()) {
            System.out.println("No hay ordenes.");
            return;
        }
        for (OrdenDeCompra o : ordenes) {
            System.out.println(o);
        }
    }
    
    private static void buscarPorRut() {
        System.out.println("\n===== BUSCAR POR RUT =====");
        System.out.print("RUT: ");
        String rut = scanner.nextLine().trim();
        
        Registrable r = registroGeneral.get(rut);
        if (r != null) {
            System.out.println("\n" + r.mostrarDatos());
        } else {
            System.out.println("No encontrado.");
        }
    }
    
    private static void mostrarEstadisticas() {
        System.out.println("\n===== ESTADISTICAS =====");
        System.out.println("Empleados: " + empleados.size());
        System.out.println("Clientes: " + clientes.size());
        System.out.println("Proveedores: " + proveedores.size());
        System.out.println("Productos: " + productos.size());
        System.out.println("Ordenes: " + ordenes.size());
        
        int sueldos = 0;
        for (Empleado e : empleados) sueldos += e.getSueldoBase();
        System.out.println("Total Sueldos: $" + String.format("%,d", sueldos));
        
        int stock = 0, valor = 0;
        for (Producto p : productos) {
            stock += p.getStock();
            valor += p.getStock() * p.getPrecioUnitario();
        }
        System.out.println("Stock Total: " + stock);
        System.out.println("Valor Inventario: $" + String.format("%,d", valor));
    }
    
    private static void demostrarPolimorfismo() {
        System.out.println("\n===== POLIMORFISMO =====");
        for (Registrable r : todosRegistrables) {
            System.out.print("ID: " + r.getIdentificador() + " -> ");
            if (r instanceof Empleado) System.out.println("EMPLEADO");
            else if (r instanceof Cliente) System.out.println("CLIENTE");
            else if (r instanceof Proveedor) System.out.println("PROVEEDOR");
            else if (r instanceof Producto) System.out.println("PRODUCTO");
            else if (r instanceof OrdenDeCompra) System.out.println("ORDEN");
        }
        System.out.println("Total: " + todosRegistrables.size());
    }
}

// ========== INTERFAZ REGISTRABLE ==========
interface Registrable {
    void registrar();
    String mostrarDatos();
    String getIdentificador();
}

// ========== EXCEPCION PERSONALIZADA ==========
class ValidacionException extends Exception {
    public ValidacionException(String msg) { super(msg); }
}

// ========== CLASE RUT ==========
class Rut {
    private String numero;
    private char dv;
    
    public Rut(String rutCompleto) throws ValidacionException {
        if (rutCompleto == null || rutCompleto.isEmpty()) {
            throw new ValidacionException("RUT vacio");
        }
        String limpio = rutCompleto.replace(".", "").replace("-", "").toUpperCase();
        this.dv = limpio.charAt(limpio.length() - 1);
        this.numero = limpio.substring(0, limpio.length() - 1);
    }
    
    public String getRutCompleto() { return numero + "-" + dv; }
    
    @Override
    public String toString() { return getRutCompleto(); }
}

// ========== CLASE DIRECCION ==========
class Direccion {
    private String calle;
    private String numero;
    private String ciudad;
    
    public Direccion(String calle, String numero, String ciudad) throws ValidacionException {
        if (calle == null || calle.isEmpty()) throw new ValidacionException("Calle vacia");
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
    }
    
    @Override
    public String toString() { return calle + " " + numero + ", " + ciudad; }
}

// ========== CLASE ABSTRACTA PERSONA ==========
abstract class Persona implements Registrable {
    private String nombre;
    private String apellido;
    private Rut rut;
    private String telefono;
    private String email;
    private Direccion direccion;
    
    public Persona(String nombre, String apellido, String rutStr) throws ValidacionException {
        if (nombre == null || nombre.isEmpty()) throw new ValidacionException("Nombre vacio");
        if (apellido == null || apellido.isEmpty()) throw new ValidacionException("Apellido vacio");
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = new Rut(rutStr);
        this.telefono = "";
        this.email = "";
    }
    
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public Rut getRut() { return rut; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
    
    @Override
    public void registrar() {
        System.out.println("Registrado: " + getNombreCompleto());
    }
    
    @Override
    public String getIdentificador() { return rut.getRutCompleto(); }
    
    public abstract String getTipo();
    
    @Override
    public String toString() {
        return getTipo() + ": " + getNombreCompleto() + " | RUT: " + rut;
    }
}

// ========== CLASE EMPLEADO ==========
class Empleado extends Persona {
    private String cargo;
    private int sueldoBase;
    
    public Empleado(String nombre, String apellido, String rut, String cargo, int sueldo) 
            throws ValidacionException {
        super(nombre, apellido, rut);
        if (cargo == null || cargo.isEmpty()) throw new ValidacionException("Cargo vacio");
        if (sueldo < 0) throw new ValidacionException("Sueldo negativo");
        this.cargo = cargo;
        this.sueldoBase = sueldo;
    }
    
    public String getCargo() { return cargo; }
    public int getSueldoBase() { return sueldoBase; }
    
    @Override
    public String getTipo() { return "EMPLEADO"; }
    
    @Override
    public String mostrarDatos() {
        return "=== EMPLEADO ===\nNombre: " + getNombreCompleto() + 
               "\nRUT: " + getRut() + "\nCargo: " + cargo + 
               "\nSueldo: $" + String.format("%,d", sueldoBase);
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo + " | $" + String.format("%,d", sueldoBase);
    }
}

// ========== CLASE CLIENTE ==========
class Cliente extends Persona {
    private String tipoCliente;
    private String empresa;
    private int comprasAcumuladas;
    
    public Cliente(String nombre, String apellido, String rut, String tipo, String empresa) 
            throws ValidacionException {
        super(nombre, apellido, rut);
        this.tipoCliente = tipo;
        this.empresa = empresa;
        this.comprasAcumuladas = 0;
    }
    
    public String getTipoCliente() { return tipoCliente; }
    public String getEmpresa() { return empresa; }
    public void agregarCompra(int monto) { comprasAcumuladas += monto; }
    
    @Override
    public String getTipo() { return "CLIENTE"; }
    
    @Override
    public String mostrarDatos() {
        return "=== CLIENTE ===\nNombre: " + getNombreCompleto() + 
               "\nRUT: " + getRut() + "\nTipo: " + tipoCliente + 
               "\nEmpresa: " + empresa;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | " + tipoCliente + " | " + empresa;
    }
}

// ========== CLASE PROVEEDOR ==========
class Proveedor extends Persona {
    private String empresa;
    private String rubro;
    
    public Proveedor(String nombre, String apellido, String rut, String empresa, String rubro) 
            throws ValidacionException {
        super(nombre, apellido, rut);
        this.empresa = empresa;
        this.rubro = rubro;
    }
    
    @Override
    public String getTipo() { return "PROVEEDOR"; }
    
    @Override
    public String mostrarDatos() {
        return "=== PROVEEDOR ===\nContacto: " + getNombreCompleto() + 
               "\nRUT: " + getRut() + "\nEmpresa: " + empresa + 
               "\nRubro: " + rubro;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | " + empresa + " | " + rubro;
    }
}

// ========== CLASE PRODUCTO ==========
class Producto implements Registrable {
    private String codigo;
    private String nombre;
    private int precioUnitario;
    private int stock;
    
    public Producto(String codigo, String nombre, int precio, int stock) throws ValidacionException {
        if (codigo == null || codigo.isEmpty()) throw new ValidacionException("Codigo vacio");
        if (nombre == null || nombre.isEmpty()) throw new ValidacionException("Nombre vacio");
        if (precio < 0) throw new ValidacionException("Precio negativo");
        if (stock < 0) throw new ValidacionException("Stock negativo");
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precio;
        this.stock = stock;
    }
    
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getPrecioUnitario() { return precioUnitario; }
    public int getStock() { return stock; }
    
    @Override
    public void registrar() { System.out.println("Producto: " + codigo + " - " + nombre); }
    
    @Override
    public String mostrarDatos() {
        return "=== PRODUCTO ===\nCodigo: " + codigo + "\nNombre: " + nombre + 
               "\nPrecio: $" + String.format("%,d", precioUnitario) + "\nStock: " + stock;
    }
    
    @Override
    public String getIdentificador() { return codigo; }
    
    @Override
    public String toString() {
        return "[" + codigo + "] " + nombre + " | $" + String.format("%,d", precioUnitario) + " | Stock: " + stock;
    }
}

// ========== CLASE ORDEN DE COMPRA ==========
class OrdenDeCompra implements Registrable {
    private static int contador = 1000;
    private int numeroOrden;
    private String fecha;
    private Cliente cliente;
    private List<DetalleOrden> detalles;
    private String estado;
    
    public static class DetalleOrden {
        private Producto producto;
        private int cantidad;
        
        public DetalleOrden(Producto producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }
        
        public int getSubtotal() { return cantidad * producto.getPrecioUnitario(); }
        
        @Override
        public String toString() {
            return "  - " + producto.getNombre() + " x " + cantidad + " = $" + String.format("%,d", getSubtotal());
        }
    }
    
    public OrdenDeCompra(String fecha, Cliente cliente) throws ValidacionException {
        if (cliente == null) throw new ValidacionException("Cliente nulo");
        this.numeroOrden = ++contador;
        this.fecha = fecha;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        this.estado = "PENDIENTE";
    }
    
    public void agregarProducto(Producto p, int cant) {
        detalles.add(new DetalleOrden(p, cant));
    }
    
    public int getTotal() {
        int total = 0;
        for (DetalleOrden d : detalles) total += d.getSubtotal();
        return total;
    }
    
    public int getCantidadItems() { return detalles.size(); }
    
    @Override
    public void registrar() { System.out.println("Orden #" + numeroOrden + " creada"); }
    
    @Override
    public String mostrarDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ORDEN #").append(numeroOrden).append(" ===\n");
        sb.append("Fecha: ").append(fecha).append("\n");
        sb.append("Cliente: ").append(cliente.getNombreCompleto()).append("\n");
        sb.append("Detalle:\n");
        for (DetalleOrden d : detalles) sb.append(d).append("\n");
        sb.append("TOTAL: $").append(String.format("%,d", getTotal()));
        return sb.toString();
    }
    
    @Override
    public String getIdentificador() { return "OC-" + numeroOrden; }
    
    @Override
    public String toString() {
        return "Orden #" + numeroOrden + " | " + cliente.getNombreCompleto() + " | $" + String.format("%,d", getTotal());
    }
}
