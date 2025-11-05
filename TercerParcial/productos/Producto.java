package productos;


public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precioBase;

    public Producto(String codigo, String nombre, double precioBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    /**calcularPrecioFinal: para cada tipo de producto se 
     *calcula el precio final**/  
    public abstract double calcularPrecioFinal();

    /**en este metodo se devuelve como texto**/ 
    public abstract String getTipo();

    // getters y setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    //devuelve todos mis atributos que tiene el producto
    @Override
    public String toString() {
        return String.format("%s %s (Q%.2f)",
         codigo, nombre, precioBase);
    }
}
