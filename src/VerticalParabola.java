public class VerticalParabola {
    public double x0; //корды верш
    public double y0; // напр и ширина
    public double a;

    public VerticalParabola(double x0, double y0, double a) {
        this.x0 = x0;
        this.y0 = y0;
        this.a = a;
    }

    public boolean isPointAboveParabola(double x, double y) { //выше граф- тру, ниже фолз
        return y > a * Math.pow(x - x0, 2) + y0;
    }
}