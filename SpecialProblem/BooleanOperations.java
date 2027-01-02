class BooleanOperation{
public void textbook() {
int a = 10;
int b = 5;
int c = 0;

boolean result = (a > b) && (b > c) || (a < c);

System.out.println(result);
}

  public static boolean check() {
        int x = 10;
        int y = 20;
        int z = 30;

        return (x < y && y > z) || (x < z && y < z);
    }

    public static void main(String[] args) {
        System.out.println(check());
    }

  public static boolean test() {
        int a = 5;
        int b = 10;
        int c = 0;

        return (a > b) && (b / c > 2)
                || (a < b) && (b > c);
    }

    public static void main(String[] args) {
        System.out.println(test());
    }

  public static boolean calculate() {
        int x = 15;
        int y = 10;
        int z = 5;

        return !(x < y) && (y > z || x == 15)
                && !(z > x && y < x);
    }

    public static void main(String[] args) {
        System.out.println(calculate());
    }

  public static boolean check() {
        int a = 5;
        int b = 10;

        boolean result = (a++ > 5) && (++b > 10)
                      || (a > 5 && b++ > 10);

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        return result;
    }

    public static void main(String[] args) {
        System.out.println(check());
    }


  public static boolean test() {
        int a = 3;
        int b = 5;

        boolean result = (++a > 3)
                && (b++ > 5)
                || (++b > 6)
                && (a++ > 4);

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        return result;
    }

    public static void main(String[] args) {
        System.out.println(test());
    }

  public static boolean calculate() {
        int x = 2;
        int y = 4;
        int z = 6;

        boolean result = (++x > 2)
                || (y++ < 4 && ++z > 6)
                && (x++ == 3 || --y == 4);

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("z = " + z);

        return result;
    }

    public static void main(String[] args) {
        System.out.println(calculate());
    }

  public static boolean calculate() {
        int a = 5;
        int b = 3;
        int c = 7;

        boolean result = (a++ > 5)
                || (++b > 3 && c++ < 7)
                || (--a == 5 && ++c > 7);

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);

        return result;
    }

    public static void main(String[] args) {
        System.out.println(calculate());
    }
}
