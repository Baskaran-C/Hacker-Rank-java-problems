import java.io.*;
import java.util.*;
import java.util.regex.*;

class TagContentExtractor
{
    public static void main(String[] args) {
       
      Scanner scan=new Scanner(System.in);
      System.out.println("Enter no of tag you create:");
      int n=Integer.parseInt(scan.nextLine());
      
      while(n>0)
      {
        String Elements=scan.nextLine();
        Pattern pattern = Pattern.compile("<([^<>]+)>([^<>]+)</\\1>");
        Matcher matcher=pattern.matcher(Elements);
        Boolean found=false;
        while(matcher.find())
        {
            System.out.println("The Valid Tag Content is: "+matcher.group(2));
            found=true;
        }
        if(!found)
        {
            System.out.println("Invalid Tag");
        }
        
        n--;

      }
      

      scan.close();
    }
}