public class Main {
    public static void main(String[] args) {
        
        Elevador elevador = new Elevador(10);

        elevador.mostrarAndar();
        elevador.abrirPorta();
        elevador.subir();

        System.out.println();

        elevador.fecharPorta();

        System.out.println();

        System.out.println("O elevador está subindo...");
        elevador.subir();
        System.out.println("Subindo...");
        elevador.subir();

        elevador.mostrarAndar();

        System.out.println();

        elevador.abrirPorta();
        elevador.fecharPorta();

        System.out.println();

        System.out.println("O elevador está descendo...");
        elevador.descer();
        System.out.println("Descendo...");
        elevador.descer();
        elevador.mostrarAndar();
        
    }
}
