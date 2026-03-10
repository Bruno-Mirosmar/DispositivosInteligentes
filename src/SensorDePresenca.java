public class SensorDePresenca extends dispositivosInteligentes{

    public SensorDePresenca(int id, String local){
        super(id, local);
    }

    public void estado(){
        System.out.println("Sensor de presença no " + local + " está ativo.");
    }

    public void lerDados(){
        System.out.println("Detectando presença no " + local);
    }
}
