package you.methods;

public class overLoading {
    static void main(String[] args) {
        fum("Aditya Sharma");
        fun(24);
    }
    static void fun(int a){
        System.out.print("Birth date: ");
        System.out.print(a);
    }
    static void fum(String name){
        System.out.print("Name: ");
        System.out.print( name );
    }
}
