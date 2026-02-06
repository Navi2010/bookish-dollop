class Mammal {
    void mam(){
        System.out.println("inside mammal class");
    }
}

class Tiger extends Mammal{
    void roar(){
        System.out.println("inside tiger class");
    }
}

class Human extends Mammal{
    void hum(){
        System.out.println("inside human class");
    }
}

class mammalPrint{
    public static void main(String[] args){
        Tiger obj = new Tiger();
        Human obj1 = new Human();
        obj1.hum();
        obj.roar();
        obj.mam();
    }
}
