package you.methods;

public class practice {

    public static void main(String[] args) {
        String personalized = myGreet("Aditya");

        System.out.println(personalized);
    }

    static String myGreet(String name) {
        String message = "hello " + name;
        return message;
    }
}
//    static String message(){
//            String mess = "Hello Aditya";
//            return mess;

