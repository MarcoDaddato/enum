public class Rettangolo extends Forma{
    public Rettangolo(double base, double altezza, tipoForma tipo) {
        super(base, altezza, tipo);
    }

    @Override
    public void calcolaArea() {
        System.out.println("L'area del " + getTipo() +" è: " + getBase() * getAltezza());
    }
}
