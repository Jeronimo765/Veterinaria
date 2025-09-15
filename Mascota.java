public class Mascota {
    String nombre;
    String tipoAnimal;
    Integer edad;
    Mascota[] listaMascotas = new Mascota[100];
    int totalMascotas = 0;

    public Mascota(String nombre, String tipoAnimal, Integer edad) {
        this.nombre = nombre;
        this.tipoAnimal = tipoAnimal;
        this.edad = edad;
    }

    public void registrarMascota(Mascota mascota) {
        listaMascotas[totalMascotas] = mascota;
        totalMascotas++;
        System.out.println("Mascota registrada: " + mascota.nombre);
    }
}