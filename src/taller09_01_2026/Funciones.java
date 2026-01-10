package taller09_01_2026;

import java.util.Scanner;

// Lo que busco con esta clase funciones e spoder optimizar todo lo posible desde el exterior con tal de tener el main mas limpio
public class Funciones {

   // La funcion validador se va a encargar en base a 2 parametros de rango y un mensaje en validar de que lo que se digite sea realmente un numero
   // sobre las opciones disponibles
   public int validador(int minValue, int maxValue, String mensaje) {
        boolean validador = false;
        int op = 0;
        do {
            try {
                System.out.println(mensaje);
                op = new Scanner(System.in).nextInt();
                while (op < minValue || op > maxValue) {
                    System.out.println("Opcion no valida, ingresa nuevamente");
                    op = new Scanner(System.in).nextInt();
                }
                validador = true;
            } catch (Exception e) {
                System.out.println("Error porfavor Ingrese solo numeros");
            }
        } while (validador == false);
        return op;
    }
   
   // La funcion mostrar pacientes es un StringBuilder que lo que hace es mostrar los datos de los pacientes segun un c dat
   // que sea leido, lo hice con appends y como StringBuilder como para limpiar un poco el main
   public String mostrarPacientes(Clinica_David_Carrillo c) {
       StringBuilder rta = new StringBuilder();
        if (c != null) {
            
            rta.append("############################################################################\n");
            rta.append("#################Informacion Paciente por Paciente #########################\n");
            rta.append("Nombre: " + c.getNombrePaciente() + "\n");
            rta.append("Numero Documento: " + c.getCc() + "\n");
            rta.append("Edad: " + c.getEdadPaciente() + "\n");
            rta.append("Motivo de la coonsulta: " + c.getMotivoConsulta() + "\n");
            rta.append("Telefono: \n" + c.getTelefonoPaciente().replace(",","\n")).append("\n");
            rta.append("Tipo Paciente: " + c.getTipoPaciente() + "\n");
            rta.append("Estado Paciente: " + c.getEstadoPaciente());
        }
        return rta.toString();
    }
   
}
