import java.util.Scanner;

public class Calculator
{
    public static void main(String[] args) 
    {
        double num1 , num2 , num3 , num4 , result ;
        char Operation  , choice1 , choice ;
        String option , Function;
        
        Scanner input = new Scanner(System.in);

        while (true) 
        {
            System.out.print("Please select your Calculator(Sci/Sim) :- ");
            option = input.nextLine();

            if(option.equalsIgnoreCase("Sim"))
            {
                
                do
                {
                    System.out.print("Enter First Num. :- ");
                    num1 = input.nextDouble();
                    
                    System.out.print("Enter Second Num. :- ");
                    num2 = input.nextDouble();
           
                    System.out.print("Please select the operation from '+' , '-' , '*' , '/' or '%' :- ");
                    Operation = input.next().charAt(0);
        
                    switch(Operation)
                    {
                        case '+':
                        result = num1 + num2;
                        System.out.println(num1 + " + " + num2 + " = " + result);
                        break;
        
                        case '-':
                        result = num1 - num2;
                        System.out.println(num1 + " - " + num2 + " = " + result);
                        break;
        
                        case '*':
                        result = num1 * num2;
                        System.out.println(num1 + " * " + num2 + " = " + result);
                        break;
        
                        case '/': 
                        if (num2 != 0)
                        {
                            result = num1 / num2;
                            System.out.println(num1 + " / " + num2 + " = " + result);
                        }
                        else
                        {
                            System.out.println("Error : Division by zero is not possible.");
                        }
                        break;
        
                        case '%':
                        result = num1 % num2;
                        System.out.println(num1 + " % " + num2 + " = " + result);
                        break;
        
                        default:
                        System.out.println("Invalid Operation for this Calculator.");
                        break;
                    }
                    System.out.print("Do you want to perform with another Operator ?  (y/n) :- ");
                    choice  = input.next().charAt(0);
                }
                while(choice == 'y' || choice  == 'Y');
                break; 
            }
            else if(option.equalsIgnoreCase("Sci"))
            {
                do
                {
                    System.out.println(" 'sin' for Sine.");
                    System.out.println(" 'cos' for Cosine.");
                    System.out.println(" 'tan' for Tangent.");
                    System.out.println(" 'log' for Logarithm.");
                    System.out.println(" 'pwr' for Power.");
                    System.out.println(" 'sqrt' for Square-root.");
                    System.out.print("Please select the Mathematic Function from above : ");
                    Function = input.next();

                    switch (Function) 
                    {
                        case "sin": 
                        System.out.print("Enter Angle in Degree ");
                        num3 = input.nextDouble();
                        result = Math.sin(Math.toRadians(num3));
                        System.out.println("sin("+ num3 + ") = " + result);
                        break;

                        case "cos" : 
                        System.out.print("Enter Angle in Degree :- ");
                        num3 = input.nextDouble();
                        result = Math.cos(Math.toRadians(num3));
                        System.out.println("cos("+ num3 + ") = " + result);
                        break;

                        case "tan" : 
                        System.out.print("Enter Angle in Degree :- ");
                        num3 = input.nextDouble();
                        result = Math.tan(Math.toRadians(num3));
                        System.out.println("tan("+ num3 + ") = " + result);
                        break;

                        case "pwr" : 
                        System.out.print("Enter the Base :- ");
                        num3 = input.nextDouble();
                        System.out.print("Enter the Exponent :- ");
                        num4 = input.nextDouble();
                        result = Math.pow(num3,num4);
                        System.out.println(num3 + "^" + num4 + " = " + result);
                        break;
                        
                        case "log" :
                        System.out.print("Enter the number :- "); 
                        num3 = input.nextDouble();
                        if(num3 > 0)
                        {
                            result = Math.log(num3);
                            System.out.println("log(" + num3 + ") = " + result);
                        }
                        else
                        {
                            System.out.println("Sorry.. , Invalid Number for Logarithm....");
                        }
                        break;

                        case "sqrt" :
                        System.out.print("Enter the number :- "); 
                        num3 = input.nextDouble();
                        if(num3 >= 0)
                        {
                            result = Math.sqrt(num3);
                            System.out.println("Square root of " + num3 + " = " + result);
                        }
                        else
                        {
                            System.out.println("Sorry.. , Invalid Number for Square root....");
                        }
                        break;
                    
                        default:
                        System.out.println(" Mathematical Error......");
                        break;
                    }
                    System.out.print("Do you want to perform with another Function ?  (y/n) :- ");
                    choice1  = input.next().charAt(0);
                }
                while(choice1 == 'y' || choice1 == 'Y');
                break; 
            }
            else
            {               
                System.out.println("Invalid input. Please enter 'Sim' for Simple Calculator or 'Sci' for Scientific Calculator.");
            }
        }

        input.close();
        System.out.println("Thank you for using this Calculator...");
    }
}
