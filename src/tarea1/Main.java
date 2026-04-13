package tarea1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        User u = new User("admin", "admin123");
        
        System.out.println("=== Inicio de sesion ===");
        System.out.print("Usuario: ");
        String inputUser = sc.nextLine();
        System.out.print("Contrasena: ");
        String inputPsw = sc.nextLine();
        
        if (!u.validate(inputUser, inputPsw)) {
            System.out.println("Usuario o contrasena incorrectos. Cerrando...");
            sc.close();
            return;
        }
        
        System.out.println("Bienvenido al sistema!\n");
        System.out.print("Cuantas personas desea registrar? ");
        int n = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        
        Person[] persons = new Person[n];
        
        String opcion = "";
        
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("REGISTRAR    [r]");
            System.out.println("LISTAR       [l]");
            System.out.println("BUSCAR       [s]");
            System.out.println("ACTUALIZAR   [u]");
            System.out.println("SALIR        [x]");
            System.out.print("Opcion: ");
            opcion = sc.nextLine();
            
            switch (opcion) {
            
            case "r":
                int libre = -1;
                for (int i = 0; i < persons.length; i++) {
                    if (persons[i] == null) {
                        libre = i;
                        break;
                    }
                }
                
                if (libre == -1) {
                    System.out.println("No hay espacio para mas personas.");
                    break;
                }
              
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Edad: ");
                int edad = sc.nextInt();
                sc.nextLine();
                System.out.print("Telefono: ");
                long telefono = sc.nextLong();
                sc.nextLine();
                System.out.print("Cedula: ");
                int cedula = sc.nextInt();
                sc.nextLine();
                
                persons[libre] = new Person(nombre, edad, telefono, cedula);
                System.out.println("Persona registrada.");
                break;
                
            case "l":
                System.out.println("\n-- Lista de nombres --");
                boolean hayAlguien = false;
                for (int i = 0; i < persons.length; i++) {
                    if (persons[i] != null) {
                        System.out.println(i + ". " + persons[i].getName());
                        hayAlguien = true;
                    }
                }
                if (!hayAlguien) {
                    System.out.println("No hay personas registradas.");
                }
                break;
                
            case "s":
                System.out.print("Nombre a buscar: ");
                String buscar = sc.nextLine();
                boolean encontre = false;
                for (int i = 0; i < persons.length; i++) {
                    if (persons[i] != null) {
                        if (persons[i].getName().equalsIgnoreCase(buscar)) {
                            System.out.println(persons[i].info());
                            encontre = true;
                        }
                    }
                }
                if (!encontre) {
                    System.out.println("No se encontro a " + buscar);
                }
                break;
                
            case "u":
                System.out.print("Posicion a actualizar (0 - " + (n-1) + "): ");
                int pos = sc.nextInt();
                sc.nextLine();
                
                if (pos < 0 || pos >= n) {
                    System.out.println("Posicion invalida.");
                    break;
                }
                if (persons[pos] == null) {
                    System.out.println("Esa posicion esta vacia.");
                    break;
                }
                
                System.out.println("Datos actuales: " + persons[pos].info());
                
                System.out.print("Nuevo nombre: ");
                String nuevoNombre = sc.nextLine();
                System.out.print("Nueva edad: ");
                int nuevaEdad = sc.nextInt();
                sc.nextLine();
                System.out.print("Nuevo telefono: ");
                long nuevoTel = sc.nextLong();
                sc.nextLine();
                System.out.print("Nueva cedula: ");
                int nuevaCedula = sc.nextInt();
                sc.nextLine();
                
                persons[pos].setName(nuevoNombre);
                persons[pos].setAge(nuevaEdad);
                persons[pos].setPhone(nuevoTel);
                persons[pos].setCedula(nuevaCedula);
                System.out.println("Registro actualizado.");
                break;
                
            case "x":
                System.out.println("Saliendo...");
                break;
                
            default:
                System.out.println("Opcion no valida, intente de nuevo.");
            }
            
        } while (!opcion.equals("x"));
        
        sc.close();
    }
}