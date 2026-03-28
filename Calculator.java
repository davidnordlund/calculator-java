package Calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;


public class Calculator {
    JLabel displayLabel = new JLabel(); // Instansvariabel
    String num1 = "0";
    String num2 = null; // Får inte vara noll som startvärde
    String operator = null;

    public static String removeZeroDecimal(double value) {
        // Kollar om det finns decimaler
        if (value % 1 == 0) {
            // Inget decimaltal, 7.0 visas som 7
            return Integer.toString((int) value);
        }
        // Om decimaler finns, returnera 7.5 som 7.5
        return Double.toString(value);
    }

    public static boolean hasOperator(String expression) {
        for (int i = 1; i < expression.length(); i++) {
            char c =  expression.charAt(i);
            if (c == '+' || c == '-' || c == '×' || c == '÷') {
                return true;
            }
        }
        return false;
    }

    public static String calculate(String expression) {
        // Vi vill kolla så att expression inte slutar med operator innan vi klickar "="
        char lastChar = expression.charAt(expression.length() - 1);
        if ("+-×÷".contains(String.valueOf(lastChar))) {
            return expression;
        }

        // Hitta operatorns position (börja leta från index 1)
        // Annars kan vi råka anta att -5 + 3, där '-' skulle isåfall bli operatorn
        int operatorIndex = -1;
        char operator = ' ';

        for (int i = 1; i < expression.length(); i++) {
            char c =  expression.charAt(i);
            if (c == '+' || c == '-' || c == '×' || c == '÷') {
                operatorIndex = i;
                operator = c;
                break;
            }
        }

        // Ingen operator hittad, returnera som det är
        if (operatorIndex == -1) {
            return expression;
        }

        // Dela up strängen
        double num1 = Double.parseDouble(expression.substring(0, operatorIndex));
        double num2 = Double.parseDouble(expression.substring(operatorIndex + 1)); // Från operator index och frammåt

        double result = 0;
        if (operator == '+') {
            result = num1 + num2;
        }
        else if (operator == '-') {
            result = num1 - num2;
        } else if (operator =='÷') {
            result = num1 / num2;
        }
        else if (operator == '×') {
            result = num2 * num1;
        }
            return removeZeroDecimal(result);

    }

    // Constructor, körs då nytt objekt skapat
    Calculator() {
        JFrame frame = new JFrame("Calculator");
        frame.setSize(360, 540); // Fönsterstorlek
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display-label (Texten som visar siffror)
        displayLabel.setBackground(new Color(28, 28, 28)); // Nästan svart
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Monospaced", Font.BOLD, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT); // Var siffran i kalkylaktionen kommer ut
        displayLabel.setText("0"); // Standardvärde
        displayLabel.setOpaque(true); // annars syns inte färgen

        // Panelen som håller display
        JPanel displayPanel = new JPanel(); // En behållare som vi placerar displayLabel i
        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);

        // Lägg till displayen längst upp i fönstret
        frame.add(displayPanel, BorderLayout.NORTH);

