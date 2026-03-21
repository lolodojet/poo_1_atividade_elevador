public class Elevador{
    private int andarAtual;
    private boolean portaAberta;
    private int totalAndares;

    public Elevador(int totalAndares) {
        this.totalAndares = totalAndares;
        this.andarAtual = 0;
        this.portaAberta = false;
    }

    public void subir(){
        if (portaAberta){
            System.out.println("Feche a porta!");
            
        } else if (andarAtual < totalAndares){
            andarAtual++;
            System.out.println("Andar: "+ andarAtual);
        } else {
            System.out.println("Você está no último andar");
        }
    }

    public void descer(){
        if (portaAberta){
            System.out.println("Feche a porta!");
        } else if (andarAtual > 0){
            andarAtual--;
            System.out.println("Andar: "+ andarAtual);
        } else {
            System.out.println("Você está no térreo");
        }
    }

    public void abrirPorta(){
        portaAberta = true;
        System.out.println("Porta aberta!");
    }

    public void fecharPorta(){
        portaAberta = false;
        System.out.println("Porta fechada!");
    }

    public void mostrarAndar(){
        System.out.println("Andar atual: "+ andarAtual);
    }

    public void mostrarPorta(){
        if (portaAberta){
            System.out.println("Aberta");
        } else {
            System.out.println("Fechada");
        }
        
    }
}


