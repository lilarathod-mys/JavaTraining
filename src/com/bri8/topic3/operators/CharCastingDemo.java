  package com.bri8.topic3.operators;
  
  // Session 3, Slide 15: Casting between char and numeric types 
  public class CharCastingDemo {
  
  public static void main(String[] args) { // double -> char: the double is  first narrowed to int, then to char. 
	  
  char ch = (char) 65.25; int c=ch;
  System.out.println("(char) 65.25 = " + ch+"  int c :"+c); // A
  
  // char -> int: the character's Unicode value is used. 
  int i = (int) 'A';
  
  System.out.println("(int) 'A'   = " + i); // 65
  
  // int -> char 
  char  fromInt = (char) 66; 
  System.out.println("(char) 66   = " + fromInt); // B
  
  // Only the lower 16 bits are used when an int is cast to char.
	/*
	 * • Binary Truncation: In 32-bit binary, 65601 is 00000000 00000001 00000000 01000001.
	 *  Casting to char discards the upper 16 bits, leaving 00000000 01000001.
	 * • Modulo Arithmetic: Keeping the lower 16 bits is mathematically
	 * equivalent to 65601 % 65536, which equals 65 (or in hex: 0x10041 & 0xFFFF =	 * 0x0041).
	 * • Character Mapping: In Unicode and ASCII, the numeric code 65 maps directly to the uppercase letter 'A'.
	 */
  char  lowerBits = (char) 65601; // 65601 % 65536 = 65
  System.out.println("(char) 65601 = " + lowerBits); // A 
     }
  }
 