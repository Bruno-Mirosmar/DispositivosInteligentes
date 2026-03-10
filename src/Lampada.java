public class Lampada extends dispositivosInteligentes implements Controle{
    private boolean ligada;

    public Lampada(int id, String local){
        super(id, local);
    }

    public void ligar(){
        ligada = true;
    }

    public void desligar(){
        ligada = false;
    }

    public void estado(){
        if(ligada){
            System.out.println("Lâmpada no " + local + " está Ligada");
        } else {
            System.out.println("Lâmpada no " + local + " está Desligada");
        }
    }
}

