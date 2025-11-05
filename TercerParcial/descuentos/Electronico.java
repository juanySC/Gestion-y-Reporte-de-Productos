package descuentos;

import productos.Producto;

//esta clase me ayuda a saber el precio de los electronicos segun su descuento 
public class Electronico extends Producto implements Descontable {
    //atributos
    private static final double IVA = 0.12; // aplico el 12% de IVA
    private static final double RECARGO_GARANTIA = 50.0; // ya que se mantiene fijo 

    //constructor
    public Electronico(String codigo, String nombre, double precioBase) {
        //trayendo los atributos de la clase Producto
        super(codigo, nombre, precioBase);
    }

    //de la clase Producto
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * (1 + IVA) + RECARGO_GARANTIA;
    }

    //clase Producto para identificar que tipo sera
    @Override
    public String getTipo() {
        return "ELECTRONICO";
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        // para los electrinicos es el 12% de descuento
        if ((int) porcentaje != 12) {
            throw new IllegalArgumentException("Sólo se permite un descuento de 12% para Electronico");
        }

        //calculo el nuevo precio para el electronido
        double factor = (100.0 - 12.0) / 100.0;
        double nuevo = getPrecioBase() * factor;
        setPrecioBase(nuevo);
        return nuevo; // devuelve el precio sin el Iva
    }

    //devuelve los atributos de electrinic
    @Override
    public String toString() {
        return String.format("%s %s (ELECTRONICO) Q%.2f",
         getCodigo(), getNombre(), getPrecioBase());
    }
}
