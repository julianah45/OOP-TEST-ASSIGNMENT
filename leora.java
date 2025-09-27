abstract class teacher{
    String name;
    String course;
// COonstructor
teacher(String name, String course){
    this .name=name;
    this.course=course;

}
void display(){
           System.out.println("Hello, my name is " + name + " and I teach " + course + " unit.");
}
}
class lecturer extends teacher{
    lecturer(String name,String course){
        super(name, course);
        }
        @Override
        void display(){
       System.out.println("Hello, my name is " + name + " and I teach " + course + " unit.");

 
        }
}
public class leora{
    public static void main(String[]args){
        teacher  m= new lecturer("Catherine","OOP");
        m.display();
    }
}