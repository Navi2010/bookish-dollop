class Animal{
    void eat(){
        System.out.println("eating...animal class...eat method");
    }
}

class Lion extends Animal{
    void roar(){
        System.out.println("roar...lion class...roar method");
    }
}

class Cub extends Lion{
    void weep(){
        System.out.println("weeping...cub class...weep method");
    }
}

class Print{
    public static void main(String[] args) {
        Cub obj = new Cub();
        obj.weep();
        obj.roar();
        obj.eat();
    }
}