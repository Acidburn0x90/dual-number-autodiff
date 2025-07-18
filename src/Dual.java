public class Dual {
    private double real;
    private double dual;

    public Dual(double real, double dual) {
        this.real = real;
        this.dual = dual;
    }

    public void print() {
        System.out.println("〈" + this.real + ", " + this.dual + "ε〉");
    }

    public Dual add(Dual dual) {
        return  new Dual(this.real + dual.real, this.dual + dual.dual);
    }
    public Dual add(double num) {
        return  new Dual(this.real + num, this.dual);
    }

    public Dual sub(Dual dual) {
        return new Dual(this.real - dual.real, this.dual - dual.dual);
    }
    public Dual sub(double num) {
        return new Dual(this.real - num, this.dual);
    }

    public Dual mul(Dual dual) {
        return new Dual(this.real * dual.real, this.real * dual.dual + this.dual * dual.dual);
    }
    public Dual mul(double num) {
        return new Dual(this.real * num, this.dual * num);
    }

    public Dual div(Dual dual) {
        if (dual.real == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return new Dual(this.real / dual.real, (this.real * dual.dual - dual.real * this.dual) / (dual.real * dual.real));
    }
    public Dual div(double num) {
        if (num == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return new Dual(this.real / num, this.dual / num);
    }

    public Dual sin() {
        return new Dual(Math.sin(this.real), this.dual * Math.cos(this.real));
    }

    public Dual cos() {
        return new Dual(Math.cos(this.real), -1 * (this.dual * Math.sin(this.real)));
    }

//    public Dual tan() {
//        return this.sin().div(this.cos());
//    }

    public Dual exp() {
        return new Dual(Math.exp(this.real), this.dual * Math.exp(this.real));
    }

    public Dual log() {
        if (this.real <= 0) {
            throw new ArithmeticException("Log of <= 0");
        }
        return new Dual(Math.log(this.real), this.dual / this.real);
    }

    public Dual pow(double k) {
        return new Dual(Math.pow(this.real, k), this.dual * k * Math.pow(this.real, k - 1));
    }

    public Dual abs() {
        return new Dual(Math.abs(this.real), this.dual * Math.signum(this.real));
    }

}
