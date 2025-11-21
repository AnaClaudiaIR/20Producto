public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto(3.67);

        try {
            producto.actualizarPrecio(6.7);
            producto.actualizarPrecio(-8);
        } catch (PrecioInvalidoException e) {
            System.out.println(e.getMessage());
        }
    }
}