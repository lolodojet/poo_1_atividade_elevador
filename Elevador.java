public class Elevador{
    private int andarAtual;
    private int capacidade;
    private boolean portaAberta;
    private boolean emMovimento;
    private int direcao;
    private int parada;
    private int totalAndares;

    Elevador(){

    }

    Elevador(int andarAtual, int capacidade, boolean portaAberta, boolean emMovimento,
        int direcao, int parada, int totalAndares
    ){
        this.andarAtual = 0;
        this.totalAndares = 0;
        this.direcao = 0;
        this.capacidade = capacidade;
        this.parada = parada;
        this.portaAberta = false;
        this.emMovimento = false;
        

    }

    public void abrirPorta(){
        if (emMovimento == false){
            portaAberta = true;
            System.out.println("Porta Aberta");
        } else {
            System.out.println("A porta não pode abrir em movimento");
        }
        
    }

    public void mostrarAndar(){
        
    }
}