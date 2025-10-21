import java.util.Scanner;

class NodoAVL {
    int valor, altura;
    NodoAVL izquierda, derecha;

    NodoAVL(int d) {
        valor = d;
        altura = 1;
    }
}

class ArbolAVL {
    NodoAVL raiz;

    int altura(NodoAVL N) {
        return (N == null) ? 0 : N.altura;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    NodoAVL rotacionDerecha(NodoAVL y) {
        NodoAVL x = y.izquierda;
        NodoAVL T2 = x.derecha;
        x.derecha = y;
        y.izquierda = T2;
        y.altura = max(altura(y.izquierda), altura(y.derecha)) + 1;
        x.altura = max(altura(x.izquierda), altura(x.derecha)) + 1;
        return x;
    }

    NodoAVL rotacionIzquierda(NodoAVL x) {
        NodoAVL y = x.derecha;
        NodoAVL T2 = y.izquierda;
        y.izquierda = x;
        x.derecha = T2;
        x.altura = max(altura(x.izquierda), altura(x.derecha)) + 1;
        y.altura = max(altura(y.izquierda), altura(y.derecha)) + 1;
        return y;
    }

    int obtenerBalance(NodoAVL N) {
        return (N == null) ? 0 : altura(N.izquierda) - altura(N.derecha);
    }

    NodoAVL insertar(NodoAVL nodo, int valor) {
        if (nodo == null)
            return new NodoAVL(valor);

        if (valor < nodo.valor)
            nodo.izquierda = insertar(nodo.izquierda, valor);
        else if (valor > nodo.valor)
            nodo.derecha = insertar(nodo.derecha, valor);
        else
            return nodo;

        nodo.altura = 1 + max(altura(nodo.izquierda), altura(nodo.derecha));
        int balance = obtenerBalance(nodo);

        if (balance > 1 && valor < nodo.izquierda.valor)
            return rotacionDerecha(nodo);
        if (balance < -1 && valor > nodo.derecha.valor)
            return rotacionIzquierda(nodo);
        if (balance > 1 && valor > nodo.izquierda.valor) {
            nodo.izquierda = rotacionIzquierda(nodo.izquierda);
            return rotacionDerecha(nodo);
        }
        if (balance < -1 && valor < nodo.derecha.valor) {
            nodo.derecha = rotacionDerecha(nodo.derecha);
            return rotacionIzquierda(nodo);
        }
        return nodo;
    }

    void imprimirEstructura(NodoAVL nodo, String prefijo, boolean esIzquierda) {
        if (nodo != null) {
            System.out.println(prefijo + (esIzquierda ? "├── " : "└── ") + nodo.valor);
            imprimirEstructura(nodo.izquierda, prefijo + (esIzquierda ? "│   " : "    "), true);
            imprimirEstructura(nodo.derecha, prefijo + (esIzquierda ? "│   " : "    "), false);
        }
    }
}

public class ArbolAVLConMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolAVL arbol = new ArbolAVL();
        int opcion, valor;

        do {
            System.out.println("\n=== MENÚ ÁRBOL AVL ===");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Mostrar estructura del árbol");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese valor: ");
                    valor = sc.nextInt();
                    arbol.raiz = arbol.insertar(arbol.raiz, valor);
                    break;
                case 2:
                    System.out.println("\nEstructura del árbol AVL:");
                    arbol.imprimirEstructura(arbol.raiz, "", false);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
