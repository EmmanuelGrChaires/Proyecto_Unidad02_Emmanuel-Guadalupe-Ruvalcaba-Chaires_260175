package Implementaciones;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleUnaryOperator;

public class RaicesFunciones {
    private int iteraciones;
    private final List<Object[]> historial = new ArrayList<>();

    public int getIteraciones() {
        return iteraciones;
    }

    public List<Object[]> getHistorial() {
        return historial;
    }

    /**
     * Método de Bisección
     */
    public double biseccion(DoubleUnaryOperator f, double xi, double xf, double eamax) {
        historial.clear();
        iteraciones = 0;
        double xr = 0, xrold = 0, ea;

        if (f.applyAsDouble(xi) * f.applyAsDouble(xf) > 0) {
            throw new IllegalArgumentException("No hay cambio de signo en el intervalo");
        }

        do {
            xrold = xr;
            xr = (xi + xf) / 2.0;
            iteraciones++;

            if (f.applyAsDouble(xi) * f.applyAsDouble(xr) < 0) {
                xf = xr;
            } else {
                xi = xr;
            }

            ea = iteraciones == 1 ? 1.0 : Math.abs((xr - xrold) / xr);

            historial.add(new Object[]{
                iteraciones,
                String.format("%.6f", xr),
                String.format("%.6f", f.applyAsDouble(xr)),
                String.format("%.6f", ea)
            });

        } while (ea > eamax);

        return xr;
    }

    /**
     * Método de Regla Falsa
     */
    public double reglaFalsa(DoubleUnaryOperator f, double xi, double xf, double eamax) {
        historial.clear();
        iteraciones = 0;
        double xr = xi, xrold, ea;

        if (f.applyAsDouble(xi) * f.applyAsDouble(xf) > 0) {
            throw new IllegalArgumentException("No hay cambio de signo en el intervalo");
        }

        do {
            xrold = xr;
            xr = xf - (f.applyAsDouble(xf) * (xi - xf)) / (f.applyAsDouble(xi) - f.applyAsDouble(xf));
            iteraciones++;

            if (f.applyAsDouble(xi) * f.applyAsDouble(xr) < 0) {
                xf = xr;
            } else {
                xi = xr;
            }

            ea = iteraciones == 1 ? 1.0 : Math.abs((xr - xrold) / xr);

            historial.add(new Object[]{
                iteraciones,
                String.format("%.6f", xr),
                String.format("%.6f", f.applyAsDouble(xr)),
                String.format("%.6f", ea)
            });

        } while (ea > eamax);

        return xr;
    }

    /**
     * Método de Newton-Raphson
     */
    public double newtonRaphson(DoubleUnaryOperator f, DoubleUnaryOperator df, double xi, double eamax) {
        historial.clear();
        iteraciones = 0;
        double x = xi, xold, ea;

        do {
            xold = x;
            x = x - f.applyAsDouble(x) / df.applyAsDouble(x);
            iteraciones++;
            ea = iteraciones == 1 ? 1.0 : Math.abs((x - xold) / x);

            historial.add(new Object[]{
                iteraciones,
                String.format("%.6f", x),
                String.format("%.6f", f.applyAsDouble(x)),
                String.format("%.6f", ea)
            });

        } while (ea > eamax);

        return x;
    }

    /**
     * Método de la Secante
     */
    public double secante(DoubleUnaryOperator f, double x0, double x1, double eamax) {
        historial.clear();
        iteraciones = 0;
        double x2, ea;

        do {
            x2 = x1 - (f.applyAsDouble(x1) * (x0 - x1)) / (f.applyAsDouble(x0) - f.applyAsDouble(x1));
            iteraciones++;

            ea = Math.abs((x2 - x1) / x2);

            historial.add(new Object[]{
                iteraciones,
                String.format("%.6f", x2),
                String.format("%.6f", f.applyAsDouble(x2)),
                String.format("%.6f", ea)
            });

            x0 = x1;
            x1 = x2;

        } while (ea > eamax);

        return x2;
    }
}
