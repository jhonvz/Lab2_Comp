import java.util.*;
class Nodo {
    char valor;
    Nodo izquierda, derecha;
    
    public Nodo(char valor) {
        this.valor = valor;
        this.izquierda = this.derecha = null;
    }
}
class AnalizadorSintactico {
    private String expresion;
    private int index;
    
    public AnalizadorSintactico(String expresion) {
        this.expresion = expresion;
        this.index = 0;
    }
    
    public Nodo parse() {
        Nodo nodo = expresionE();
        if (index < expresion.length()) {
            throw new RuntimeException("Error de sintaxis");
        }
        return nodo;
    }
    
    private Nodo expresionE() {
        Nodo nodo = expresionT();
        while (index < expresion.length() && (expresion.charAt(index) == '+' || expresion.charAt(index) == '-')) {
            char operador = expresion.charAt(index++);
            Nodo nuevoNodo = new Nodo(operador);
            nuevoNodo.izquierda = nodo;
            nuevoNodo.derecha = expresionT();
            nodo = nuevoNodo;
        }
        return nodo;
    }
    
    private Nodo expresionT() {
        Nodo nodo = expresionF();
        while (index < expresion.length() && (expresion.charAt(index) == '*' || expresion.charAt(index) == '/')) {
            char operador = expresion.charAt(index++);
            Nodo nuevoNodo = new Nodo(operador);
            nuevoNodo.izquierda = nodo;
            nuevoNodo.derecha = expresionF();
            nodo = nuevoNodo;
        }
        return nodo;
    }
    
    private Nodo expresionF() {
        if (index >= expresion.length() || !Character.isDigit(expresion.charAt(index))) {
            throw new RuntimeException("Error de sintaxis");
        }
        return new Nodo(expresion.charAt(index++));
    }
}
public class ArbolSintactico {
    
    public static void preOrder(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor);
            preOrder(nodo.izquierda);
            preOrder(nodo.derecha);
        }
    }
    
    public static void inOrder(Nodo nodo) {
        if (nodo != null) {
            inOrder(nodo.izquierda);
            System.out.print(nodo.valor);
            inOrder(nodo.derecha);
        }
    }
    
    public static void postOrder(Nodo nodo) {
        if (nodo != null) {
            postOrder(nodo.izquierda);
            postOrder(nodo.derecha);
            System.out.print(nodo.valor);
        }
    }
}
