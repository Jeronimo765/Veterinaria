public class Cita {
    String fecha;
    String hora;
    String motivo;
    Mascota mascota;

    public Cita(String fecha, String hora, String motivo, Mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.mascota = mascota;
    }

    public void agendarCita() {
        System.out.println("Fecha: " + fecha + ", Hora: " + hora + ", Motivo: " + motivo + ", Mascota: " + mascota.nombre);
    }
}