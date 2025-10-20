import java.util.ArrayList;

public class Pedido {
  private static int contador = 1;
  private int id;
  private ArrayList<LineaPedido> lineas;
  private double total;

  public Pedido() {
    this.id = contador++;
    this.lineas = new ArrayList<>();
    this.total = 0;
  }

  public int getId() {
    return id;
  }

  public void agregarLinea(Producto producto, int cantidad) {
    lineas.add(new LineaPedido(producto, cantidad));
    total += producto.precio * cantidad;
  }

  public double getTotal() {
    return total;
  }

  public ArrayList<LineaPedido> getLineas() {
    return lineas;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n🧾 Pedido #").append(id).append("\n");
    for (LineaPedido lp : lineas) {
      sb.append("   ").append(lp.toString()).append("\n");
    }
    sb.append(String.format("💰 Total: $%.2f\n", total));
    return sb.toString();
  }
}
