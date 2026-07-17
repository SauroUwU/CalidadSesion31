package srp;

// =========================================================================
// CÓDIGO REFACTORIZADO APLICANDO SRP
// Cada clase tiene una sola función bien definida.
// =========================================================================

// 1. Clase Modelo
class User {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
}

// 2. Responsabilidad de Validación
class EmailValidator {
    public boolean isValid(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}

// 3. Responsabilidad de Persistencia (Base de Datos)
class UserRepository {
    public void save(User user) {
        System.out.println("[BD] Guardando al usuario " + user.getName() + " en la base de datos...");
    }
}

// 4. Responsabilidad de Notificaciones
class EmailService {
    public void sendWelcomeEmail(User user) {
        System.out.println("[EMAIL] Enviando correo de bienvenida a " + user.getEmail() + "...");
    }
}

// 5. Controlador de registro (Coordina, no implementa los detalles)
class UserManager {
    private EmailValidator validator;
    private UserRepository repository;
    private EmailService emailService;

    public UserManager() {
        this.validator = new EmailValidator();
        this.repository = new UserRepository();
        this.emailService = new EmailService();
    }

    public void registerUser(String name, String email) {
        if (!validator.isValid(email)) {
            System.out.println("[ERROR] El email " + email + " no es válido.");
            return;
        }

        User user = new User(name, email);
        repository.save(user);
        emailService.sendWelcomeEmail(user);
        System.out.println("[ÉXITO] Registro completo de " + user.getName());
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ejecución con Principio SRP Aplicado al Pelo ---");
        UserManager manager = new UserManager();
        
        // Registro correcto
        manager.registerUser("Mauro Salguero", "mauro@example.com");
        
        System.out.println();
        
        // Registro fallido por validación
        manager.registerUser("Juan Perez", "juan_at_example.com");
    }
}