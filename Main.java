public class Main {
    public static void main(String[] args) {

        Mascota m1 = new Mascota("Firulais", "Perro", 5);
        Mascota m2 = new Mascota("Michi", "Gato", 3);

        m1.registrarMascota(m1);
        m2.registrarMascota(m2);

        Cita c1 = new Cita("2025-09-01", "10:00", "Vacunación", m1);
        Cita c2 = new Cita("13-09-2025", "3:00", "Revisión general", m2);
        c1.agendarCita();
        c2.agendarCita();
    }
}