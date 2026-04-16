class A{
    int a; String name;
    A(){
        a=0; name= null;
    }
    void show(){
        System.out.println("a: " + a);
        System.out.println("name: " + name);
     }
     public static void main(String[] args) {
        A obj = new A();
        obj.show();
     }
    }