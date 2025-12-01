import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;

public class Login {
    public static void main(String [] args){
        //variable contador // Varialbe retardo
        int contador = 0;
        int retardo = 3000; // 3 segundos


        //REGISTRO
        //Variables (credenciales de la cuenta de usuario)
        String contrasenia_cuenta;
        String correo_cuenta;
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Registrarse: ---");

        System.out.println("Inroduce una dirección de correo electrónico");
        correo_cuenta = sc.next();

        System.out.println("Indica una contraseña");
        contrasenia_cuenta =sc.next();

        Timer temporizador = new Timer(retardo, new ActionListener() { // Hacemos uso del evento ActionListener
            @Override
            public void actionPerformed(ActionEvent e) {    // Sobreescribimos el método actionPerformed del evento

            }
        });


        //LOGIN
        //Variables (credenciales de la cuenta de usuario)
        String contrasena_login;
        String cuenta_login;

        // Inciamos el temporizador
        temporizador.start();
        System.out.println("--- Logarse: ---");
        temporizador.stop();
        do{
            System.out.println("Introduce tu cuenta de usuario o dirección de correo electrónico");
            cuenta_login = sc.next();

            System.out.println("Contraseña: ");
            contrasena_login = sc.next();

            if((contrasena_login.equals(contrasenia_cuenta) == false) || (cuenta_login.equals(correo_cuenta) == false)){
                System.err.println("Credenciales incorrectas");
                // Aumentamos la variable a uno, contador por cada intento fallido
                contador++;

                if(contador >= 3 ){
                    System.err.println("Su cuenta ha sido bloqueada");
                    break;
                }
            }
        }while((correo_cuenta.equals(cuenta_login) == false) || (contrasenia_cuenta.equals(contrasena_login) == false));
        System.out.println("Bienvenido a LBitFit IT");
        sc.close();

    }
}
