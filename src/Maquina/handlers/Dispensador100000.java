package Maquina.handlers;

import Maquina.IMaquinaDispensadora;

public class Dispensador100000 implements IMaquinaDispensadora {
    private IMaquinaDispensadora next;

    @Override
    public void setNext(IMaquinaDispensadora next) {
        this.next = next;
    }

    @Override
    public void dispensar(int cantidad) {
        if (cantidad >= 100000) {
            int num = cantidad / 100000;
            int resto = cantidad % 100000;
            System.out.println("Dispensando " + num + " billete(s) de $100.000");
            if (resto != 0 && next != null) {
                next.dispensar(resto);
            } else if (resto != 0) {
                System.out.println("No se puede dispensar el resto: " + resto);
            }
        } else if (next != null) {
            next.dispensar(cantidad);
        } else {
            System.out.println("No se puede dispensar la cantidad: " + cantidad);
        }
    }
}
