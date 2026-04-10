import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {

    int boardWidth = 360;
    int boardHeight = 600;

    Color customLightGray = new Color(212,212,210);
    Color customDarkGray = new Color(80,80,80);
    Color customBlack = new Color(28,28,28);
    Color customOrange = new Color(255,149,0);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "=",
        "About"
    };

    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String A = "0";
    String operator = null;
    String B = null;

    Calculator(){

        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 70));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel,BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(6, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for(String buttonValue : buttonValues){

            JButton button = new JButton(buttonValue);
            button.setFont(new Font("Arial", Font.PLAIN, 25));
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if(Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if(Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else if(buttonValue.equals("About")){
                button.setBackground(Color.BLUE);
                button.setForeground(Color.WHITE);
            }
            else{
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }

            buttonsPanel.add(button);

            button.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){

                    String value = button.getText();

                    if(value.equals("About")){
                        displayLabel.setFont(new Font("Arial", Font.PLAIN, 35));
                        displayLabel.setText("<html><center>This Project is Developed  by Sanzidul Islam Reshad<br>"
                            + "ID: 20242149010<br>"
                            + "Under CSE-2200</center></html>");
                        A = displayLabel.getText();
                        operator = null;
                        B = null;
                        return;
                    }

                    if(Arrays.asList(rightSymbols).contains(value)){

                        if(value.equals("=")){
                            if(operator != null){
                                B = displayLabel.getText();

                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);
                                double result = 0;

                                if(operator.equals("+"))
                                    result = numA + numB;
                                else if(operator.equals("-"))
                                    result = numA - numB;
                                else if(operator.equals("×"))
                                    result = numA * numB;
                                else if(operator.equals("÷")){
                                    if(numB == 0){
                                        displayLabel.setText("Error");
                                        return;
                                    }
                                    result = numA / numB;
                                }

                                displayLabel.setFont(new Font("Arial", Font.PLAIN, 70));
                                displayLabel.setText(removeZeroDecimal(result));
                                A = displayLabel.getText();
                                operator = null;
                            }
                        }
                        else{
                            A = displayLabel.getText();
                            operator = value;
                            displayLabel.setText("0");
                        }
                    }

                    else if(Arrays.asList(topSymbols).contains(value)){

                        if(value.equals("AC")){
                            clearAll();
                            displayLabel.setFont(new Font("Arial", Font.PLAIN, 70));
                            displayLabel.setText("0");
                        }
                        else if(value.equals("+/-")){
                            double val = Double.parseDouble(displayLabel.getText());
                            val *= -1;
                            displayLabel.setText(removeZeroDecimal(val));
                        }
                        else if(value.equals("%")){
                            double val = Double.parseDouble(displayLabel.getText());
                            val /= 100;
                            displayLabel.setText(removeZeroDecimal(val));
                        }
                    }

                    else{

                        if(displayLabel.getText().equals("Error") || displayLabel.getText().contains("This Project")){
                            displayLabel.setFont(new Font("Arial", Font.PLAIN, 70));
                            displayLabel.setText("0");
                        }

                        if(value.equals("√")){
                            double val = Double.parseDouble(displayLabel.getText());

                            if(val < 0){
                                displayLabel.setText("Error");
                            }
                            else{
                                double result = Math.sqrt(val);
                                displayLabel.setText(removeZeroDecimal(result));
                                A = displayLabel.getText();
                            }
                        }

                        else if(value.equals(".")){
                            if(!displayLabel.getText().contains(".")){
                                displayLabel.setText(displayLabel.getText()+".");
                            }
                        }

                        else{
                            if(displayLabel.getText().equals("0"))
                                displayLabel.setText(value);
                            else
                                displayLabel.setText(displayLabel.getText()+value);
                        }
                    }
                }
            });
        }

        frame.setVisible(true);
    }

    void clearAll(){
        A="0";
        operator=null;
        B=null;
    }

    String removeZeroDecimal(double num){
        if(num % 1 == 0)
            return Integer.toString((int)num);
        return  Double.toString(num);
    }

    public static void main(String[] args){
        new Calculator();
    }
}