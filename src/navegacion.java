import java.util.ArrayDeque;
import java.util.Deque;

public class navegacion {

    public static void main(String[] args) {
        
        Deque <String> historial = new ArrayDeque<>();

        System.out.println("Metiendo paginas al historial");
        historial.push("wwww.google.com");
        historial.push("www.utez.edu.mx");
        historial.push("www.cbtis.com");

        System.out.println("quitando pagina");
        String eliminarPagina = historial.pop();
        System.out.println("Pagina eliminada:" + eliminarPagina);

        System.out.println("Pagina actual" + historial.peek());

        System.out.println("Agregando una nueva pagina");
        historial.push("www.facebook.com");

        
        System.out.println("\npaginas totales");

        for (String pagina : historial){

               System.out.println(pagina);
        }
            
        }
    
    
    }
    
