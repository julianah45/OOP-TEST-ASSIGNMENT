abstract class test {
    String structured;
    String objectives;
    test(String structured, String objectives){
        this.structured = structured;
        this.objectives = objectives;
    }
    void display(){
        System.out.println("the test is" + structured+ " and also has "+ objectives);
    }
}
    class pratical extends test{
        pratical( String structured, String objectives){
    super(structured,objectives); } 
  @Override
      void display(){
        System.out.println("the  pratical test is"  + structured+ " and also has "+ objectives);

}
    }
public class praticise{
    public static void main(String[] args) {
        test x = new pratical("chemistry structure","chemistry objective");
       x.display();
    }
}