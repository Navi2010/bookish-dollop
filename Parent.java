class Parent{
    void naming(String name){
        System.out.println("Name: " + name);
    }
}

class Child extends Parent{
    void ageN(int age){
        System.out.println("Age: " + age);
    }
}
class Main{
    public static void main(String[] args){
        Child s = new Child();
        s.naming("Navya");
        s.ageN(15);
    }
}
