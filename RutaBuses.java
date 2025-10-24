/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nodo;
// Autor: David Castillo
// Caso de estudio: Gestión de rutas nocturnas - Lista doblemente enlazada circular con menú

import java.util.Scanner;

class Nodo {
    String nombre;
    Nodo siguiente;
    Nodo anterior;

    public Nodo(String nombre) {
        this.nombre = nombre;
    }
}

class ListaCircularDoble {
    private Nodo inicio;

    // Agregar parada al final de la lista
    public void agregarParada(String nombre) {
        Nodo nuevo = new Nodo(nombre);
        if (inicio == null) {
            inicio = nuevo;
            inicio.siguiente = inicio;
            inicio.anterior = inicio;
        } else {
            Nodo ultimo = inicio.anterior;
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            nuevo.siguiente = inicio;
            inicio.anterior = nuevo;
        }
    }

    // Insertar una parada después de una parada específica
    public void insertarDespuesDe(String nombreReferencia, String nuevaParada) {
        if (inicio == null) {
            System.out.println("La ruta esta vacía.");
            return;
        }

        Nodo actual = inicio;
        do {
            if (actual.nombre.equalsIgnoreCase(nombreReferencia)) {
                Nodo nuevo = new Nodo(nuevaParada);
                Nodo siguiente = actual.siguiente;
                actual.siguiente = nuevo;
                nuevo.anterior = actual;
                nuevo.siguiente = siguiente;
                siguiente.anterior = nuevo;
                System.out.println("Parada '" + nuevaParada + "' insertada despues de '" + nombreReferencia + "'.");
                return;
            }
            actual = actual.siguiente;
        } while (actual != inicio);
        System.out.println("No se encontro la parada '" + nombreReferencia + "'.");
    }

    // Eliminar una parada por nombre
    public void eliminarParada(String nombre) {
        if (inicio == null) {
            System.out.println("La ruta esta vacía.");
            return;
        }

        Nodo actual = inicio;
        do {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                if (actual.siguiente == actual) { // única parada
                    inicio = null;
                } else {
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                    if (actual == inicio) {
                        inicio = actual.siguiente;
                    }
                }
                System.out.println("Parada '" + nombre + "' eliminada.");
                return;
            }
            actual = actual.siguiente;
        } while (actual != inicio);

        System.out.println("No se encontro la parada '" + nombre + "'.");
    }

    // Mostrar ruta completa
    public void mostrarRutaCompleta() {
        if (inicio == null) {
            System.out.println("La ruta esta vacía.");
            return;
        }

        Nodo actual = inicio;
        System.out.println("\nRuta completa:");
        do {
            System.out.print(actual.nombre + " -> ");
            actual = actual.siguiente;
        } while (actual != inicio);
        System.out.println("(vuelve a " + inicio.nombre + ")");
    }

    // Recorrer hacia adelante desde un punto hasta otro
    public void mostrarRutaAdelanteDesde(String nombreInicio, String hasta) {
        if (inicio == null) {
            System.out.println("La ruta esta vacía.");
            return;
        }

        Nodo actual = inicio;
        while (!actual.nombre.equalsIgnoreCase(nombreInicio)) {
            actual = actual.siguiente;
            if (actual == inicio) {
                System.out.println("No se encontro la parada '" + nombreInicio + "'.");
                return;
            }
        }

        System.out.println("\nRecorrido hacia adelante desde " + nombreInicio + " hasta " + hasta + ":");
        do {
            System.out.print(actual.nombre + " -> ");
            if (actual.nombre.equalsIgnoreCase(hasta)) break;
            actual = actual.siguiente;
        } while (actual != inicio);
        System.out.println();
    }

    // Recorrer hacia atrás desde un punto hasta otro
    public void mostrarRutaAtrasDesde(String nombreInicio, String hasta) {
        if (inicio == null) {
            System.out.println("La ruta esta vacía.");
            return;
        }

        Nodo actual = inicio;
        while (!actual.nombre.equalsIgnoreCase(nombreInicio)) {
            actual = actual.siguiente;
            if (actual == inicio) {
                System.out.println("No se encontro la parada '" + nombreInicio + "'.");
                return;
            }
        }

        System.out.println("\nRecorrido en sentido inverso desde " + nombreInicio + " hasta " + hasta + ":");
        do {
            System.out.print(actual.nombre + " -> ");
            if (actual.nombre.equalsIgnoreCase(hasta)) break;
            actual = actual.anterior;
        } while (actual != inicio);
        System.out.println();
    }
}

public class RutaBuses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaCircularDoble ruta = new ListaCircularDoble();

        // Crear la ruta base
        ruta.agregarParada("Fusagasuga");
        ruta.agregarParada("Silvania");
        ruta.agregarParada("Tibacuy");
        ruta.agregarParada("Pasca");
        ruta.agregarParada("Arbelaez");

        int opcion;
        do {
            System.out.println("\n=== MENu DE GESTION DE RUTA NOCTURNA ===");
            System.out.println("1. Mostrar ruta completa");
            System.out.println("2. Insertar nueva parada despues de otra");
            System.out.println("3. Eliminar una parada");
            System.out.println("4. Recorrer hacia adelante");
            System.out.println("5. Recorrer hacia atras");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    ruta.mostrarRutaCompleta();
                    break;
                case 2:
                    System.out.print("Ingrese el nombre de la parada existente: ");
                    String ref = sc.nextLine();
                    System.out.print("Ingrese el nombre de la nueva parada: ");
                    String nueva = sc.nextLine();
                    ruta.insertarDespuesDe(ref, nueva);
                    break;
                case 3:
                    System.out.print("Ingrese el nombre de la parada a eliminar: ");
                    String eliminar = sc.nextLine();
                    ruta.eliminarParada(eliminar);
                    break;
                case 4:
                    System.out.print("Ingrese el punto de inicio: ");
                    String inicio = sc.nextLine();
                    System.out.print("Ingrese el destino: ");
                    String fin = sc.nextLine();
                    ruta.mostrarRutaAdelanteDesde(inicio, fin);
                    break;
                case 5:
                    System.out.print("Ingrese el punto de inicio: ");
                    String desde = sc.nextLine();
                    System.out.print("Ingrese el destino: ");
                    String hasta = sc.nextLine();
                    ruta.mostrarRutaAtrasDesde(desde, hasta);
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 6);

        sc.close();
    }
}
