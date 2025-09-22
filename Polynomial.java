import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;
import java.util.HashMap;

class Polynomial {

    double coefficients[];
    int exponents[];
    
    public Polynomial () { // Since polynomials are additive, then a blank initialization should 
        this.coefficients = new double[0];
        this.exponents = new int[0];
    }

    public Polynomial(double[] coeff) {
        this.coefficients = coeff;
        this.exponents = new int[coeff.length];
        for (int i = 0; i < coeff.length; i++) {
            exponents[i] = i;
        }
    }

    public Polynomial(File f) {
        try {
            Scanner scanner = new Scanner(f);
            String polyString = scanner.nextLine();
            scanner.close();

            String regex="(?=[\\+\\-])";
            String[] splitTerms=polyString.split(regex);
            this.coefficients = new double[splitTerms.length];
            this.exponents = new int[splitTerms.length];

            for (int i = 0; i < splitTerms.length; i++) {
                String[] parsedTerm = splitTerms[i].split("x");
                boolean flag = true;

                if (parsedTerm.length==0) { // The term is 1x^1 written as "x"
                    this.exponents[i]=1;
                    this.coefficients[i]=1;

                    flag = false;

                } else if (parsedTerm.length==1) {
                    if (splitTerms[i].charAt(0) == 'x') { // Is like "x^n", "xn"
                        this.exponents[i]=Integer.parseInt(parsedTerm[0]);
                        this.coefficients[i]=1;

                        flag = false;

                    } else if (splitTerms[i].indexOf('x') != -1) { // Is like ax^1, "ax"
                        this.exponents[i]=1;
                    } else { // Doesn't have an x => ax^0 = "a"
                        this.exponents[i]=0;
                    }

                } else {
                    this.exponents[i]=Integer.parseInt(parsedTerm[1]);
                }

                if (flag) {
                    if (parsedTerm[0].equals("-")) {
                        this.coefficients[i]=-1;

                    } else if (parsedTerm[0].equals("+")) {
                        this.coefficients[i]=1;

                    } else if (parsedTerm[0].equals("")) {
                        this.coefficients[i]=1;
                    } else {
                        this.coefficients[i]=Double.parseDouble(parsedTerm[0]);

                    }

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void collectTerms () {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i != this.coefficients.length; i++) {
            Integer k = map.get(this.exponents[i]);

            if (k != null) {
                this.coefficients[k] += this.coefficients[i];
            } else {
                map.put(this.exponents[i], i);
            }
        }

        int newExp[] = new int[map.size()];
        double newCoeff[] = new double[map.size()];
        int i = 0;


        for (Integer key : map.keySet()) {
            newExp[i] = key;
            newCoeff[i] = this.coefficients[map.get(key)];
            i++;
        }

        this.exponents = newExp;
        this.coefficients = newCoeff;
    }

    public Polynomial add (Polynomial p) { // Redo with the 
        Polynomial newPoly = new Polynomial();

        newPoly.coefficients = new double[p.exponents.length + this.exponents.length];
        newPoly.exponents = new int[p.exponents.length + this.exponents.length];

        System.arraycopy(p.exponents, 0, newPoly.exponents, 0, p.exponents.length);
        System.arraycopy(this.exponents, 0, newPoly.exponents, p.exponents.length, this.exponents.length);

        System.arraycopy(p.coefficients, 0, newPoly.coefficients, 0, p.exponents.length);
        System.arraycopy(this.coefficients, 0, newPoly.coefficients, p.coefficients.length, this.exponents.length);

        newPoly.collectTerms();

        return newPoly;
    }

    public Polynomial multiply (Polynomial p) {
        Polynomial newPoly = new Polynomial();
        System.out.println(p.exponents.length * this.exponents.length);
        newPoly.coefficients = new double[p.exponents.length * this.exponents.length];
        newPoly.exponents = new int[p.exponents.length * this.exponents.length];

        for (int i = 0; i != this.exponents.length; i ++) {
            for (int j = 0; j != p.exponents.length; j++) {
                int idx = i * p.exponents.length + j;

                newPoly.coefficients[idx] = this.coefficients[i] * p.coefficients[j];
                newPoly.exponents[idx] = this.exponents[i] + p.exponents[j];
            }
        }

        newPoly.collectTerms();

        return newPoly;
    }


    public double evaluate(double x) {
        double sum = 0;

        for (int i = 0; i < this.coefficients.length; i++) {
            sum += (this.coefficients[i]) * Math.pow(x, this.exponents[i]);
        }

        return sum;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0.;
    }

    public String toString (){
        String s = "";

        for (int i = 0; i != coefficients.length; i++) {
            if (this.coefficients[i] >= 0. && i != 0) {
                s += '+';
            }
            s += Double.toString(this.coefficients[i]);
            if (this.exponents[i] >= 1) {
                s+='x';
            }
            if (this.exponents[i] > 1) {
                s+=Integer.toString(this.exponents[i]);
            }
        }

        return s;
    }

    public void saveToFile(String fname) {
        try {
            FileWriter w = new FileWriter(fname);

            w.write(this.toString());

            w.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main (String args[]) {
        /*parsePolynomialString("3+4x4+2x4+0x1+3x-5x2+x2+x-x-2x-2x3");
        parsePolynomialString("x");
        parsePolynomialString("3x");
        parsePolynomialString("+x4");*/
        //parsePolynomialString("x2+4x+4");

        File f = new File("testfile");

        Polynomial p = new Polynomial(f);
        System.out.println(p.toString());

        f = new File("file2");

        Polynomial q = new Polynomial(f);

        System.out.println(q.toString());

        q.collectTerms();

        System.out.println(q.toString());

        Polynomial sum = p.add(q);

        System.out.println(sum.toString());

        Polynomial product = p.multiply(q);

        System.out.println(product.toString());

        product.saveToFile("mysacredpolynomial.txt");

        f = new File("samplefile");

        Polynomial r = new Polynomial(f);

        System.out.println(r.toString());

    }

}

