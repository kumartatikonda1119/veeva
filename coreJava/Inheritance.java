
 class p {
    p(){
        System.out.println("i am from p");
    }
    
}

 class c extends  p{
    c() {
        System.out.println("i am from c");
    }
    
}
public class Inheritance {
    public static void main(String[] args) {
        c x = new c();
    }
}
