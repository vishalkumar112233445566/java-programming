public class S {
    public static void main (String[]  args) {
        String strObj = new String("hello!");
        String str = "hello!";
        if (strObj.equals(str)) {
            System.out.println("the string are equal");
        }
        if (strObj != str) {
            System.out.println("the strings are not same object");
            
        }
        String internedStr = strObj.intern();
        if (internedStr == str) {
    System.out.println("The interned string and the literal are the same object");
}
    }
}