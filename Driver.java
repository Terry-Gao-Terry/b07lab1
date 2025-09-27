import java.io.*;

public class Driver{
public static void main(String [] args) throws IOException{
Polynomial p = new Polynomial();
System.out.println(p.evaluate(3));
double [] c1 = {6,2,1,5};
int[] d1 = {0, 1, 2, 3};
Polynomial p1 = new Polynomial(c1,d1);
double [] c2 = {1,-2,5,6,-9};
int[] d2 = {0, 1, 4, 6, 9};
Polynomial p2 = new Polynomial(c2,d2);
System.out.println(p1.degree.length);
p1.display();
p2.display();
Polynomial p3 = new Polynomial(new double[]{2,3},new int[]{0,1});
Polynomial p4 = new Polynomial(new double[]{1,-2},new int[]{0,1});
Polynomial p5 = new Polynomial(new double[]{1,3},new int[]{1,0});
Polynomial s = p1.add(p2);
Polynomial r = p3.multiply(p4);
Polynomial c = p5.multiply(p5.multiply(p5));
s.display();
r.display();
c.display();
System.out.println(c.coefficients[0]);
s.saveToFile("pleasework.txt");
Polynomial s1 = new Polynomial(new File("pleasework.txt"));
s1.display();
    }
}