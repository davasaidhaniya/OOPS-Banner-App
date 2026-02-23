public class UC4
{
    public static void main(String args[])
    {
        String oops[]=new String[9];
       oops[0]=(String.join(" ","   ***   ","   ***   ","  ******  ","    ***** "));
       oops[1]=(String.join(" "," **   ** "," **   ** "," **    ** ","  **      "));
       oops[2]=(String.join(" ","**     **","**     **"," **     **"," **       "));
       oops[3]=(String.join(" ","**     **","**     **"," **    ** ","  **      "));
       oops[4]=(String.join(" ","**     **","**     **"," ******   ","    ***   "));
       oops[5]=(String.join(" ","**     **","**     **"," **       ","       ** "));
       oops[6]=(String.join(" ","**     **","**     **"," **       ","        **"));
       oops[7]=(String.join(" "," **   ** "," **   ** "," **       ","       ** "));
       oops[8]=(String.join(" ","   ***   ","   ***   "," **       ","  *****   "));
       for(int i=0;i<9;i++)
       {
           System.out.println(oops[i]);
       }
    }
}