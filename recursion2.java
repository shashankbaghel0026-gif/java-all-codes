public class recursion2{
    String name;
    int age;
    String college;

     recursion2(String n, int a, String c){
        name = n;
        age = a;
        college = c;
    }
    void display(){
        System.out.println("Name = " + name + "Age = " + age + "College = " + college);
    }
    public static void main(String[] args) {
        recursion2 s1 = new  recursion2("ashuu ", 20 , "lpu");
        recursion2 s2 = new  recursion2("prakhar ",19 , "lpu");
         s1.display();
         s2.display();
    }
}