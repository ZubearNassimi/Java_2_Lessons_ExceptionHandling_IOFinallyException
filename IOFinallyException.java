/**
 * @author Zubear Nassimi
 */
package ExceptionHandling;

import java.util.Scanner;

public class IOFinallyException 
{
    public static void main(String[] args) 
    {
        try
        {
            Scanner input = new Scanner(System.in);
            int[]   array = new int[10];
            
            System.out.println(array[16]);
            System.out.println(array[6] / 0);
        }/*
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e.toString());
            System.out.println("An exception was thrown");
        }*/
        catch (ArithmeticException e)
        {
            System.out.println(e.toString());
            System.out.println("An exception was thrown");
        }
        finally
        {
            System.out.println("This is the finally block");
        }
        System.out.println("Last line");
    }
}

/*
If an exception is not catched. the finally block still executes

ArithmeticException             a / 0
InputMismatchException          input.nextInt()
NumberFormatException           integer.valueOf()
IllegalArgumentException        integer.valueOF()
NullPointerException            null.toString()
ArrayIndexOutOfBoundsException  array[20]
FileNotFoundException           FileInputStream

*/
