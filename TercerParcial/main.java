import productos.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

import descuentos.Alimento;
import descuentos.Electronico;

public class main {
    public static void main(String[] args) {

        //ubicacion del archivo
        Path input = Path.of("productos.txt");
        List<Producto> lista = new ArrayList<>();


        try {
            //leo el archivo
            List<String> lines = Files.readAllLines(input);

            for (String line : lines) {

                line = line.trim(); //ignoro los espacios en blanco
                if (line.isEmpty()) continue; //ignoro las lineas vaccias
                String[] partes = line.split(","); //espera un formato de ","
                if (partes.length < 4) {
                    System.out.println("Linea con formato incorrecto (se esperan 4 campos): " + line);
                    continue;
                }

                //va guardando en los espacios las varables de "Producto"
                String codigo = partes[0].trim();
                String tipo = partes[1].trim().toUpperCase(); //convierte en mayuscula
                String nombre = partes[2].trim();
                double precioBase;

                try {
                    precioBase = Double.parseDouble(partes[3].trim());
                } catch (NumberFormatException ex) {
                    System.out.println("Precio inválido en linea: " + line);
                    continue;
                }

                Producto producto;
                switch (tipo) {
                    case "ALIMENTO":
                    //instancio un nuevo producto de alimento
                        producto = new Alimento(codigo, nombre, precioBase);
                        break;
                    case "ELECTRONICO":
                        producto = new Electronico(codigo, nombre, precioBase);
                        break;
                    default:
                        System.out.println("No se encontro: " + tipo + " en linea: " + line);
                        continue;
                }

                //se añade a mi lista
                lista.add(producto);
            }

            //muestro los productos y precios
            System.out.println("\nProductos cargados:");
            for (Producto prod : lista) {
                System.out.printf("%s -> Q%.2f%n", 
                prod.getCodigo() + " " + prod.getNombre(), prod.calcularPrecioFinal());
            }

            //precios
            int cantidadTotal = lista.size(); //obengo la cantidad de productos
            double totalAlimento = 0.0;
            double totalElectronico = 0.0;

            StringBuilder detalle = new StringBuilder();
            for (Producto p : lista) {
                // a mi precio actual le asigno el precio final
                double pf = p.calcularPrecioFinal();
                //agregando al detalle las caracteristicas de los productos
                detalle.append(String.format("- %s %s -> Q%.2f%n", p.getCodigo(), p.getNombre(), pf));
                if ("ALIMENTO".equals(p.getTipo())) totalAlimento += pf;
                else if ("ELECTRONICO".equals(p.getTipo())) totalElectronico += pf; //contador
            }

            StringBuilder reporte = new StringBuilder();
            reporte.append("REPORTE INVENTARIO\n\n");
            reporte.append(String.format("Cantidad total: %d\n", cantidadTotal));
            reporte.append(String.format("Total ALIMENTO: Q%.2f\n", totalAlimento));
            reporte.append(String.format("Total ELECTRONICO: Q%.2f\n", totalElectronico));
            reporte.append("Detalle:\n");
            reporte.append(detalle.toString());

            //la direccion donde se guardara el reporte
            Path out = Path.of("reporte.txt");
            Files.writeString(out, reporte.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("\nReporte escrito en 'reporte.txt'.\n");

        } catch (IOException e) {
            System.out.println("Error leyendo/escribiendo archivos: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


