package taller09_01_2026;

import java.util.Scanner;

public class main {
    
    // Por temas de practicidad declare esta funcion aqui ya que no es tan facil de hacer un append y demas como lo hicimos con la otra
    // Esta funcion lo que hace es preguntarnos si vamos a atender al paciente y actualizar el estado en caso de que sea verdadero
    // Tanto en el atender clientes y en el main, llame y declare la clase Funciones para poder usar el validador.
    static void atenderPacientes(Clinica_David_Carrillo c) {
        Funciones f = new Funciones();
        if (c != null && c.getEstadoPaciente().equals("registrado")) {
            System.out.println("#######################################################");
            System.out.println("Paciente: " + c.getNombrePaciente());
            System.out.println("Estado de disponibilidad: " +c.getEstadoPaciente());
            int opp = f.validador(1,2,"Quieres atender a este Paciente??\n1. SI\n2. NO");
            if(opp ==1){
                c.setEstadoPaciente("atendido");
                System.out.println("El estado del paciente fue actualizado");
            }else{
                System.out.println("El paciente sigue en espera");
            }
        }
    }
    
    public static void main(String args[]) {
       Funciones f = new Funciones();
        // Ya en la clase main lo que hacemos es crear nuestros 4 pacientes y un interfaz en el cual vamos a preguntar todos los datos
        // despues de preguntados y almacenado slos datos se los pasamos a nuestra clase objeto Clinica
        Clinica_David_Carrillo p1 = null;
        Clinica_David_Carrillo p2 = null;
        Clinica_David_Carrillo p3 = null;
        Clinica_David_Carrillo p4 = null;
        
        int opcion = 0;
        
        do {
            opcion = f.validador(1, 4, """
                                       ##############################################################
                                       1. Registrar pacientes
                                       2. Mostrar pacientes
                                       3. Atender pacientes
                                       4. Salir
                                       ##############################################################
                                       """);
            
            switch(opcion){
                case 1 :  
                    System.out.println("Ingrese el nombre del paciente: ");
                    String nombrePaciente = new Scanner(System.in).nextLine();
                    System.out.println("Ingrese el documento de identidad del paciente: ");
                    String ccPaciente = new Scanner(System.in).nextLine();
                    int edadPaciente = f.validador(0, 200, "Ingrese la edad del paciente ");
                    System.out.println("Ingrese el motivo ");
                    String motivoConsulta = new Scanner(System.in).nextLine();
                    System.out.println("Ingrese el telefono del paciente ");
                    String telefonoPaciente = new Scanner(System.in).nextLine();
                    
                    
                    // Aqui verificamso 1 por uno los cupos actuales de los paceintes que tenemos para llenar la capacidad propuesta la cual era de 4
                    if (p1 == null) {
                        p1 = new Clinica_David_Carrillo(nombrePaciente, ccPaciente, edadPaciente, motivoConsulta, telefonoPaciente, "registrado");
                    } else {
                        if (p2 == null) {
                            p2 = new Clinica_David_Carrillo(nombrePaciente, ccPaciente, edadPaciente, motivoConsulta, telefonoPaciente, "registrado");
                        } else {
                            if (p3 == null) {
                                p3 = new Clinica_David_Carrillo(nombrePaciente, ccPaciente, edadPaciente, motivoConsulta, telefonoPaciente, "registrado");
                            } else {
                                if (p4 == null) {
                                    p4 = new Clinica_David_Carrillo(nombrePaciente, ccPaciente, edadPaciente, motivoConsulta, telefonoPaciente, "registrado");
                                } else {
                                    
                                    // Al acabarse los cupos le decimos al usuario que lamentablemente ya no se pueden registrar mas pacientes
                                    System.out.println("""
                                                       #######################################################################
                                                       Los cupos actuales estan agotados, no se pueden registrar mas pacientes
                                                       #######################################################################
                                                       """);
                                }
                            }
                        }

                        }
                break;
                
                // En caso que se quieren mostrar los pacientes llamo la funcion asignada y esta los muestra.
                case 2: 
                    System.out.println(f.mostrarPacientes(p1));
                    System.out.println(f.mostrarPacientes(p2));
                    System.out.println(f.mostrarPacientes(p3));
                    System.out.println(f.mostrarPacientes(p4));
                break;
                
                case 3:
                // Y en el caso de atender como esta funcion esta en este mismo espacio solo se llama la funcion el con parametro del paciente y se acaba
                    atenderPacientes(p1);
                    atenderPacientes(p2);
                    atenderPacientes(p3);
                    atenderPacientes(p4);
                break;
            }            
        } while (opcion != 4);
        
    }
}
