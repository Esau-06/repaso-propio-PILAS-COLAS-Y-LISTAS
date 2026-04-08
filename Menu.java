import java.util.Scanner;
import java.util.Stack;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();
        Stack<ObjDato> pila = new Stack<>();
        boolean seguir = true;

        while (seguir) {        
            System.out.println("1) Para llenar la pila");
            System.out.println("2) Mostrar Pila");
            System.out.println("3) Eliminar repetido");
            System.out.println("4) Modificar Pila");
            System.out.println("5) salir");

            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    pila = m.LlenarPila(pila, sc);
                    break;
                case 2:
                    m.MostrarPila(pila);
                    break;
                case 3:
                    pila = m.EliminarPila(pila, sc);
                    break;
                case 4:
                    pila = m.ModificarPila(pila, sc);
                    break;
                case 5:
                    seguir = false;
                    break;
            }

        }
        }
}
