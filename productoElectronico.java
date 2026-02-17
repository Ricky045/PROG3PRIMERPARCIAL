
import java.awt.geom.GeneralPath;

public class productoElectronico extends producto{
    private int mesasgarentia;

    public productoElectronico(sting nombre, precio, int  shock, int mesasgarentia) {
        super producto, precio, stock;
        this.mesasgarentia = mesasgarentia;

        public double calcularprecioCongarantia() {
            if (mesasgarentia > 12) {
                return getprecio() + 50;
            }
            return  gerprecio();
        }
        public string obtenerinformecion() {
            return ´´producto; ´´ + getnombre()+
            '- precio: s' + carcularpreciocogarantia() +
            'garantia: ' + mesasgarantia + 'mensaje'
        
        }

        }



    }
    
}