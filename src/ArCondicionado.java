public class ArCondicionado extends dispositivosInteligentes implements Controle {

    private boolean ligado;

    public ArCondicionado(int id, String local){
        super(id, local);
    }

    public void ligar(){
        ligado = true;
    }

    public void desligar(){
        ligado = false;
    }

    public void estado(){
        if(ligado){
            System.out.println("Ar-condicionado no " + local + " está Ligado");
        } else {
            System.out.println("Ar-condicionado no " + local + " está Desligado");
        }
    }
}