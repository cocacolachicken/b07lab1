class Polynomial {

    static int MAX_DEG = 100;

    public double coefficients[];
    
    public Polynomial () {
        this.coefficients = new double[1];
        this.coefficients[0] = 0.;
    }

    public Polynomial(double[] coeff) {
        this.coefficients = coeff;
    }

    public Polynomial add (Polynomial p) {
        int max_deg = Math.max(this.coefficients.length, p.coefficients.length);
        int min_deg = Math.min(this.coefficients.length, p.coefficients.length);
        Polynomial s = new Polynomial(new double[max_deg]);
        double temp[];

        for (int i = 0; i < min_deg; i++) {
            s.coefficients[i] = p.coefficients[i] + this.coefficients[i];

        }


        if (p.coefficients.length > this.coefficients.length) {
            temp = p.coefficients;
        } else {
            temp = this.coefficients;
        }

        for (int i = min_deg; i < max_deg; i++) {
            s.coefficients[i] = temp[i];
        }
        return s;
    }


    public double evaluate(double x) {
        double sum = 0;

        for (int i = 0; i < this.coefficients.length; i++) {
            sum += (this.coefficients[i]) * Math.pow(x, i);
        }

        return sum;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0.;
    }

}

