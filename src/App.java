
import java.util.function.Supplier;

public class App {
    public static void main(String[] args) throws Exception {
        runFibonaci();
        runFibonaciTD();
        runFibonaciBU();
        runFibonaciOpt();
    }

    private static void runFibonaciTD() {
        Fibonaci fibonaci = new Fibonaci();
        int n = 45; 
        long result = medirTiempoSupp(() -> fibonaci.fibonaciTD(n));
        System.out.println("Fibonacci de " + n + " es: " + result);
    }

    private static void runFibonaci() {
        Fibonaci fibonaci = new Fibonaci();
        int n = 45; 
        long result = medirTiempoSupp(() -> fibonaci.fibonaci(n));
        System.out.println("Fibonacci de " + n + " es: " + result);
    }

    private static void runFibonaciBU() {
        Fibonaci fibonaci = new Fibonaci();
        int n = 45; 
        long result = medirTiempoSupp(() -> fibonaci.fibonaciBU(n));
        System.out.println("Fibonacci de " + n + " es: " + result);
    }

    private static void runFibonaciOpt() {
        Fibonaci fibonaci = new Fibonaci();
        int n = 45; 
        long result = medirTiempoSupp(() -> fibonaci.fibonaciOpt(n));
        System.out.println("Fibonacci de " + n + " es: " + result);
    }

    //funcion que reciba otra
    //LA ejecuta
    //Y saca a su tiempo de ejecucion
    // y retorna lo que la funcion retorne

    /**
    public static <T> T medirTiempo(Callable<T> function) throws Exception {
        long startTime = System.nanoTime();

        T resultado = function.call();
        long endTime = System.nanoTime();
        long duracion = endTime - startTime;
        System.out.println("Tiempo de ejecucion: " + (duracion) + " nanosegundos");
        return resultado;   
    }
    */

    public static <T> T medirTiempoSupp(Supplier<T> function) {
        long startTime = System.nanoTime();

        T resultado = function.get();
        long endTime = System.nanoTime();
        long duracion = endTime - startTime;
        System.out.println("Tiempo de ejecucion: " + (duracion/1_000_000_000.0) + " segundos");
        return resultado;   
    }

}
