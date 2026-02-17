import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Incidencia> lista = new ArrayList<>();
        int opcion;
        int contadorId = 1;

        do {
            System.out.println("");
            System.out.println("1. Regitral precio");
            System.out.println("2. Listar precio");
            System.out.println("3. Buscar por numero");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            try {

                switch (opcion) {

                    case 1:
                        System.out.print("Descripción: ");
                        String descripcion = sc.nextLine();

                        System.out.print("Fecha (dd/MM/yyyy): ");
                        String fecha = sc.nextLine();

                        System.out.print("Prioridad (ALTA, MEDIA, BAJA): ");
                        String prioridad = sc.nextLine();

                        Incidencia nueva = new Incidencia(contadorId++, descripcion, fecha, prioridad);
                        lista.add(nueva);

                        System.out.println("Incidencia registrada correctamente.");
                        break;

                    case 2:
                        if (lista.isEmpty()) {
                            System.out.println("No hay incidencias registradas.");
                        } else {
                            for (Incidencia i : lista) {
                                System.out.println(i);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese palabra clave: ");
                        String palabra = sc.nextLine().toLowerCase();

                        boolean encontrada = false;

                        for (Incidencia i : lista) {
                            if (i.getDescripcion().toLowerCase().contains(palabra)) {
                                System.out.println(i);
                                encontrada = true;
                            }
                        }

                        if (!encontrada) {
                            System.out.println("nombre.");
                        }
                        break;

                    case 0:
                        System.out.println("precio.");
                        break;

                    default:
                        System.out.println("stock.");

                }

            } catch (DescripcionInvalidaException |
                     PrioridadInvalidaException |
                     FechaInvalidaException ) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Entrada inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
