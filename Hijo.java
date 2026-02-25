public class Hijo extends Padre {
    protected String cilindrada;

    public Hijo(String marca, String modelo, String velMax, String cilindrada){
        super(marca,modelo,velMax);
        this.cilindrada = cilindrada;
    }
    @Override
    public void mostrarInfo(){
        System.out.println("MARCA: "+this.marca); 
        System.out.println("MODELO: "+this.modelo);
        System.out.println("VELOCIDAD MAXIMA: "+this.velMax);
        System.out.println("CILINDRADA: "+this.cilindrada);

    }
}