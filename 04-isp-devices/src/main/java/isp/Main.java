package isp;

// =========================================================================
// CÓDIGO REFACTORIZADO APLICANDO ISP
// Segregación de interfaces específicas en lugar de una de propósito general.
// =========================================================================

interface Trabajable {
    void trabajar();
}

interface Comedor {
    void comer();
}

interface Durmiente {
    void dormir();
}

class Humano implements Trabajable, Comedor, Durmiente {
    @Override
    public void trabajar() {
        System.out.println("El humano está operando maquinaria pesada.");
    }

    @Override
    public void comer() {
        System.out.println("El humano está en su hora de almuerzo.");
    }

    @Override
    public void dormir() {
        System.out.println("El humano está descansando.");
    }
}

class Robot implements Trabajable {
    @Override
    public void trabajar() {
        System.out.println("El robot está ensamblando componentes a alta velocidad.");
    }
    // Al aplicar ISP, el Robot no se ve forzado a implementar comer() ni dormir()
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejecución con Principio ISP Aplicado ---");
        
        System.out.println("[Operario Humano]");
        Humano humano = new Humano();
        humano.trabajar();
        humano.comer();
        humano.dormir();
        
        System.out.println();
        
        System.out.println("[Operario Robot]");
        Trabajable robot = new Robot();
        robot.trabajar();
    }
}
