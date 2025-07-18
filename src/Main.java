//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static Dual f(Dual x) {
        return x.cos();
    }

    public static void main(String[] args) {

        Dual X = new Dual(1,1);
        f(X).print();
    }


}