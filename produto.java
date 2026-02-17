public class produto{
    private stri nombre;
    private double precio;
    private int stock
    
    public producto(string nombre, double precio, int stock){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public sting getnombre(){
        return  nombre;
    }

    pubic double getprecio(){
        return precio;
    }

    public int gestock(){
        return stock;
    }

    public void setprecio(double precio){
        this.precio = precio;
    }

    public void setstock(int stock){
        this.stock = stock;
    }

    public void reducirstock(in cantidad){
        this.stock -= cantidad;
    }
}