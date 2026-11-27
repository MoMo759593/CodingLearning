package part04;

public class Fraction {
    private int numer;
    private int denom;

    public Fraction(){this(0,1);}
    public Fraction(int numer){this(numer,1);}
    public Fraction(int numer, int denom){
        this.numer = numer;
        this.denom = denom;
        normalize();
    }
    public Fraction add(Fraction fr){
        Fraction t = new Fraction();
        t.numer = numer * fr.denom + denom * fr.numer;
        t.denom = denom * fr.denom;
        t.normalize();
        return t;
    }
    public Fraction subtract(Fraction fr){
        Fraction t = new Fraction();
        t.numer = numer * fr.denom - denom * fr.numer;
        t.denom = numer * fr.numer;
        t.normalize();
        return t;
    }
    public Fraction multiply(Fraction fr){
        return new Fraction(numer * fr.numer, denom * fr.denom);
    }
    public Fraction divide(Fraction fr){
        return new Fraction(numer * fr.denom, denom * fr.numer);
    }
    private int gcd(int n, int m){
        int g = 1;
        for (int k = 1; k <= n && k <= m; k++)
            if (n % k == 0 && m % k == 0) g = k;
        return g;
    }
    private void normalize(){
        if (denom == 0)
            throw new RuntimeException("分母不能为0");
        if (denom < 0){
            denom = -denom;
            numer = -numer;
        }
        int d = gcd(Math.abs(numer),Math.abs(denom));
        numer /= d;
        denom /= d;
    }

    @Override 
    public String toString(){
        if (denom == 1 || numer == 0) return "" + numer;
        return numer + "/" + denom;
    }

    public static void main(String[] args){
        Fraction a = new Fraction(3, -8);
        Fraction b = new Fraction(21, 15);
        System.out.println(a + " " + b);
        System.out.println("a + b = " + a.add(b));
        System.out.println("a - b = " + a.subtract(b));
        System.out.println("a * b = " + a.multiply(b));
        System.out.println("a / b = " + a.divide(b));
    }
}
