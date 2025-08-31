package Maquina;

public interface IMaquinaDispensadora 
{
    void setNext(IMaquinaDispensadora next);
    void dispensar(int cantidad);
}


