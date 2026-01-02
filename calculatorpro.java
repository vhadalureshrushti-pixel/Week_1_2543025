import java.awt.*;
import java.awt.event.*;
public class Calculator extends Frame implements ActionListener 
{
    TextField display;
    double num1 = 0, num2 = 0, currentNumber = 0;
    String operator = "";
    public Calculator()
     {
        setTitle("AWT Calculator");
        setSize(300, 400);
        setLayout(new GridLayout(5, 4));
        display = new TextField();
        display.setEditable(false);
        add(display);
        String[] buttons = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", "C", "=", "+"};
        for (String text : buttons) {
            Button button = new Button(text);
            button.addActionListener(this);
            add(button);
        }
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
     {
        String cmd = ae.getActionCommand();
        if (cmd.matches("[0-9]"))
         {
            currentNumber = currentNumber * 10 + (cmd.charAt(0) - '0');
            display.setText(display.getText() + cmd);
        }
         else if (cmd.equals("C")) 
        {
            display.setText("");
            num1 = 0;
            num2 = 0;
            currentNumber = 0;
            operator = "";
        } 
        else if (cmd.matches("[+\\-*/]"))
         {
            if (!display.getText().isEmpty()) 
            {
                num1 = currentNumber;
                operator = cmd;
                display.setText("");
                currentNumber = 0;
            }
        } 
        else if (cmd.equals("=")) 
        {
            if (!operator.isEmpty() && !display.getText().isEmpty()) 
            {
                num2 = currentNumber;
                try 
                {
                    double result = 0;
                    switch (operator)
                     {
                        case "+": result = num1 + num2; break;
                        case "-": result = num1 - num2; break;
                        case "*": result = num1 * num2; break;
                        case "/":
                            if (num2 == 0) throw new ArithmeticException("Division by zero");
                            result = num1 / num2; break;
                    }
                    display.setText(String.valueOf(result));
                    currentNumber = result;
                } catch (ArithmeticException e)
                 {
                    display.setText("Error: " + e.getMessage());
                    currentNumber = 0;
                }
                operator = "";
            }
        }
    }
    public static void main(String[] args) 
    {
        new Calculator();
    }
}