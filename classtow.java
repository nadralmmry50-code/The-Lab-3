package lab3 ;

import java.util.Scanner;

public class classtow {


		    public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);

		        // Read text from user
		        System.out.print("Enter some text: ");
		        String input = scanner.nextLine();

		        // Count characters and words
		        int charCount = input.length();
		        String[] words = input.trim().split("\\s+");
		        int wordCount = words.length;

		        // Capitalize last character of each word
		        StringBuilder capitalizedText = new StringBuilder();
		        for (String word : words) {
		            if (word.length() == 1) {
		                capitalizedText.append(Character.toUpperCase(word.charAt(0))).append(" ");
		            } else {
		                int lastIndex = word.length() - 1;
		                String modifiedWord = word.substring(0, lastIndex) + Character.toUpperCase(word.charAt(lastIndex));
		                capitalizedText.append(modifiedWord).append(" ");
		            }
		        }

		        // Replace every 'i' with 'y'
		        String replacedText = input.replace('i', 'y').replace('I', 'Y');

		        // Print results
		        System.out.println("\nCharacter count: " + charCount);
		        System.out.println("Word count: " + wordCount);
		        System.out.println("Text with last character capitalized: " + capitalizedText.toString().trim());
		        System.out.println("Text with 'i' replaced by 'y': " + replacedText);
		    }
	}


		

		
		    
