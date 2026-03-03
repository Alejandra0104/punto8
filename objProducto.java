public class objProducto 
{
    private String nombre;
    private double peso;
    private char tipo;
    
    public objProducto() {
    }
    public objProducto(String nombre, double peso, char tipo) {
        this.nombre = nombre;
        this.peso = peso;
        this.tipo = tipo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public char getTipo() {
        return tipo;
    }
    public void setTipo(char tipo) {
        this.tipo = tipo;
    }
    
    
}
