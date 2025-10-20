public class LineaPedido {
  Producto producto;
  int cantidad;

  public LineaPedido(Producto producto, int cantidad) {
    this.producto = producto;
    this.cantidad = cantidad;
  }

  public double calcularSubtotal() {
    return producto.precio * cantidad;
  }

  @Override
  public String toString() {
    return String.format("%s (x%d) - Subtotal: $%.2f",
        producto.nombre, cantidad, calcularSubtotal());
  }
}
