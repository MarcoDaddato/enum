enum tipoForma{
    Rettangolo,
    Triangolo
}


public abstract class Forma {
    private double base;
    private double altezza;
    private tipoForma tipo;

    public Forma(double base, double altezza, tipoForma tipo){
        setBase(base);
        setAltezza(altezza);
        setTipo(tipo);
    }

    public double getBase() { return base; }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltezza() {
        return altezza;
    }

    public void setAltezza(double altezza) {
        this.altezza = altezza;
    }

    public tipoForma getTipo() {
        return tipo;
    }

    public void setTipo(tipoForma tipo) {
        this.tipo = tipo;
    }

    public abstract void calcolaArea();
}