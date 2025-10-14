import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ecommerce {
    public static void main(String[] args) {
        //datos de entrada del usuario a traves del teclado
        Scanner entradaUsuario = new Scanner(System.in);

        List<String> nuestrosProductos = creacionDeProductos();

        int opcionUsuario;

        System.out.println("Bienvenido/a a nuestro e-commerce 🛒");

        do {
            System.out.println("""
                    M E N U
                    -------
                    1 - Crear Producto
                    2 - Listar Productos
                    3 - Búsqueda de Productos por nombre
                    4 - Modificar el nombre de un Producto
                    5 - Borrar Producto
                    0 - Finalizar
                    
                    Ingrese su opción:
                    """);
            opcionUsuario = entradaUsuario.nextInt();
            String vaciarBuffer = entradaUsuario.nextLine();

            switch (opcionUsuario) {
                case 1 -> crearProducto(nuestrosProductos, entradaUsuario);
                case 2 -> listarProductos(nuestrosProductos);
                case 3 -> buscarProductoPorNombre(nuestrosProductos, entradaUsuario);
                case 4 -> modificarNombreProducto(nuestrosProductos, entradaUsuario);
                case 5 -> borrarProducto(nuestrosProductos, entradaUsuario);
                case 0 -> {
                    System.out.println("Salida exitosa. Gracias por usar la app!");
                }
                default -> System.out.println("Opciòn invàlida. Ingrese un valor entre 0 y 5");
            }
        } while (opcionUsuario != 0);
    }

    public static void crearProducto(List<String> productos, Scanner entrada) {

        pausa(0);
        System.out.println("CREAR NUEVO PRODUCTO");
        System.out.println("--------------------");
        System.out.print("Ingrese el nombre del nuevo producto: ");
        String nombre = entrada.nextLine();
        System.out.println("confirma la creación del producto: " + nombre + " ? (si)");
        String confirma = entrada.nextLine();
        if (confirma.equalsIgnoreCase("si")) {
            productos.add(nombre);
        }

        System.out.println("el producto: '"+nombre+"' fue creado satisfactoriamente");

        pausa(1);
    }

    public static void listarProductos(List<String> productos) {
        pausa(0);
        System.out.println("=======================================");
        System.out.println("        LISTA DE PRODUCTOS");
        System.out.println("=======================================");

        if (productos == null || productos.isEmpty()) {
            System.out.println("⚠️  No hay productos para mostrar.");
        } else {
            int contador = 1;
            for (String producto : productos) {
                System.out.printf(" %2d. %s%n", contador++, producto);
            }
        }

        System.out.println("=======================================");

        pausa(1);
    }

    public static void buscarProductoPorNombre(List<String> productos, Scanner entrada) {
        pausa(0);
        System.out.println("BUSQUEDA DE PRODUCTOS POR NOMBRE");
        System.out.println("--------------------------------");
        System.out.println("digite el nombre parcial de un producto: ");
        String busqueda = entrada.nextLine();
        List<String> productoEncontrados = new ArrayList<>();

        for (String producto : productos) {
            if (estaIncluido(producto, busqueda)) {
                productoEncontrados.add(producto);
            }
        }

        listarProductos(productoEncontrados);

    }

    public static void modificarNombreProducto(List<String> productos, Scanner entrada) {
        /* vamos a identificar el producto a modificar por su ìndice. El usuario es llavado a otro mètodo
           para que identifique con el nombre al producto a modificar
         */
        pausa(0);
        System.out.println("Modificacion de productos");
        System.out.println("-------------------------");

        int index =  encontrarProducto(productos, entrada);
        if (index == -1 ) {
            System.out.println("No existe el producto que quiere modificar");
            pausa(1);
            return;
        }
        System.out.println("ingrese el nuevo nombre para el producto: '"+ productos.get(index) + "'");
        String nuevoNombre = entrada.nextLine();
        System.out.println("confirma la modificación con el nuevo nombre? (si)");
        String confirma = entrada.nextLine();
        if(confirma.equalsIgnoreCase("si")) {
            productos.set(index, nuevoNombre);
            System.out.println("El producto fue actualizado correctamente con el nuevo nombre");
        }else System.out.println("No se modifica");
        pausa(1);
    }

    public static void borrarProducto(List<String> productos, Scanner entrada) {
        pausa(0);
        System.out.println("ELIMINAR PRODUCTO");
        System.out.println("-----------------");
        int index =  encontrarProducto(productos, entrada);
        if (index == -1) {
            System.out.println("No existe el producto a eliminar");
            pausa(1);
            return;
        }

        System.out.println("Confirme con 'si' el borrado del producto " + productos.get(index));
        String confirmaNombre = entrada.nextLine();
        if (confirmaNombre.equalsIgnoreCase("si")) {
            String prodEliminado = productos.remove(index);
            System.out.println("El producto " + prodEliminado +" ha sido eliminado");
        }else System.out.println("no se elimina");
        pausa(1);
    }

    /* UTILIDADES */
    public static int encontrarProducto (List<String> productos, Scanner entrada) {
        System.out.println("ingrese el nombre del producto (puede ser nombre parcial)");
        String prodAModificar = entrada.nextLine();
        int index = -1;
        int i=0;
        for (String producto : productos) {
            if (estaIncluido(producto, prodAModificar)) {
                System.out.println("el producto que busca es: '" + producto+"'?");
                System.out.println("confirma? (si)");
                String confirma = entrada.nextLine();
                if(confirma.equalsIgnoreCase("si")) {
                    index = i;
                    break;
                }
            }
            i++;
        }
        return index;
    }

    public static boolean estaIncluido(String nombreCompleto, String nombreParcial) {
        String nombreCompletoFormateado = formatoBusqueda(nombreCompleto);

        return nombreCompletoFormateado.contains(formatoBusqueda(nombreParcial));
    }

    public static String formatoBusqueda(String texto) {
        return texto.trim().toLowerCase();

    }

    public static void pausa(int desde) {
        //pausa == 0 no envía mensaje de pulsar enter. Necesario cuando inicia un metodo
        //Asi se borra de la pantalla el menu sin necesidad del mensaje enter para continuar
        Scanner entrada = new Scanner(System.in);
        if (desde == 1) {
            System.out.println("Pulse ENTER para continuar...");
            entrada.nextLine();
        }
        for (int i = 0; i < 15; ++i) {
            System.out.println();
        }

    }

    public static List<String> creacionDeProductos() {
        List<String> productos = new ArrayList<>();

        productos.add("Laptop Lenovo ThinkPad X1 Carbon");
        productos.add("Mouse inalámbrico Logitech MX Master 3");
        productos.add("Teclado mecánico Razer BlackWidow V4");
        productos.add("Monitor LG UltraWide 34 pulgadas");
        productos.add("Smartphone Samsung Galaxy S23 Ultra");
        productos.add("Tablet Apple iPad Pro 12.9\"");
        productos.add("Disco duro externo Seagate 2TB");
        productos.add("Memoria RAM Corsair Vengeance 16GB");
        productos.add("Cargador inalámbrico Belkin Boost Up");
        productos.add("Auriculares Bluetooth Sony WH-1000XM5");

        return productos;
    }
}