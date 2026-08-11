
public abstract Shape {
    
      public abstract area();
      public void display(){
        system.out.println("This is a shape.")
      }
    }

    
}
/**
 * Shape
 */
public class circle extends Shape {
    int radius;
}
public class Rectangle extends Shape {
    double length;
    double breadth;
}
public static void main(String)args{
circle c =new circle();
Rectangle r =new Rectangle();
c.area();
c.display();
r.area();
r.display();
}