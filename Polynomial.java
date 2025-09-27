import java.io.*;
import java.util.Scanner;

public class Polynomial {
    public double[] coefficients;
    public int[] degree;

    public Polynomial(){
        this.coefficients = new double[1];
        this.coefficients[0] = 0;
        this.degree = new int[1];
        this.degree[0] = 0;
    }

    public Polynomial(double[] coefficients, int[] degree){
        this.coefficients = new double[coefficients.length];
        this.degree = new int[degree.length];
        for (int i = 0; i < coefficients.length; i++){
            this.coefficients[i] = coefficients[i];
            this.degree[i] = degree[i];
        }
    }

    public Polynomial(File file) throws IOException{
        Scanner sc = new Scanner(file);
        String line = sc.nextLine();
        for (int i = 1; i < line.length(); i++){ //we start at 1 incase there is a negative number I guess
            if (line.charAt(i) == '+' || line.charAt(i) == '-'){
                line = line.substring(0,i) + " " + line.substring(i);
                i++;
            }
        }
        String[] splitedstring = line.split("\s");
        this.coefficients = new double[splitedstring.length];
        this.degree = new int[splitedstring.length];
        for (int i = 0; i < splitedstring.length; i++){
            if (splitedstring[i].indexOf('x') == -1){
                this.degree[i] = 0;
                this.coefficients[i] = Double.parseDouble(splitedstring[i]);
            }
            else{
                if (splitedstring[i].indexOf('x') == 1 && splitedstring[i].indexOf('-') == 0)
                    this.coefficients[i] = -1;
                else if ((splitedstring[i].indexOf('x') == 1 && splitedstring[i].indexOf('+') == 0) || splitedstring[i].indexOf('x') == 0)
                    this.coefficients[i] = 1;
                else
                    this.coefficients[i] = Double.parseDouble(splitedstring[i].substring(0,splitedstring[i].indexOf('x')));
                
                if (splitedstring[i].indexOf('x') == splitedstring[i].length()-1)
                    this.degree[i] = 1;
                else
                    this.degree[i] = Integer.parseInt(splitedstring[i].substring(splitedstring[i].indexOf('x')+1));
            }
        }
        sc.close();
    }

    public Polynomial add(Polynomial other){
        double[] allcoeffs = new double[this.degree.length+other.degree.length];
        int[] alldegree = new int[this.degree.length+other.degree.length];
        for (int i = 0; i < this.degree.length; i++){
            allcoeffs[i] = this.coefficients[i];
            alldegree[i] = this.degree[i];
        }
        for (int i = 0; i < other.degree.length; i++){
            allcoeffs[i+this.degree.length] = other.coefficients[i];
            alldegree[i+this.degree.length] = other.degree[i];
        }

        return removeRedund(new Polynomial(allcoeffs,alldegree));
    }

    public Polynomial multiply(Polynomial other){
        double[] allcoeffs = new double[this.degree.length * other.degree.length];
        int[] alldegree = new int[allcoeffs.length];
        int indexcounter = 0;
        for (int i = 0; i < this.degree.length; i++){
            for (int j = 0; j < other.degree.length; j++){
                allcoeffs[indexcounter] = this.coefficients[i] * other.coefficients[j];
                alldegree[indexcounter] = this.degree[i] + other.degree[j];
                indexcounter++;
            }
        }
        return removeRedund(new Polynomial(allcoeffs,alldegree));
    }

    // this helper just returns the polynomial type with all the redundant degrees' coefficients added up.
    public Polynomial removeRedund(Polynomial bad){
        for (int i = 0; i < bad.degree.length; i++){
            for (int j = i+1; j < bad.degree.length; j++){
                if (bad.degree[j] != -1 && bad.degree[j] == bad.degree[i]){
                    bad.coefficients[i] += bad.coefficients[j];
                    bad.degree[j] = -1;
                }
                if (bad.coefficients[i] == 0)
                    bad.degree[i] = -1;
            }
        }
        int count = 0;
        for (int i = 0; i < bad.degree.length; i++){
            if (bad.degree[i] != -1){
                count++;
            }
        }
        double[] temp = new double[count];
        int[] temp2 = new int[count];
        if (count == 0){
            temp = new double[1];
            temp2 = new int[1];
        }
        count = 0;
        for (int i = 0; i < bad.degree.length; i++){
            if (bad.degree[i] != -1){
                temp[count] = bad.coefficients[i];
                temp2[count] = bad.degree[i];
                count++;
            }
        }
        return new Polynomial(temp,temp2);
    }



    public double evaluate(double value){
        double result = 0.0;
        for (int i = 0; i < this.coefficients.length; i++){
            result += this.coefficients[i] * Math.pow(value,this.degree[i]);
        }
        return result;
    }

    public boolean hasRoot(double root){
        return evaluate(root) == 0;
    }

    public void saveToFile(String filename) throws IOException{
        FileWriter output = new FileWriter(filename);
        String writethis = "";
        for (int i = 0; i < this.degree.length; i++){
            if (this.coefficients[i] > 0)
                writethis += "+";

            if (this.coefficients[i] == -1 && this.degree[i] != 0)
                writethis += "-";
            
            if (!(Math.abs(this.coefficients[i]) == 1 && this.degree[i] != 0))
                writethis += this.coefficients[i];

            if (this.degree[i] == 1)
                writethis += "x";
            else if (this.degree[i] != 0)
                writethis += "x" + this.degree[i];
        }
        if (coefficients[0] > 0){
            writethis = writethis.substring(1);
        }
        output.write(writethis);
        output.close();
    }
    
    //Debug
    public void display(){
        String writethis = "";
        for (int i = 0; i < this.degree.length; i++){
            if (this.coefficients[i] > 0)
                writethis += "+";

            if (this.coefficients[i] == -1 && this.degree[i] != 0)
                writethis += "-";
            
            if (!(Math.abs(this.coefficients[i]) == 1 && this.degree[i] != 0))
                writethis += this.coefficients[i];

            if (this.degree[i] == 1)
                writethis += "x";
            else if (this.degree[i] != 0)
                writethis += "x" + this.degree[i];
        }
        if (coefficients[0] > 0){
            writethis = writethis.substring(1);
        }
        System.out.println(writethis);
    }
}
