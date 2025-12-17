import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una expresión: ");
        String expresion = scanner.nextLine();
        scanner.close();
        try {
            AnalizadorSintactico parser = new AnalizadorSintactico(expresion);
            Nodo raiz = parser.parse();
            
            System.out.print("PreOrder: ");
            ArbolSintactico.preOrder(raiz);
            System.out.println();
            
            System.out.print("InOrder: ");
            ArbolSintactico.inOrder(raiz);
            System.out.println();
            
            System.out.print("PostOrder: ");
            ArbolSintactico.postOrder(raiz);
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}