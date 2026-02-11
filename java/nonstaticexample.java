public class nonstaticexample {
    public void demo()
    {
        System.out.println("this is nonstatic");
      }
      public static void main(String[] args) {
        nonstaticexample a1 = new nonstaticexample();
        a1.demo();
      }
    
}
