package documentstats;

public class DocumentAnalyzer
{
    String text;

    public DocumentAnalyzer(String text)
    {
        this.text = text;
    }

    // Count words
    public int countWords()
    {
        String str = text.trim();

        if(str.isEmpty())
            return 0;

        return str.split("\\s+").length;
    }

    // Count vowels
    public int countVowels()
    {
        int count = 0;

        for(int i = 0; i < text.length(); i++)
        {
            char ch = Character.toLowerCase(text.charAt(i));

            if(ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u')
            {
                count++;
            }
        }

        return count;
    }

    // Count consonants
    public int countConsonants()
    {
        int count = 0;

        for(int i = 0; i < text.length(); i++)
        {
            char ch = Character.toLowerCase(text.charAt(i));

            if(ch >= 'a' && ch <= 'z')
            {
                if(ch != 'a' && ch != 'e' && ch != 'i' &&
                   ch != 'o' && ch != 'u')
                {
                    count++;
                }
            }
        }

        return count;
    }

    // Count digits
    public int countDigits()
    {
        int count = 0;

        for(int i = 0; i < text.length(); i++)
        {
            if(Character.isDigit(text.charAt(i)))
                count++;
        }

        return count;
    }

    // Count spaces
    public int countSpaces()
    {
        int count = 0;

        for(int i = 0; i < text.length(); i++)
        {
            if(text.charAt(i) == ' ')
                count++;
        }

        return count;
    }

   public String toUpperCase()
{
    if(countVowels() + countConsonants() == 0)
        return "No letters to convert.";

    return text.toUpperCase();
}

public String toLowerCase()
{
    if(countVowels() + countConsonants() == 0)
        return "No letters to convert.";

    return text.toLowerCase();
}
}