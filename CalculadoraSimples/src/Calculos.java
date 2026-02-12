public class Calculos {
    public double soma(double a, double b) {
        return a + b;
    }

    public double subtrair (double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
        return (double) a / b;
    }
    public double somarTresNumeros(double a, double b, double c) {
        return a + b + c;
    }
    public double raizQuadrada(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Número negativo não tem raiz quadrada real.");
        }
        return Math.sqrt(a);
    }
    public double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }
}
