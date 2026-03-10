public class Main {

    public static void main(String[] args) {

        ArCondicionado ar = new ArCondicionado(1, "Sala 1");
        Lampada lamp = new Lampada(2, "Sala 2");
        SensorDePresenca sensor = new SensorDePresenca(3, "Corredor");

        ar.ligar();
        lamp.ligar();

        ar.estado();
        lamp.estado();

        sensor.estado();
        sensor.lerDados();
    }
}