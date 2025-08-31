public class App 
{
    public static void main(String[] args) throws Exception 
        {
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            System.out.println("Bienvenido a la máquina dispensadora");
            String opcion = "";
            while (true) 
            {
                System.out.println("Presione S para continuar o N para salir:");
                opcion = scanner.nextLine().trim().toUpperCase();
                if (opcion.equals("N")) {
                    System.out.println("Gracias por usar la máquina dispensadora. ¡Hasta luego!");
                    break;
                } else if (opcion.equals("S")) {
                    System.out.println("Continuando con la dispensación...");
                    
                    Maquina.IMaquinaDispensadora d100 = new Maquina.handlers.Dispensador100000();
                    Maquina.IMaquinaDispensadora d50 = new Maquina.handlers.Dispensador50000();
                    Maquina.IMaquinaDispensadora d20 = new Maquina.handlers.Dispensador20000();
                    Maquina.IMaquinaDispensadora d10 = new Maquina.handlers.Dispensador10000();
                    Maquina.IMaquinaDispensadora d5 = new Maquina.handlers.Dispensador5000();
                    d100.setNext(d50);
                    d50.setNext(d20);
                    d20.setNext(d10);
                    d10.setNext(d5);
                
                    System.out.print("Ingrese la cantidad a dispensar: ");
                    int cantidad;
                    try {
                        cantidad = Integer.parseInt(scanner.nextLine().trim()); 
                        d100.dispensar(cantidad);
                    } catch (NumberFormatException e) {
                        System.out.println("Cantidad inválida. Intente de nuevo.");
                    }
                } else {
                    System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
            scanner.close();
        }
}