public class Main{
    public static void main(String[] args) {
        //Creo una instancia
        Mascotas mascota1 = new  Mascotas();
        mascota1.nombre="Solovino";
        mascota1.raza="Golden";
        mascota1.color="Azul";
        mascota1.mostrarInfo();


        Mascotas mascota2 = new  Mascotas();
        mascota2.nombre="Obed";
        mascota2.raza="Border";
        mascota2.color="Negro";
        mascota2.mostrarInfo();


        Mascotas mascota3 = new  Mascotas();
        mascota3.nombre="Carlos";
        mascota3.raza="Bulldog";
        mascota3.color="Cafe";
        mascota3.mostrarInfo();
    }
}