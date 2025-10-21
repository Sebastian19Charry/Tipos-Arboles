import java.util.Scanner;

class NodoRN {
    int valor;
    char color;
    NodoRN izquierda, derecha, padre;

    NodoRN(int valor) {
        this.valor = valor;
        this.color = 'R'; // Rojo por defecto
    }
}

class ArbolRojoNegro {
    private NodoRN raiz;
    private final NodoRN NULO;

    ArbolRojoNegro() {
        NULO = new NodoRN(0);
        NULO.color = 'N';
        NULO.izquierda = null;
        NULO.derecha = null;
        raiz = NULO;
    }

    public void insertar(int valor) {
        NodoRN nodo = new NodoRN(valor);
        nodo.padre = null;
        nodo.izquierda = NULO;
        nodo.derecha = NULO;

        NodoRN y = null;
        NodoRN x = this.raiz;

        while (x != NULO) {
            y = x;
            if (nodo.valor < x.valor)
                x = x.izquierda;
            else
                x = x.derecha;
        }

        nodo.padre = y;
        if (y == null)
            raiz = nodo;
        else if (nodo.valor < y.valor)
            y.izquierda = nodo;
        else
            y.derecha = nodo;

        if (nodo.padre == null) {
            nodo.color = 'N';
            return;
        }

        if (nodo.padre.padre == null)
            return;

        arreglarInsertar(nodo);
    }

    private void arreglarInsertar(NodoRN k) {
        NodoRN u;
        while (k.padre.color == 'R') {
            if (k.padre == k.padre.padre.derecha) {
                u = k.padre.padre.izquierda;
                if (u.color == 'R') {
                    u.color = 'N';
                    k.padre.color = 'N';
                    k.padre.padre.color = 'R';
                    k = k.padre.padre;
                } else {
                    if (k == k.padre.izquierda) {
                        k = k.padre;
                        rotacionDerecha(k);
                    }
                    k.padre.color = 'N';
                    k.padre.padre.color = 'R';
                    rotacionIzquierda(k.padre.padre);
                }
            } else {
                u = k.padre.padre.derecha;
                if (u.color == 'R') {
                    u.color = 'N';
                    k.padre.color = 'N';
                    k.padre.padre.color = 'R';
                    k = k.padre.padre;
                } else {
                    if (k == k.padre.derecha) {
                        k = k.padre;
                        rotacionIzquierda(k);
                    }
                    k.padre.color = 'N';
                    k.padre.padre.color = 'R';
                    rotacionDerecha(k.padre.padre);
                }
            }
            if (k == raiz)
                break;
        }
        raiz.color = 'N';
    }

    private void rotacionIzquierda(NodoRN x) {
        NodoRN y = x.derecha;
        x.derecha = y.izquierda;
        if (y.izquierda != NULO)
            y.izquierda.padre = x;
        y.padre = x.padre;
        if (x.padre == null)
            raiz = y;
        else if (x == x.padre.izquierda)
            x.padre.izquierda = y;
        else
            x.padre.derecha = y;
        y.izquierda = x;
        x.padre = y;
    }

    private void rotacionDerecha(NodoRN x) {
        NodoRN y = x.izquierda;
        x.izquierda = y.derecha;
        if (y.derecha != NULO)
            y.derecha.padre = x;
        y.padre = x.padre;
        if (x.padre == null)
            raiz = y;
        else if (x == x.padre.derecha)
            x.padre.derecha = y;
        else
            x.padre.izquierda = y;
        y.derecha = x;
        x.padre = y;
    }

    public void imprimirEstructura(NodoRN nodo, String prefijo, boolean esIzquierda) {
        if (nodo != NULO) {
            System.out.println(prefijo + (esIzquierda ? "├── " : "└── ") + nodo.valor + "(" + nodo.color + ")");
            imprimirEstructura(nodo.izquierda, prefijo + (esIzquierda ? "│   " : "    "), true);
            imprimirEstructura(nodo.derecha, prefijo + (esIzquierda ? "│   " : "    "), false);
        }
    }

    public NodoRN getRaiz() {
        return raiz;
    }
}

public class ArbolRojoNegroConMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolRojoNegro arbol = new ArbolRojoNegro();
        int opcion, valor;

        do {
            System.out.println("\n=== MENÚ ÁRBOL ROJO-NEGRO ===");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Mostrar estructura");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese valor: ");
                    valor = sc.nextInt();
                    arbol.insertar(valor);
                    break;
                case 2:
                    System.out.println("\nEstructura del árbol Rojo-Negro:");
                    arbol.imprimirEstructura(arbol.getRaiz(), "", false);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
