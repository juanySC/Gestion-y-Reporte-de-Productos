package descuentos;

import productos.Producto;

//esta clase me ayuda con el manejo de los alimentos

public class Alimento extends Producto implements Descontable {
    //atributos
    private static final double IVA = 0.05; //IVA del 5%

    //constructor
    public Alimento(String codigo, String nombre, double precioBase) {
        //con esto traigo los atributos de la clase padre o sea de Producto
        super(codigo, nombre, precioBase);
    }

    //metodo para calcular el precio final desde "Descontable"
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * (1 + IVA);
    }

    //esto se trae de la clase Producto 
    @Override
    public String getTipo() {
        return "ALIMENTO";
    }

    //de la clase "Descontable"
    @Override
    public double aplicarDescuento(double porcentaje) {
        //para el alimento son los 5%
        if ((int) porcentaje != 5) {
            throw new IllegalArgumentException("Sólo se permite un descuento de 5% para Alimento");
        }

        //modificando el precio base
        double factor = (100.0 - 5.0) / 100.0;
        double nuevo = getPrecioBase() * factor;
        setPrecioBase(nuevo);
        return nuevo; //me devuelve el nuevo precio
    }

    //devuelvo los atributos que tiene alimento
    @Override
    public String toString() {
        return String.format("%s %s (ALIMENTO) Q%.2f",
         getCodigo(), getNombre(), getPrecioBase());
    }
}
