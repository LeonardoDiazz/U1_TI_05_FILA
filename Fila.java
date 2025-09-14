import java.util.ArrayList;

public class Fila {
    public static void main(String[] args) {
        ArrayList<String> cola = new ArrayList<>();

        // Agregar 3 documentos
        cola.add("Documento1.pdf");
        cola.add("Documento2.docx");
        cola.add("Documento3.pptx");
        System.out.println("Después de agregar 3 documentos: " + cola);

        // Atender (imprimir) el primero
        String atendido = cola.remove(0); 
        System.out.println("Se atendió primero: " + atendido);
        System.out.println("Luego de atender el primero: " + cola);

        // Agregar otro documento al final
        cola.add("Documento4.pdf");
        System.out.println("Lueg de agregar otro documento: " + cola);
    }
}
