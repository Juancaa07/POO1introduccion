import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner teclado = new Scanner(System.in);

  // CLASE  -  OBJETO  - INSTANCIA

     Vehiculo v1= new Vehiculo();
     v1.setModelo("Mazda");
     v1.setNumMotor("abc123");
     v1.setSerial("123456789");

     System.out.println(v1.toString());


     Vehiculo v2 = new Vehiculo("ford","XYZ456","xyz987654321");
     System.out.println(v2.toString());

     //Datos de usuario
     Vehiculo v3 = new Vehiculo();
     System.out.println("INGRESE MODELO DE VEHICULO");
     v3.setModelo(teclado.next());

     System.out.println("INGRESE NUMERO DE LMOTOR DE VEHICULO");
     v3.setNumMotor(teclado.next());

     System.out.println("INGRESE NUM DE SERIAL  DE VEHICULO");
     v3.setSerial(teclado.next());
     System.out.println(v3.toString());
    }
}