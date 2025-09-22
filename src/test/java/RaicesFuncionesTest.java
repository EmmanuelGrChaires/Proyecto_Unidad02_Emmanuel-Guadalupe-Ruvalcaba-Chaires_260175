/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import java.util.List;
import java.util.function.DoubleUnaryOperator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RaicesFuncionesTest {

    @Test
    public void testBiseccion() {
        RaicesFunciones rf = new RaicesFunciones();

        DoubleUnaryOperator f = x -> x * x - 4;

        double raiz = rf.biseccion(f, 0, 5, 0.0001);
        List<Object[]> historial = rf.getHistorial();

        assertFalse(historial.isEmpty(), "El historial no debe estar vacio");
        assertTrue(rf.getIteraciones() > 0, "Debe haber al menos una iteracion");

        double ultimoXr = Double.parseDouble(historial.get(historial.size() - 1)[1].toString());
        assertEquals(ultimoXr, raiz, 1e-6);

        imprimirHistorial("Biseccion", historial);
    }

    @Test
    public void testReglaFalsa() {
        RaicesFunciones rf = new RaicesFunciones();
        DoubleUnaryOperator f = x -> x * x - 4;

        double raiz = rf.reglaFalsa(f, 0, 5, 0.0001);
        List<Object[]> historial = rf.getHistorial();

        assertFalse(historial.isEmpty(), "El historial no debe estar vacio");
        assertTrue(rf.getIteraciones() > 0, "Debe haber al menos una iteracion");

        double ultimoXr = Double.parseDouble(historial.get(historial.size() - 1)[1].toString());
        assertEquals(ultimoXr, raiz, 1e-6);

        imprimirHistorial("Regla Falsa", historial);
    }

    @Test
    public void testNewtonRaphson() {
        RaicesFunciones rf = new RaicesFunciones();

        DoubleUnaryOperator f = x -> x * x - 4;
        DoubleUnaryOperator df = x -> 2 * x;

        double raiz = rf.newtonRaphson(f, df, 3.0, 0.0001);
        List<Object[]> historial = rf.getHistorial();

        assertFalse(historial.isEmpty(), "El historial no debe estar vacio");
        assertTrue(rf.getIteraciones() > 0, "Debe haber al menos una iteracion");

        double ultimoXr = Double.parseDouble(historial.get(historial.size() - 1)[1].toString());
        assertEquals(ultimoXr, raiz, 1e-6);

        imprimirHistorial("Newton-Raphson", historial);
    }

    @Test
    public void testSecante() {
        RaicesFunciones rf = new RaicesFunciones();

        DoubleUnaryOperator f = x -> x * x - 4;

        double raiz = rf.secante(f, 0, 5, 0.0001);
        List<Object[]> historial = rf.getHistorial();

        assertFalse(historial.isEmpty(), "El historial no debe estar vacio");
        assertTrue(rf.getIteraciones() > 0, "Debe haber al menos una iteracion");

        double ultimoXr = Double.parseDouble(historial.get(historial.size() - 1)[1].toString());
        assertEquals(ultimoXr, raiz, 1e-6);

        imprimirHistorial("Secante", historial);
    }

    private void imprimirHistorial(String titulo, List<Object[]> historial) {
        System.out.println("\n========== " + titulo + " ==========");
        System.out.printf("%-10s %-15s %-15s %-15s%n", "Iteracion", "xr", "f(xr)", "Error ea");
        System.out.println("-----------------------------------------------------------");

        for (Object[] fila : historial) {
            System.out.printf("%-10s %-15s %-15s %-15s%n",
                    fila[0], fila[1], fila[2], fila[3]);
        }
    }
}
