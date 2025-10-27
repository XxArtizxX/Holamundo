package prueba1_1;

public class Clase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        Cuenta cuenta1 = new Cuenta("Juan Pérez");
        Cuenta cuenta2 = new Cuenta("Ana López", 150.75);

        System.out.println(cuenta1);
        System.out.println(cuenta2);

        cuenta1.ingresar(200);
        cuenta1.retirar(50);
        cuenta2.retirar(200); 

        System.out.println("\nDespués de las operaciones:");
        System.out.println(cuenta1);
        System.out.println(cuenta2);
    }
}

class Cuenta {
    private String titular;
    private double cantidad;


    public Cuenta(String titular) {
        this.titular = titular;
        this.cantidad = 0.0;
    }

    
    public Cuenta(String titular, double cantidad) {
        this.titular = titular;
        this.cantidad = cantidad;
    }

    
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    
    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            this.cantidad += cantidad;
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0) {
            this.cantidad -= cantidad;
            if (this.cantidad < 0) {
                this.cantidad = 0;
            }
        }
    }

    public String toString() {
        return "Titular: " + titular + " | Cantidad: " + cantidad;
    }
}