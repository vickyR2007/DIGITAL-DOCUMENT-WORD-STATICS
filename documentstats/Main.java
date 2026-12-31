package documentstats;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        try
        {
             String text = sc.nextLine();

          while(sc.hasNextLine())
         {
            String line = sc.nextLine();

            if(line.isEmpty())
                 break;

            text = text + "\n" + line;
         }

            if(text.trim().isEmpty())
            {
                throw new InvalidDocumentException(
                    "Document cannot be empty.");
            }

            if(text.length() > 1000)
            {
                throw new IllegalArgumentException(
                    "Document length cannot exceed 1000 characters.");
            }

            DocumentAnalyzer obj = new DocumentAnalyzer(text);

            System.out.println("Words: " + obj.countWords());

            System.out.println("Vowels: " + obj.countVowels());

            System.out.println("Consonants: " + obj.countConsonants());

            System.out.println("Digits: " + obj.countDigits());

            System.out.println("Spaces: " + obj.countSpaces());

            System.out.println("Uppercase: " + obj.toUpperCase());

            System.out.println("Lowercase: " + obj.toLowerCase());
        }
        catch(InvalidDocumentException e)
        {
            System.out.println("InvalidDocumentException: " +
                               e.getMessage());
        }
        catch(IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}