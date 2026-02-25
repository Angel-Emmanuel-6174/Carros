public class Padre {
    protected String marca, modelo, velMax;

    public Padre(String marca, String modelo, String velMax){
        this.marca = marca;
        this.modelo = modelo;
        this.velMax = velMax;
    }

    public void mostrarInfo(){
        System.out.println("MARCA: "+this.marca);   
        System.out.println("MODELO: "+this.modelo);   
        System.out.println("VELOCIDAD MAXIMA: "+this.velMax);   
    }

}