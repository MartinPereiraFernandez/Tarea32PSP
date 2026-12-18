import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;

public class ComparadorServicios {
    public static void main(String args[]){
        long media1 = 0;
        long media2 = 0;
        int caracteres1 = 0;
        int caracteres2 = 0;
        boolean responde1 = false;
        boolean responde2 = false;
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la primera url: ");
        String url1 = sc.nextLine();

        System.out.print("Introduce la segunda url: ");
        String url2 = sc.nextLine();

        HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).followRedirects(HttpClient.Redirect.NORMAL).build();

        try{
            HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(url1)).timeout(Duration.ofSeconds(5)).build();
            long total = 0;
            int caracteres = 0;

            for(int i = 0;i<3;i++){

                long inicio = System.nanoTime();
                HttpResponse<String> respuesta = cliente.send(peticion,HttpResponse.BodyHandlers.ofString());
                long fin = System.nanoTime();

                total += (fin-inicio);
                caracteres = respuesta.body().length();

            }
            media1 = total/3/1000000;
            caracteres1 = caracteres;
            responde1 = true;
        } catch (Exception e) {
            System.out.println("La web "+url1+" no responde");
        }

        try{

            HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(url2)).timeout(Duration.ofSeconds(5)).build();
            long total = 0;
            int caracteres = 0;

            for(int i = 0;i<3;i++){

                long inicio = System.nanoTime();
                HttpResponse<String> respuesta = cliente.send(peticion,HttpResponse.BodyHandlers.ofString());
                long fin = System.nanoTime();

                total += (fin-inicio);
                caracteres = respuesta.body().length();

            }
            media2 = total/3/1000000;
            caracteres2 = caracteres;
            responde2 = true;
        } catch (Exception e) {
            System.out.println("La web "+url2+" no responde");
        }


        if (responde1 && responde2) {
            if (media1 <= media2) {
                System.out.println("La web más rápida ha sido: " + url1 + " con una media de " + media1 + " ms");
            } else {
                System.out.println("La web más rápida ha sido: " + url2 + " con una media de " + media2 + " ms");
            }

            if (caracteres1 >= caracteres2) {
                System.out.println("La web con más contenido ha sido: " + url1 + " con " + caracteres1 + " caracteres");
            } else {
                System.out.println("La web con más contenido ha sido: " + url2 + " con " + caracteres2 + " caracteres");
            }
        } else if (responde1) {
            System.out.println("La web más rápida ha sido: " + url1 + " con una media de " + media1 + " ms");
            System.out.println("La web con más contenido ha sido: " + url1 + " con " + caracteres1 + " caracteres");
        } else if (responde2) {
            System.out.println("La web más rápida ha sido: " + url2 + " con una media de " + media2 + " ms");
            System.out.println("La web con más contenido ha sido: " + url2 + " con " + caracteres2 + " caracteres");
        } else {
            System.out.println("Ninguna de las dos webs ha respondido");
        }
    }

}
