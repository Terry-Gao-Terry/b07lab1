public class Polynomial {
    public double[] coefficients;
    public Polynomial(){
        this.coefficients = new double[1];
        this.coefficients[0] = 0;
    }
    public Polynomial(double[] coefficients){
        this.coefficients = new double[coefficients.length];
        for (int i = 0; i < coefficients.length; i++){
            this.coefficients[i] = coefficients[i];
        }
    }

    public Polynomial add(Polynomial addCoefficients){
        double[] temp = new double[this.coefficients.length];
        for (int i = 0; i < this.coefficients.length; i++){
            temp[i] = this.coefficients[i] + addCoefficients.coefficients[i];
        }
        return new Polynomial(temp);
    }

    public double evaluate(double value){
        double result = 0.0;
        for (int i = 0; i < this.coefficients.length; i++){
            result += this.coefficients[i] * Math.pow(value,i);
        }
        return result;
    }

    public boolean hasRoot(double root){
        return evaluate(root) == 0;
    }

}
