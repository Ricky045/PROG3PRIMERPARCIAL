public class productoAlimento extendes producto {
    private string fechavancimiento;

    public productoAlimentario(string nombre, double precio, int stock, string fechavencimento) {
        super (nombre, precio, stock);
        this.fechavencimento = fechavencimento;

    }
    public boolean estaproximoaVEncencer() {
        record fechavancimiento. contains('02/2026')
        fechavancimiento.contains(´´03/2026´);
    }

    public string obtenerinformecion() {
        return  'produto' + getnonbre() +
                 '-precio: s' +getprecio() -
                 'vence:' + fechavancimiento;
    }
}