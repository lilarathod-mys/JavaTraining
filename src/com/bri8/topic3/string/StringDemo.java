package com.bri8.topic3.string;

public class StringDemo {
    public static void main(String[] args) {
        // String Literals (stored in String Constant Pool)
        String s1 = "Java";
        String s2 = "Java";

        // String Objects (stored in regular Heap)
        String s3 = new String("Java");
        String s4 = new String("Java");

        // Reference comparison (==)
        System.out.println(s1 == s2); // true (both point to the same pool reference)
        System.out.println(s1 == s3); // false (pool reference vs. heap reference)
        System.out.println(s3 == s4); // false (two separate heap objects)

        // Content comparison (.equals)
        System.out.println(s1.equals(s3)); // true (exact same text value)
   
        System.out.println("------Contains-------------");
        String str1 = "Java String contains()";
        boolean result = str1.contains("Java");
        System.out.println(result);
        
        System.out.println("---------charAt----------");
        System.out.println(str1.charAt(2));
               
        
        System.out.println("--------indexOf-----------"); 
        String str11 = "Learn Java programming";
        System.out.println(str11.indexOf('a', 4));
   
   System.out.println("---------Trim----------");
   String strTrim = "   Learn Java Programming      ";
   System.out.println("String trim:"+strTrim.trim());
   
   System.out.println("--------replaceAll-----------");
   String strReplace = "Learn\nJava \n\n   ";
System.out.println("String replace:  "+strReplace.replaceAll("\\s", ""));


System.out.println("--------toLowerCase-----------");
String strLow = "JAVA PROGRAMMING";
System.out.println(strLow.toLowerCase());
System.out.println(strLow.startsWith("GR", 8)); 


System.out.println("--------concat: Learn and Java-----------");
String word1 = "Learn ";
String word2 = "Java";
System.out.println(word1.concat(word2)); 
System.out.println(word2.concat(word1)); 

System.out.println("--------concat using + -----------");
System.out.println(word1 + word2); 


System.out.println("--------matches regex  -----------");
String regex = "^J..a$";
System.out.println("Java".matches(regex));


    }
}