        // Knapp-panelen med 5 rader, 4 kolumner
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4));
        buttonPanel.setBackground(new Color(28, 28, 28)); // Samma som displayLabel
        frame.add(buttonPanel);

        // Färger
        Color customLightGray = new Color(212, 212, 210);
        Color customDarkGray = new Color(80, 80, 80);
        Color customBlack = new Color(28, 28, 28);
        Color customOrange = new Color(255, 149, 0);

        // Knappgrupper
        String[] topSymbols = {"←", "%"};
        String[] rightSymbols = {"÷", "×", "-", "+", "="};
        String[] specialSymbols = {"C"};

        // Alla knapparnas string-värde, rad för rad
        String[] buttonsValues = {
                "←", "%", "C", "÷",
                "7", "8", "9", "×",
                "6", "5", "4", "-",
                "3", "2", "1", "+",
                "0", ".", "√", "="
        };

        // Skapa varje kanpp med en loop
        // Dvs fyller i Button med button values
        for (int i = 0; i < buttonsValues.length; i++) {
            JButton button = new JButton(buttonsValues[i]);
            button.setFont(new Font("Arial", Font.BOLD, 30));
            button.setFocusable(false); // false = removes focused lines

            // Färglägg baserat på grupp
            // Gör om arrayen till en lista, eftersom .contains() fungerar inte på vanlig array
            // topSymbols = {"AC", "+/-", "%"}
            // blir → [AC, +/-, %]

            // Om i = 0 -> buttonsValues[0] = "AC"
            // Frågan blir: Finns "AC" i [AC, +/-, %]? -> true!
            if (Arrays.asList(topSymbols).contains(buttonsValues[i])){
                // Topprad: ljusgrå bakgrund, svart text
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonsValues[i])){
                // Högerkolumn: orange bakgrund, vit text
                button.setBackground(customOrange);
                button.setForeground(Color.WHITE);
            }
            else if (Arrays.asList(specialSymbols).contains(buttonsValues[i])){
                button.setBackground(Color.RED);
                button.setForeground(Color.WHITE);
            }
            else
            {
                // Siffror: Mörkgrå bakgrund, vit text
                button.setBackground(customDarkGray);
                button.setForeground(Color.WHITE);
            }

            // Klickhantering
            button.addActionListener(new ActionListener() {

                @Override
                // Klicklyssnare
                public void actionPerformed(ActionEvent e) {
                    // e.getSource() returnerar objektet som klickades
                    // (JButton) är en cast, vi meddelar till java att vi vet att det är en JButton
                    JButton clickedButton = (JButton) e.getSource();
                    String value = clickedButton.getText();

                    // Om det är en siffra inom ramarna
                    if ("0123456789".contains(value)){
                        // Om 0 (startvärde), så ersätt nollan med skiffran vi nyss klickade
                        if (displayLabel.getText().equals("0")) {
                            displayLabel.setText(value); // Sätter nya värdet som vi får från ActionListener
                        }
                        else if (displayLabel.getText().length() < 7)
                        {
                            // 7 + 3 exempelvis
                            displayLabel.setText(displayLabel.getText() + value);
                        }
                    }
                    // Reset
                    else if (value.equals("C")) {
                        displayLabel.setText("0");
                    }
                    else if ("×÷+-".contains(value)) {
                        String current = displayLabel.getText();
                        char lastChar = current.charAt(current.length() - 1);

                        if ("0123456789".contains(String.valueOf(lastChar))){
                            displayLabel.setText(displayLabel.getText() + value);
                        }
                    }
                    else if (value.equals("=")) {
                        String result = calculate(displayLabel.getText());
                        displayLabel.setText(result);
                    }
                    else if (value.equals("√")) {
                        String current = displayLabel.getText();
                        // Kolla så det är ett ensamt tal via hjälpmetod
                        if (!hasOperator(current)) {
                            double num = Double.parseDouble(current);
                            double result = Math.sqrt(num);
                            String formatedResult = String.format("%.2f", result);
                            displayLabel.setText(formatedResult);
                        }
                    }
                    else if (value.equals("←")) {
                        String current = displayLabel.getText();
                        if (current.length() > 1) {
                            // Så länge antalet symboler större än 1
                            // Så sätter vi texten till -1 symboler
                            displayLabel.setText(current.substring(0, current.length() - 1));
                        }
                        else
                        {
                            displayLabel.setText("0");
                        }
                    }
                    else if(value.equals("%")) {
                        String current = displayLabel.getText();

                        if(!hasOperator(current)) {
                            double num = Double.parseDouble(current);
                            double result = num / 100;
                            displayLabel.setText(removeZeroDecimal(result));
                        }
                    }
                    else if (value.equals(".")) {
                        String current = displayLabel.getText();

                        // Hitta sista operatorn, dvs om det var ett tal senaste
                        int lastOp = -1;
                        for (int j = current.length() - 1; j >= 0; j--) {
                            char c =  current.charAt(j);
                            if (c == '+' || c == '-' || c == '×' || c == '÷') {
                                // Vi hittade en operator, därmed går inte att klicka '.'
                                lastOp = j;
                                break;
                            }
                        }

                        // Hämta bara nuvarande talet, efter operatorn, exempelvis "7+2", currentNumber = 2
                        String currentNumber = current.substring(lastOp + 1);

                        // Lägg till punkt bara om talet inte redan har en
                        if (!currentNumber.contains(".")) {
                            displayLabel.setText(current + ".");
                        }
                    }
                }
            });

            buttonPanel.add(button); // Lägger till knapparna i GridLayout(5, 4);
            // Fyller i allt från vänster till höger
        }
        frame.setVisible(true);
    }
}
