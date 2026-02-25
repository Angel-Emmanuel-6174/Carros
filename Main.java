public class Main{
    public static void main(String[] args){
        Padre carro1 = new Padre("TOYOTA", "GR SUPRA","275km/h");
        carro1.mostrarInfo();
        Hijo carroHijo = new Hijo("TOYOTA", "GR SUPRA", "275km/h", "3.0 CC");
        carroHijo.mostrarInfo();
    }
}