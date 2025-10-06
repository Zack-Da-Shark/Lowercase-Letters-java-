import java.util.Scanner;

public class LowercaseLetters
{
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Please input the letters you want, seperated by a comma or space");
        String userLetters = input.nextLine();
        System.out.println("Now input the string you want to find the characters from");
        String sentence = input.nextLine();
        int letters = 0;
        int found = 0;

        //Find how much letters there are first of all
        for( int i = 0; i < userLetters.length(); i++)
            if(userLetters.charAt(i) != ' ' && userLetters.charAt(i) != ',')
                letters++;
        
        //Creating the array
        char[] characters = new char[letters];
        int count = 0;
        for(int i = 0; count < letters; i++ )
            if(userLetters.charAt(i) != ' ' && userLetters.charAt(i) != ',')
                {
                    characters[count] = userLetters.charAt(i);
                    count++;
                }

        //nested loop
        for(int i = 0; i < sentence.length(); i++)
            for(int j = 0; j < characters.length; j++)
                if(sentence.charAt(i) == characters[j])
                    found++;

        System.out.println("Found " + found + " instances of the desired letters");
        input.close();
    }    
}
