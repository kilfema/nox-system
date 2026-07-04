/* 
 * CLI ejecutable en terminal. Incluye el menú de inicio, con la opcion de añadir nuevas entradas,
 * ver las antiguas y eliminarlas.
 */
 
 import java.util.*;
 import java.io.*;

 public class Main {

  private static final CaptureService service = new CaptureService();

  public static void main(String[] args) {

   List<Capture> allCaptures = service.getCapturesWithText("Primera");

   for (Capture c : allCaptures) {
    System.out.print(c.getId());
    System.out.print(" | " + c.getContent());
    System.out.print(" | " + c.getCreatedAt());
    System.out.println("");
   }

  }

  /*
    static InboxService service = new InboxService();
    
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) throws IOException {
    
    System.out.println("\n\nBienvenido a Nox System\n");
    
    while (true) {
        
        System.out.println("\n1. Introducir entrada\n");
        
        System.out.println("2. Ver entradas\n");
        
        System.out.println("3. Eliminar entradas\n");
        
        System.out.println("4. Salir\n");
        
        String entrada = input.nextLine();
        
        if (entrada.equals("1")) tryAdd();
        
        else if (entrada.equals("2")) service.showItems();
        
        else if (entrada.equals("3")) tryRemove();
        
        else if (entrada.equals("4")) {
            
            input.close();
            return;
        
        } else System.out.println("Valor incorrecto. Introduce un número del 1 al 4\n\n");       
        
    }       
    }
    
    public static void tryAdd() throws IOException {
        
        System.out.println("\n\nIntroduce entrada:\n");
        
        String linia = input.nextLine();
        
        if (linia.isEmpty() || linia.isBlank()) System.out.println("El contenido debe contener texto");
        
        else service.addCapture(linia);
    }
    
    public static void tryRemove() throws IOException {
        
        System.out.println("\nIndica qué entrada quieres eliminar: \n");
        
        int entrada = Integer.parseInt(input.nextLine());
        
        if (service.checkListIndex(entrada)) service.removeItem(entrada);
            
        else System.out.println("No válido"); 
        
    }*/
 }
