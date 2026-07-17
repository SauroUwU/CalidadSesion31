# Actividad Integral sobre los Principios SOLID

Este repositorio contiene la refactorización de cinco módulos en Java, demostrando la aplicación práctica de los principios SOLID para mejorar el diseño y la calidad del software[cite: 1, 2].

## Reflexión y Aplicación de Principios

### 1. Single Responsibility Principle (SRP)
* **Aplicación:** Se separó una clase monolítica en clases cohesivas (`User`, `EmailValidator`, `UserRepository`, `EmailService`), asignando a cada una una única función bien definida[cite: 2].
* **Problemas resueltos:** Se evitó tener clases sobrecargadas con múltiples responsabilidades, lo cual redujo la dificultad para mantener y probar el código[cite: 2]. Al separar las funciones, cualquier cambio en la base de datos o en el validador de correos no generará un efecto dominó de errores[cite: 2].

### 2. Open/Closed Principle (OCP)
* **Aplicación:** Se implementó una interfaz `Notification` que permite añadir nuevos tipos de notificaciones mediante nuevas clases (ej. `PushNotification`), sin necesidad de alterar el código del servicio central de notificaciones[cite: 2].
* **Problemas resueltos:** Se redujo el riesgo de introducir errores al modificar código que ya ha sido probado, minimizando efectos secundarios inesperados al agregar nuevas características[cite: 2]. Esto disminuye la necesidad de probar exhaustivamente todo el sistema tras cada modificación[cite: 2].

### 3. Liskov Substitution Principle (LSP)
* **Aplicación:** Se reestructuró la jerarquía de herencia creando una clase base `Ave` y una abstracción más específica `AveVoladora`. Esto garantizó que la subclase `Pinguino` no heredara un método `volar()` que no podía implementar de forma coherente[cite: 2].
* **Problemas resueltos:** Se evitaron inconsistencias y sorpresas en el comportamiento del programa al extender las clases, asegurando que las subclases funcionen correctamente donde se esperan sus clases base[cite: 2]. 

### 4. Interface Segregation Principle (ISP)
* **Aplicación:** Se dividió una interfaz de propósito general en interfaces más pequeñas y específicas (`Trabajable`, `Comedor`, `Durmiente`), permitiendo que la clase `Robot` implemente únicamente las capacidades que estrictamente necesita[cite: 2].
* **Problemas resueltos:** Se eliminó la obligación de las clases de proporcionar implementaciones para métodos que realmente no necesitan, lo que evita diseños frágiles y difíciles de mantener[cite: 2]. 

### 5. Dependency Inversion Principle (DIP)
* **Aplicación:** Se modificó la clase de alto nivel `ProcesadorPagos` para que dependa de la abstracción `IPasarelaPago` en lugar de acoplarse a implementaciones de bajo nivel concretas, utilizando inyección de dependencias mediante el constructor[cite: 2].
* **Problemas resueltos:** Se mitigó el acoplamiento entre módulos, lo cual facilita reemplazar implementaciones sin modificar el código cliente y permite que las dependencias sean sustituidas por versiones simuladas durante las pruebas unitarias[cite: 2].
