import java .util.*;
class Circle
{
    public static void main(String args[])
    {
         System.out.println("enter the radius of circle");
         Scanner obj =new Scanner(System.in);
         double radius = obj.nextDouble();
         double area =  3.14* radius*radius;
         System.out.println("area="+area);
        double circumference = 2*radius*3.14;
         System.out.println("circumference="+circumference);
    }
         
}    
