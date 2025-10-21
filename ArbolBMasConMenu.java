import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// Nodo del árbol B+
class NodoBMas {
    ArrayList<Integer> claves;
    ArrayList<NodoBMas> hijos;
    boolean hoja;

    NodoBMas(boolean hoja) {
        this.hoja = hoja;
        claves = new ArrayList<>();
        hijos = new ArrayList<>();
    }
}

// Árbol B+ básico
class ArbolBMas {
    private NodoBMas raiz;
    private int grado;

    public ArbolBMas(int grado) {
        this.grado = grado;
        raiz = new NodoBMas(true);
    }

    public void insertar(int clave) {
        NodoBMas r = raiz;
        if (r.claves.size() == 2 * grado - 1) {
            NodoBMas nuevo = new NodoBMas(false);
            nuevo.hijos.add(r);
            dividirHijo(nuevo, 0, r);
            raiz = nuevo;
            insertarNoLleno(nuevo, clave);
        } else {
            insertarNoLleno(r, clave);
        }
    }

    private void insertarNoLleno(NodoBMas x, int clave) {
        int i = x.claves.size() - 1;
        if (x.hoja) {
            x.claves.add(clave);
            Collections.sort(x.claves);
        } else {
            while (i >= 0 && clave < x.claves.get(i)) i--;
            i++;
            NodoBMas hijo = x.hijos.get(i);
            if (hijo.claves.size() == 2 * grado - 1) {
                dividirHijo(x, i, hijo);
                if (clave > x.claves.get(i)) i++;
            }
            insertarNoLleno(x.hijos.get(i), clave);
        }
    }

    private void dividirHijo(NodoBMas padre, int i, NodoBMas y) {
        NodoBMas z = new NodoBMas(y.hoja);
        int t = grado - 1;

        for (int j = 0; j < t; j++)
            z.claves.add(y.claves.remove(grado));

        if (!y.hoja) {
            for (int j = 0; j < grado; j++)
                z.hijos.add(y.hijos.remove(grado));
        }

        padre.hijos.add(i + 1, z);
        padre.claves.add(i, y.claves.remove(y.claves.size() - 1));
    }

    public void mostrarEstructura() {
        mostrarEstructura(raiz, 0);
    }

    private void mostrarEstructura(NodoBMas nodo, int nivel) {
        if (nodo == null) return;
        String sangria = " ".repeat(nivel * 4);
        System.out.println(sangria + (nodo.hoja ? "Hoja" : "Nodo") + " -> " + nodo.claves);
        for (NodoBMas hijo : nodo.hijos)
            mostrarEstructura(hijo, nivel + 1);
    }

    public void eliminar(int clave) {
        eliminarRecursivo(raiz, clave);
    }

    private void eliminarRecursivo(NodoBMas nodo, int clave) {
        nodo.claves.remove(Integer.valueOf(clave));
        for (NodoBMas hijo : nodo.hijos) eliminarRecursivo(hijo, clave);
    }
}

// Clase principal con menú
public class ArbolBMasConMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBMas arbol = new ArbolBMas(2);
        int opcion, valor;

        do {
            System.out.println("\n==== ÁRBOL B+ ====");
            System.out.println("1. Insertar valor");
            System.out.println("2. Eliminar valor");
            System.out.println("3. Mostrar estructura");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el valor a insertar: ");
                    valor = sc.nextInt();
                    arbol.insertar(valor);
                    System.out.println("Valor insertado correctamente.");
                    break;
                case 2:
                    System.out.print("Ingrese el valor a eliminar: ");
                    valor = sc.nextInt();
                    arbol.eliminar(valor);
                    System.out.println("Valor eliminado correctamente (si existía).");
                    break;
                case 3:
                    System.out.println("\nEstructura actual del árbol:");
                    arbol.mostrarEstructura();
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
