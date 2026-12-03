
package stringpracticeone;


public class StringPracticeOne {

   
    public static void main(String[] args) {
        
        // String valueOf (int i) method
        
        
        
        // int CompareTo(String s) method
        
        String new1 = "java";
        String new2 = "Java";
        
        String new3 = "python";
        String new4 = new String("python");
        
        
        System.out.println(new3.compareTo(new4));
        
        
        //boolean equalsIgnoreCase( String s) method
        
        String m1 = "ironman";
        String m2 = "IRONMAN";
        
        System.out.println(m1.equalsIgnoreCase(m2));
        
        // boolean equals(Strings ) method
        
        String mark1 = "ironman";
        String mark2 = "java";
        System.out.println(mark1.equals(mark2));
        
        // int lastIndexOf(String s) method
        
        String myName = "hello welcome to java langage";
        
        System.out.println(myName.lastIndexOf("welcome"));
        
        // int indexOf(String s) method
        
        String strA = "java programming";
        int strB = strA.indexOf("ramming");
        System.out.println(strB);
        
        // char charAt(int index) method 
        
        String aWord = "Welcome";
        System.out.println(aWord.charAt(3));
        
        // boolean endsWith(String s) method
        
        String aName = "Mr. Jitendra Gupta";
        System.out.println(aName.endsWith("gupta"));
        
        // boolean stratsWith(String s) method
        
        String  fullName =  "Mr. Jitendra Gupta";
        
        System.out.println(fullName.startsWith("Mr."));
        
        // String replace(char old , char new) method
        
        String rep1 = "coma coma";
        
        String rep2 = rep1.replace('c', 'P');
        System.out.println("old String:- "+ rep1 + " new String:- "+ rep2);
        
        // String substring(int start , int and) method
        
        String sub3 = "welcome";
        
        String sub4 = sub3.substring(3, 6);
        System.out.println(sub4);
        
        // String substring(int start) method
        
        String sub1 = new String("welcome");
        
        String sub2 = sub1.substring(3);
        System.out.println(sub2);
        
        // String trim Method
        
        String tr1 = "     Jitendra Gupta     ";
        
        String tr2 = tr1.trim();
        System.out.println("no trim : "+ tr1);
        System.out.println("with trim : " + tr2);
        
        //  String toUpperCase Method
        //  String toLowerCase Method
        
        
        String str1 = "programming";
        
        String str3 = str1.toUpperCase();
        
        System.out.println("toUpperCase: "+str3);
        
        String str4 = "DOOMSDAY";
        
        String str5 = str4.toLowerCase();
        System.out.println("toLowerCase: "+ str5);
        
        // int length Method
        
        String str = "welcome";
        
        int len = str.length();
        System.out.println(len);
    }
    
}
