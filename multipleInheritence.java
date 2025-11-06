
interface A{
    default void show(){
        System.out.println("Class A");
    }
}

interface B{
    default void show(){
        System.out.println("Class B");
    }
}

class C implements A, B{

    public void show(){
        A.super.show();
        System.out.println("Hello from class c");
    }
}


class Main {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}