import java.util.Scanner;

public class PArUstesLosquieroylosAmo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int respuesta = 0;
        String[] mensajes = {

                "¿Quieres ser mi novia? 1: sí  2: no",
                "¿quieres ser mi novia ? 1: si  2: no",
                "di que si, tu quieres y yo quiero 1:si  2: no",
                "vamos , di qeu si...... 1: sí  2: no",
                "si no dices que si me voy a tirar de un puente 1: sí  2: no",
                "¿enserio quieres que me tire de un puente?, di que si  1: sí  2: no",
                "por que eres tan mala , di que si  1: sí  2: no",
                "¿no quieres ser el novio para toda la vida de este loco ? 1: sí  2: no ",
                "no tienes mas opcion jaajajjaja 1: sí  ",
                "pero como si no estaba la opcion :( , vamos di que siii por favor 1: sí  2: no",
                "esta bien, me voy hacer respetar ya :( , ultima oportunidad 1: sí  2: no",
                "esta bien , ya se termino todo jajaja pero....... 1: sí  2: no",
                "1: sí  2: no",
                "1: sí  2: no",
                "¿la ulima? 1: sí  2: no",
                "vas a ser mia te lo prometo , pero dale 1: sí  2: no",
                "1: sí <----- bien,  2: no <------- este esta feo ",
                "el que diga que no, no se baña 1: sí  2: no"

        };
        int contador = 0;

        while (respuesta != 1) {

            System.out.println(mensajes[contador % mensajes.length]);

            respuesta = sc.nextInt();

            if (respuesta != 1) {
                contador++;
            }
        }

        System.out.println("¡Genial, aceptaste , ahora eres mi novia y futura esposa  💖 mia y solo mia ");

    }
}
