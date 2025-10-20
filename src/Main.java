import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

  static Scanner entrada = new Scanner(System.in);
  static ArrayList<Producto> productos = new ArrayList<>();
  static ArrayList<Pedido> pedidos = new ArrayList<>();

  public static void main(String[] args) {
    ArrayList<Producto> productosDB = ListadoDeIndumentaria();
    int idProximo = productosDB.size() + 1;
    int opcionElegida;

    System.out.println("\u001B[36m==============================================");
    System.out.println(" ⭐ BIENVENIDOS A THE SUPER STORE ⭐");
    System.out.println("==============================================\u001B[0m");

    while (true) {
      mostrarMenu();
      System.out.print("👉 Indique el N° de la opción a ejecutar: ");

      while (!entrada.hasNextInt()) {
        System.out.println("❌ Por favor, ingrese un número válido.");
        entrada.next();
      }
      opcionElegida = entrada.nextInt();
      entrada.nextLine();

      switch (opcionElegida) {
        case 1 -> {
          crearProducto(idProximo, productosDB);
          idProximo++;
        }
        case 2 -> listarProductos(productosDB);
        case 3 -> buscarProductoPorNombre(productosDB);
        case 4 -> editarProducto(productosDB);
        case 5 -> eliminarProducto(productosDB);
        case 6 -> crearPedido(productosDB);
        case 7 -> listarPedidos();
        case 0 -> {
          System.out.println("\n👋 ¡Gracias por usar THE SUPER STORE! Hasta pronto.");
          return;
        }
        default -> System.out.println("⚠ Opción inválida. Intente nuevamente.");
      }
    }
  }

  public static void mostrarMenu() {
    System.out.println("""
                
                \u001B[33m================ MENÚ PRINCIPAL ================\u001B[0m
                1️⃣  Crear Producto
                2️⃣  Listar Productos
                3️⃣  Buscar Producto
                4️⃣  Editar Producto
                5️⃣  Borrar Producto
                6️⃣  Hacer un Pedido
                7️⃣  Listar Pedidos
                0️⃣  Finalizar Programa
                ==============================================
                """);
  }

  public static void crearProducto(int id, ArrayList<Producto> productos) {
    System.out.println("\n🆕 CREAR NUEVO PRODUCTO");
    System.out.print("Ingrese nombre del producto: ");
    String nombre = entrada.nextLine().trim();

    System.out.print("Ingrese precio del producto: ");
    double precio = entrada.nextDouble();

    System.out.print("Ingrese stock disponible: ");
    int stock = entrada.nextInt();
    entrada.nextLine();

    if (nombre.isEmpty()) {
      System.out.println("❌ El nombre no puede estar vacío.");
    } else {
      productos.add(new Producto(id, nombre, precio, stock));
      System.out.println("✅ Producto agregado exitosamente con ID: " + id);
    }

    mostrarContadorDeProductos(productos);
    pausa();
  }

  public static void listarProductos(ArrayList<Producto> productos) {
    System.out.println("\n📋 LISTA DE PRODUCTOS");
    System.out.println("-------------------------------------------------");

    if (productos.isEmpty()) {
      System.out.println("⚠ No hay productos para mostrar.");
    } else {
      for (Producto producto : productos) {
        System.out.println(producto);
      }
    }

    System.out.println("-------------------------------------------------");
    mostrarContadorDeProductos(productos);
    pausa();
  }

  public static void buscarProductoPorNombre(ArrayList<Producto> productos) {
    System.out.print("\n🔍 Ingrese nombre de producto a buscar: ");
    String busqueda = entrada.nextLine();
    ArrayList<Producto> productosEncontrados = new ArrayList<>();

    for (Producto producto : productos) {
      if (estaIncluido(producto.nombre, busqueda)) {
        productosEncontrados.add(producto);
      }
    }

    if (productosEncontrados.isEmpty()) {
      System.out.println("❌ No se encontraron productos que coincidan con: " + busqueda);
      pausa();
    } else {
      listarProductos(productosEncontrados);
    }
  }

  public static void editarProducto(List<Producto> productos) {
    Producto producto = obtenerProductoPorId(productos);
    if (producto == null) {
      System.out.println("❌ Producto no encontrado.");
      pausa();
      return;
    }

    System.out.printf("✏ Producto seleccionado: %s%n", producto.nombre);
    System.out.print("Ingrese el nuevo nombre (ENTER para dejar igual): ");
    String nuevoNombre = entrada.nextLine().trim();

    System.out.print("Ingrese nuevo precio (actual " + producto.precio + "): ");
    double nuevoPrecio = entrada.nextDouble();

    System.out.print("Ingrese nuevo stock (actual " + producto.stock + "): ");
    int nuevoStock = entrada.nextInt();
    entrada.nextLine();

    if (!nuevoNombre.isEmpty()) producto.nombre = nuevoNombre;
    producto.precio = nuevoPrecio;
    producto.stock = nuevoStock;

    System.out.println("✅ Producto actualizado correctamente.");
    mostrarContadorDeProductos(productos);
    pausa();
  }

  public static void eliminarProducto(List<Producto> productos) {
    Producto producto = obtenerProductoPorId(productos);
    if (producto == null) {
      System.out.println("❌ No se encontró el producto con el ID indicado.");
      pausa();
      return;
    }

    System.out.printf("🗑 Producto a eliminar: %s%n", producto.nombre);
    System.out.print("¿Confirma la eliminación? (s/n): ");
    String confirmacion = entrada.nextLine();

    if (confirmacion.equalsIgnoreCase("s")) {
      productos.remove(producto);
      System.out.println("✅ Producto eliminado correctamente.");
    } else {
      System.out.println("❎ Operación cancelada.");
    }

    mostrarContadorDeProductos(productos);
    pausa();
  }

  public static void crearPedido(ArrayList<Producto> productos) {
    if (productos.isEmpty()) {
      System.out.println("⚠️ No hay productos disponibles para hacer un pedido.");
      pausa();
      return;
    }

    Pedido nuevoPedido = new Pedido();

    while (true) {
      System.out.println("\n🛒 CREACIÓN DE PEDIDO");
      listarProductos(productos);

      System.out.print("\nIngrese el ID del producto que desea agregar (0 para finalizar): ");
      while (!entrada.hasNextInt()) {
        System.out.println("❌ Por favor, ingrese un número válido.");
        entrada.next();
      }

      int id = entrada.nextInt();
      entrada.nextLine(); // limpia el buffer

      if (id == 0) break;

      Producto seleccionado = null;
      for (Producto p : productos) {
        if (p.coincideId(id)) {
          seleccionado = p;
          break;
        }
      }

      if (seleccionado == null) {
        System.out.println("❌ Producto no encontrado. Intente nuevamente.");
        continue;
      }

      System.out.printf("Producto seleccionado: %s (Stock disponible: %d)%n", seleccionado.nombre, seleccionado.stock);
      System.out.print("Ingrese la cantidad deseada: ");

      while (!entrada.hasNextInt()) {
        System.out.println("❌ Por favor, ingrese un número válido.");
        entrada.next();
      }

      int cantidad = entrada.nextInt();
      entrada.nextLine();

      if (cantidad <= 0) {
        System.out.println("⚠️ La cantidad debe ser mayor a cero.");
        continue;
      }

      if (cantidad > seleccionado.stock) {
        System.out.println("❌ No hay suficiente stock disponible.");
        continue;
      }

      nuevoPedido.agregarLinea(seleccionado, cantidad);
      seleccionado.stock -= cantidad;
      System.out.printf("✅ %s agregado al pedido (x%d).%n", seleccionado.nombre, cantidad);
    }

    if (nuevoPedido.getLineas().isEmpty()) {
      System.out.println("⚠️ Pedido vacío. No se registrará.");
    } else {
      pedidos.add(nuevoPedido);
      System.out.printf("✅ Pedido #%d creado exitosamente. Total: $%.2f%n", nuevoPedido.getId(), nuevoPedido.getTotal());
    }

    pausa();
  }

  public static void listarPedidos() {
    System.out.println("\n📋 LISTADO DE PEDIDOS REALIZADOS");
    if (pedidos.isEmpty()) {
      System.out.println("❌ No hay pedidos registrados.");
    } else {
      for (Pedido p : pedidos) {
        System.out.println(p);
      }
    }
    pausa();
  }

  public static void mostrarContadorDeProductos(List<Producto> productos) {
    System.out.printf("\n📦 Total de productos en la lista: %d%n", productos.size());
  }

  public static void pausa() {
    System.out.println("\nPresione ENTER para continuar...");
    entrada.nextLine();
    limpiarConsola();
  }

  public static void limpiarConsola() {
    for (int i = 0; i < 5; i++) System.out.println();
  }

  public static Producto obtenerProductoPorId(List<Producto> productos) {
    System.out.print("Ingrese el ID del producto: ");
    while (!entrada.hasNextInt()) {
      System.out.println("❌ Por favor, ingrese un número válido.");
      entrada.next();
    }
    int idBusqueda = entrada.nextInt();
    entrada.nextLine();

    for (Producto producto : productos) {
      if (producto.coincideId(idBusqueda)) {
        return producto;
      }
    }
    return null;
  }

  public static boolean estaIncluido(String nombreCompleto, String nombreParcial) {
    return formatoBusqueda(nombreCompleto).contains(formatoBusqueda(nombreParcial));
  }

  public static String formatoBusqueda(String texto) {
    return texto.trim().toLowerCase();
  }

  public static ArrayList<Producto> ListadoDeIndumentaria() {
    ArrayList<Producto> productos = new ArrayList<>();
    productos.add(new Producto(1, "Camiseta de algodón básica unisex", 4999, 20));
    productos.add(new Producto(2, "Pantalón de mezclilla slim fit", 10999, 15));
    productos.add(new Producto(3, "Chaqueta de cuero sintético con cierre", 19999, 8));
    productos.add(new Producto(4, "Vestido casual de verano estampado", 8999, 10));
    productos.add(new Producto(5, "Zapatillas deportivas de running con amortiguación", 14999, 12));
    productos.add(new Producto(6, "Bufanda de lana con diseño a cuadros", 5999, 25));
    productos.add(new Producto(7, "Medias tobilleras de algodón (pack x3)", 2999, 50));
    productos.add(new Producto(8, "Sudadera con capucha y logo bordado", 12999, 9));
    productos.add(new Producto(9, "Gorra de béisbol de lona ajustable", 3999, 18));
    productos.add(new Producto(10, "Traje de baño bikini de dos piezas", 7999, 6));
    return productos;
  }
}
