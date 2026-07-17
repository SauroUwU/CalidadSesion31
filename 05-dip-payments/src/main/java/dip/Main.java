package dip;

// =========================================================================
// CÓDIGO REFACTORIZADO APLICANDO DIP
// Depender de abstracciones (interfaces), no de implementaciones concretas.
// =========================================================================

// Abstracción de bajo nivel
interface IPasarelaPago {
    void procesarPago(double monto);
}

// Implementación concreta 1
class PayPalPasarela implements IPasarelaPago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago de $" + monto + " a través de PayPal.");
    }
}

// Implementación concreta 2
class TarjetaCreditoPasarela implements IPasarelaPago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago de $" + monto + " mediante Tarjeta de Crédito.");
    }
}

// Clase de alto nivel
class ProcesadorPagos {
    private IPasarelaPago pasarela;

    // Inyección de dependencias mediante el constructor
    public ProcesadorPagos(IPasarelaPago pasarela) {
        this.pasarela = pasarela;
    }

    public void realizarCobro(double monto) {
        pasarela.procesarPago(monto);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejecución con Principio DIP Aplicado ---");
        
        IPasarelaPago paypal = new PayPalPasarela();
        ProcesadorPagos procesador1 = new ProcesadorPagos(paypal);
        procesador1.realizarCobro(150.75);
        
        System.out.println();
        
        IPasarelaPago tarjeta = new TarjetaCreditoPasarela();
        ProcesadorPagos procesador2 = new ProcesadorPagos(tarjeta);
        procesador2.realizarCobro(89.99);
    }
}