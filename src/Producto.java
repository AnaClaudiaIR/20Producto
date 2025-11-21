public class Producto {
    double precio;

    //Constructor--> primer precio original
    public Producto(double precio) {
        this.precio = precio;
        System.out.println("Precio: " + this.precio);
    }

    public void actualizarPrecio(double nuevoPrecio) throws PrecioInvalidoException {
        if (nuevoPrecio <= 0) {
            throw new PrecioInvalidoException("Precio invalido. No se puede introducir el precio: " + nuevoPrecio);
        } else {
            this.precio = nuevoPrecio; //Se actualiza el precio a Nuevo Precio
            System.out.println("Precio actualizado: "  + this.precio);
        }
    }
}
