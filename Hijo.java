public class Hijo extends Padre {
    protected String cilindrada;

    public Hijo(String marca, String modelo, String velMax, String cilindrada){
        super(marca,modelo,velMax);
        this.cilindrada = cilindrada;
    }
}