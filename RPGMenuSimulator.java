import java.util.Scanner;

public class RPGMenuSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables del personaje
        String nombre = "";
        String clase = "";
        int vida = 0;
        double fuerza = 0;
        boolean personajeCreado = false;

        // Inventario
        String[] inventario = {"Poción", "Hierro", "Pergamino", "Llave Antigua"};

        // Menú Principal
        int opcion;
        do {
            System.out.println("\n ==== [RPG Simulator] ==== ");
            System.out.println("1. Crear Personaje");
            System.out.println("2. Entrenar");
            System.out.println("3. Batalla");
            System.out.println("4. Inventario");
            System.out.println("5. Estado del personaje");
            System.out.println("6. Salir");

            // Opciones del Menú
            System.out.print("Selecciona una Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                // Crear Personaje
                case 1:
                    System.out.print("Ingrese nombre de personaje: ");
                    nombre = scanner.nextLine();

                    System.out.print("Ingrese clase de personaje (Guerrero/Arquero/Mago): ");
                    clase = scanner.nextLine();

                    if (clase.equals("Guerrero") || clase.equals("Arquero") || clase.equals("Mago")) {
                        System.out.print("Ingrese Vida Base: ");
                        vida = scanner.nextInt();

                        System.out.print("Ingrese Fuerza Base: ");
                        fuerza = scanner.nextDouble();
                        scanner.nextLine(); // Consumir el salto de línea

                        if (vida > 0 && fuerza >= 0) {
                            System.out.println("Personaje Creado Exitosamente");
                            personajeCreado = true;
                        } else {
                            System.out.println("La Vida debe ser positiva y la Fuerza no puede ser negativa");
                            vida = 0;
                            fuerza = 0;
                            personajeCreado = false;
                        }
                    } else {
                        System.out.println("La Clase es incorrecta. Solo puede ser Guerrero, Arquero o Mago");
                    }
                    break;

                // Entrenamiento
                case 2:
                    if (!personajeCreado) {
                        System.out.println("Primero debes crear un personaje");
                        break;
                    }

                    int opcionEntreno = -1;
                    while (opcionEntreno != 0) {
                        System.out.println("\n=== Comenzar Entrenamiento ===");
                        System.out.println("1. Entrenar Fuerza (+5)");
                        System.out.println("2. Aumentar Vida (+10)");
                        System.out.println("0. Terminar Entrenamiento");
                        System.out.print("Selecciona una Opción: ");
                        opcionEntreno = scanner.nextInt();
                        scanner.nextLine(); // Consumir el salto de línea

                        if (opcionEntreno == 1) {
                            System.out.println(nombre + " gana +5 de Fuerza");
                            fuerza += 5;
                            System.out.println("Fuerza actual: " + fuerza);
                        } else if (opcionEntreno == 2) {
                            System.out.println(nombre + " gana +10 de Vida");
                            vida += 10;
                            System.out.println("Vida actual: " + vida);
                        } else if (opcionEntreno == 0) {
                            System.out.println("Terminando Entrenamiento...");
                        } else {
                            System.out.println("Ingrese una opción válida");
                        }
                    }
                    break;

                // Batalla
                case 3:
                    if (!personajeCreado) {
                        System.out.println("Primero debes crear un personaje");
                        break;
                    }

                    if (vida <= 0) {
                        System.out.println("La Vida no puede ser negativa o cero");
                        break;
                    }

                    System.out.println("==== Bienvenido a la Batalla ====");
                    System.out.println("Un Guido en pelota ha Aparecido");
                    System.out.println("Comienza la Batalla");

                    int vidaEnemigo = 100;
                    int fuerzaEnemigo;
                    double danoNosotros;

                    // Se declara la variable turno que irá aumentando hasta 5
                    for (int turno = 1; turno <= 5; turno++) {
                        System.out.println("\n=== Turno " + turno + " ===");

                        // Declaramos daño de nosotros igual a la mitad de la fuerza
                        danoNosotros = fuerza / 2;

                        // Si el daño es menor a 1, lo seteamos a 1
                        if (danoNosotros < 1) {
                            danoNosotros = 1; // mínimo 1 de daño
                        }

                        // Valor de fuerza del enemigo
                        fuerzaEnemigo = 5;

                        // Daños inflingidos
                        vidaEnemigo -= danoNosotros;
                        vida -= fuerzaEnemigo;

                        // Asegurar que no haya valores negativos
                        if (vidaEnemigo < 0) {
                            vidaEnemigo = 0;
                        }
                        if (vida < 0) {
                            vida = 0;
                        }

                        System.out.println(nombre + " le ha infligido " + danoNosotros + " de daño");
                        System.out.println("Al enemigo le quedan " + vidaEnemigo + " puntos de vida");
                        System.out.println(nombre + " ha recibido " + fuerzaEnemigo + " de daño del enemigo");
                        System.out.println("Te quedan " + vida + " puntos de vida");

                        // Verificar condiciones de victoria/derrota
                        if (vida <= 0) {
                            System.out.println("\n¡Has sido derrotado por el Enemigo!");
                            break;
                        }
                        if (vidaEnemigo <= 0) {
                            System.out.println("\n¡Has derrotado al Enemigo!");
                            break;
                        }
                    }

                    System.out.println("\nEl combate ha terminado");
                    break;

                // Inventario del Menú
                case 4:
                    System.out.println("==== Objetos de Inventario ====");
                    for (String item : inventario) {
                        System.out.println("- " + item);
                    }
                    break;

                // Estado del personaje
                case 5:
                    System.out.println("==== Estado del Personaje ====");
                    if (!personajeCreado) {
                        System.out.println("Debes crear un personaje primero");
                    } else {
                        System.out.println("Nombre: " + nombre);
                        System.out.println("Clase: " + clase);
                        System.out.println("Vida: " + vida);
                        System.out.println("Fuerza: " + fuerza);

                        // Evaluar el estado del jugador (CORREGIDO)
                        if (vida >= 80) {
                            System.out.println("Te encuentras en excelente forma");
                        } else if (vida >= 50) {
                            System.out.println("Te encuentras herido");
                        } else if (vida >= 20) {
                            System.out.println("Te encuentras en estado crítico");
                        } else if (vida > 0) {
                            System.out.println("Estás moribundo, ve a curarte");
                        } else {
                            System.out.println("¡Estás muerto!");
                        }
                    }
                    break;

                // Salir de juego
                case 6:
                    System.out.println("Saliendo del juego...");
                    break;

                default:
                    System.out.println("Opción no permitida. Ingresa un número del 1 al 6");
                    break;
            }
        } while (opcion != 6);

        scanner.close();
    }
}