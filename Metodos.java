import java.util.Scanner;
import java.util.Stack;

public class Metodos {
    
    public Stack<ObjDato> LlenarPila(Stack<ObjDato> p, Scanner sc){
        boolean continuar = true;

        while (continuar) {
            
            ObjDato o = new ObjDato();
            System.out.println("Digite el numero: ");
            o.setNumero(sc.nextInt());

            p.push(o);

            System.out.println("Desea ingresar otro numero 1) si, 2) no");
            int opt = sc.nextInt();

            if (opt == 2) {
                continuar = false;
            }
        }

        return p;
    }

    public void MostrarPila(Stack<ObjDato> p){
        for(ObjDato o : p){
            System.out.println(o.getNumero() + " ");
        }
        System.out.println();

    }

    public Stack<ObjDato> EliminarPila(Stack<ObjDato> p, Scanner sc) {
        
        System.out.println("Ingrese el numero a eliminar");
        int eliminar = sc.nextInt();

            Stack<ObjDato> aux = new Stack<>();

        while (!p.isEmpty()) {

        
            ObjDato o = p.pop();

            if (o.getNumero() != eliminar) {
                aux.push(o);
            }      
        }

        while (!aux.isEmpty()) {
            p.push(aux.pop());
            
        }
        return p;
    }


    public Stack<ObjDato> ModificarPila(Stack<ObjDato> p, Scanner sc) {

        System.out.println("Numero a cambiar");
        int buscar = sc.nextInt();
        
        System.out.println("Nuevo numero");
        int nuevo = sc.nextInt();

        for(ObjDato o : p){
            if (o.getNumero() == buscar) {
                o.setNumero(nuevo);
            }
        }

        
        return p;
        }
        
    }
