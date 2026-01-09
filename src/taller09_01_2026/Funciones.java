package taller09_01_2026;


public class Funciones {

   String nombrePaciente;
   String cc;
   int edadPaciente;
   String motivoConsulta;
   String telefonoPaciente;
   String tipoPaciente;
   String estadoPaciente;

    public Funciones(String nombrePaciente, String cc, int edadPaciente, String motivoConsulta, String telefonoPaciente, String tipoPaciente, String estadoPaciente) {
        this.nombrePaciente = nombrePaciente;
        this.cc = cc;
        this.edadPaciente = edadPaciente;
        this.motivoConsulta = motivoConsulta;
        this.telefonoPaciente = telefonoPaciente;
        this.tipoPaciente = mayoriaEdad();
        this.estadoPaciente = estadoPaciente;
    }
    
    String mayoriaEdad(){
        if (edadPaciente < 18) {
            return "Menor";
        }else{
            return "Adulto";
        }
    }
    
    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getCc() {
        return cc;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }

    public int getEdadPaciente() {
        return edadPaciente;
    }

    public void setEdadPaciente(int edadPaciente) {
        this.edadPaciente = edadPaciente;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getTelefonoPaciente() {
        return telefonoPaciente;
    }

    public void setTelefonoPaciente(String telefonoPaciente) {
        this.telefonoPaciente = telefonoPaciente;
    }

    public String getTipoPaciente() {
        return tipoPaciente;
    }


    public String getEstadoPaciente() {
        return estadoPaciente;
    }

    public void setEstadoPaciente(String estadoPaciente) {
        this.estadoPaciente = estadoPaciente;
    }
   
   
}
