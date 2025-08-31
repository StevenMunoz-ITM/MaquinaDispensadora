package Maquina.handlers;

import Maquina.IMaquinaDispensadora;

public class Dispensador5000 implements IMaquinaDispensadora {
    private IMaquinaDispensadora next;

    @Override
    public void setNext(IMaquinaDispensadora next) {
        this.next = next;
    }

    @Override
    public void dispensar(int cantidad) {
        if (cantidad % 5000 != 0) {
            System.out.println("Error: La cantidad debe ser múltiplo de $5.000");
            return;
        }
        if (cantidad >= 5000) {
            int num = cantidad / 5000;
            int resto = cantidad % 5000;
            System.out.println("Dispensando " + num + " billete(s) de $5.000");
            if (resto != 0 && next != null) {
                next.dispensar(resto);
            }
        } else if (next != null) {
            next.dispensar(cantidad);
        } else if (cantidad != 0) {
            System.out.println("No se puede dispensar la cantidad: " + cantidad);
        }
    }
}
