import models.Caja;
import models.Par;

public class App {
    public static void main(String[] args) {

        System.out.println("--- Uso de Caja<T> ---");

        Caja<String> cajaTexto = new Caja<>();
        cajaTexto.guardar("Hola mundo");

        Caja<Integer> cajaEntero = new Caja<>();
        cajaEntero.guardar(100);

        Caja<Double> cajaDecimal = new Caja<>();
        cajaDecimal.guardar(9.75);

        System.out.println("Caja de texto: " + cajaTexto.obtener());
        System.out.println("Caja de entero: " + cajaEntero.obtener());
        System.out.println("Caja de decimal: " + cajaDecimal.obtener());

        System.out.println("\n--- Uso de Par<K,V> ---");

        Par<Integer, String> persona = new Par<>();
        persona.establecerClave(1);
        persona.establecerValor("Juan Pérez");

        Par<String, Integer> edad = new Par<>();
        edad.establecerClave("Edad");
        edad.establecerValor(20);

        Par<String, Double> promedio = new Par<>();
        promedio.establecerClave("Promedio");
        promedio.establecerValor(8.75);

        System.out.println(persona);
        System.out.println(edad);
        System.out.println(promedio);
    }
}
