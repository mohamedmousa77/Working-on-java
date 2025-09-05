public class MathOperations {
    // Metodo per sommare due numeri
    public double somma(double a, double b) {
        return a + b;
    }

    // Metodo per sottrarre due numeri
    public double sottrazione(double a, double b) {
        return a - b;
    }

    // Metodo per moltiplicare due numeri
    public double moltiplicazione(double a, double b) {
        return a * b;
    }

    // Metodo per dividere due numeri
    public double divisione(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisione per zero!");
        }
        return a / b;
    }
}
