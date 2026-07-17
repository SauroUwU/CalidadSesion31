package lsp;

// =========================================================================
// CÓDIGO REFACTORIZADO APLICANDO LSP
// Las subclases pueden sustituir a su clase base sin alterar el comportamiento esperado.
// =========================================================================

abstract class Ave {
    abstract void comer();
}

abstract class AveVoladora extends Ave {
    abstract void volar();
}

class Loro extends AveVoladora {
    @Override
    void comer() {
        System.out.println("El loro está comiendo semillas.");
    }

    @Override
    void volar() {
        System.out.println("El loro está volando entre los árboles.");
    }
}

class Pinguino extends Ave {
    @Override
    void comer() {
        System.out.println("El pingüino está comiendo peces.");
    }
    
    // Al heredar solo de Ave, el pingüino no tiene el método volar().
    // Esto evita lanzar excepciones de "método no soportado" y cumple con LSP.
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejecución con Principio LSP Aplicado ---");
        
        AveVoladora miLoro = new Loro();
        System.out.println("[Loro]");
        miLoro.comer();
        miLoro.volar();
        
        System.out.println();
        
        Ave miPinguino = new Pinguino();
        System.out.println("[Pingüino]");
        miPinguino.comer();
    }
}