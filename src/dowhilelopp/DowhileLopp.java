/*Contributor 
you are required to create a class that is for your family, what the 
industries needs to add vat, to  the items that she sells. They dont
tell you how many sales they make. you need to write a code that will allow
the program to be iterated (repeated) for an unknown number of times.


Therefore asking the question: " Do we know how many times to iterate the code?"
we gat an anser of NO. Therefore we cannot use a for loop. we therefore have to use
the do while or the while loop. ( the diffrence between the do-while
and while loop is : if the loop must run at least once ,the code must run at least once
then we use a do while loop. if on the otherhand the code does not even have
run at least once then we use a while loop.

SO we ask , in this situaation,must the code run at least once,well yes it must.
science the family will have at least one sale a day.therefore a do while loop.

Template
do
{
all code that must be iterated goes in here
}while(The question to ask that will stop/continue the loop)



 */
package dowhilelopp;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class DowhileLopp {

    /**
     * @param args the command line arguments 
     */
    public static void main(String[] args) {
        
        String priceStr = "";
        double price = 0.0;
        double vat = 0.0;
        double total = 0.0;
        String answer ="";
        int counter =0;
        do
        {
        
        priceStr = JOptionPane.showInputDialog("please enter the price");
        price = Double.parseDouble(priceStr);
        vat = 15 * price / 100;
        total = price + vat;
        JOptionPane.showMessageDialog(null,"the final price is R" + total);
        counter = counter + 1;
        answer = JOptionPane.showInputDialog("Is there another customer (yes/no)?");
        
        
        
        } while(answer.equalsIgnoreCase("yes"));
        JOptionPane.showMessageDialog(null,"You serverd " + counter + " people today.");
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
