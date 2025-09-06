import javax.swing.JOptionPane;
class Main {
  public static void amongUs() {
    System.out.println("   ________");
    System.out.println("  /___     |__");
    System.out.println(" [____]    |--|");
    System.out.println("  |        |  |");
    System.out.println("  |   __   |__|");
    System.out.println("  |  |  |  |  ");
    System.out.println("  |_/    |_/");
  }
  public static void main(String[] args) {
    Integer[] oneten =  {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    String[] optionsToChoose = { "+add", "-subtract", "*multiply", "/divide", "^exponent", "√sqrt", "c^2 - a^2 = b^2", "a^2 + b^2 = c^2", "#mileconverter" , "?randomguess", "Standard Parabola to Graphing Parabola" }; //This makes the stuff for the dropdown menu
    int calcType = 0; //, "°F to °C", "°C to °F"
    double dos = 0;
    double a = 0, b = 0, c = 0;
    String calcGet = (String) JOptionPane.showInputDialog(
        null,
        "Pick a mathematical element",
        "Calculator",
        JOptionPane.QUESTION_MESSAGE,
        null,
        optionsToChoose, //This creates the dropdown
        optionsToChoose[0]);
    if (calcGet == "+add") {
      calcType = 1; //Setting a seperate variable for which operation done is easier than taking the number and makes it easier to change the ui later
    }
    if (calcGet == "-subtract") {
      calcType = 2;
    }
    if (calcGet == "*multiply") {
      calcType = 3;
    }
    if (calcGet == "/divide") {
      calcType = 4;
    }
    if (calcGet == "^exponent") {
      calcType = 5;
    }
    if (calcGet == "√sqrt") {
      calcType = 6;
    }
    if (calcGet == "a^2 + b^2 = c^2") {
      calcType = 8;
    }
    if (calcGet == "?randomguess") {
      calcType = 7;
    }
    if (calcGet == "#mileconverter") {
      calcType = 9;
    }
    if (calcGet == "c^2 - a^2 = b^2") {
      calcType = 10;
    }
    if (calcGet == "°F to °C") {
      calcType = 11;
    }
    if (calcGet == "°C to °F") {
      calcType = 12;
    }
    if (calcGet == "Standard Parabola to Graphing Parabola") {
      calcType = 13;
    }
    double un = 0, tres = 0;
    if (calcType == 6) { //This if statement checks if you are using a exponent
    un = Double.parseDouble(JOptionPane.showInputDialog(null, "Input the number you want the square root of"));
    }
    else { //else, it checks for if you are using a exponent
      if (calcType == 5) {
      un = Double.parseDouble(JOptionPane.showInputDialog(null, "Input your base number."));
      dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Input the power you want your number raised by.")); 
      }
      else { //else it does everything other than exponent and square roots
        if (calcType == 4) {
          un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input your base number."));
      dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Divided by")); 
      tres= Double.parseDouble(JOptionPane.showInputDialog(null, "Divided by (a second time, input 1 to ignore this)"));
}
      else {
        if (calcType == 2) {
          un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input your base number."));
      dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Reduced by")); 
      tres= Double.parseDouble(JOptionPane.showInputDialog(null, "Reduced by (a second time, input 0 to ignore this)"));
}
        else {
          if (calcType == 1) {
            un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input your base number."));
            dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Combined with")); 
            tres= Double.parseDouble(JOptionPane.showInputDialog(null, "Combined with (a second time, input 0 to ignore this)"));
          }
          else {
            if (calcType == 3) {
              un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input your base number."));
              dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Multiplied by")); 
              tres= Double.parseDouble(JOptionPane.showInputDialog(null, "Multiplied by (a second time, input 1 to ignore this)"));
              
}
            else {
              if (calcType == 8) {
                un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input for a."));
                dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Input for b.")); 
              }
              else {
                if (calcType == 9) {
                  un= Double.parseDouble(JOptionPane.showInputDialog(null, "How many miles do you want converted?"));
                }
                else {
                  if (calcType == 10) {
                    un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input for c."));
                    dos= Double.parseDouble(JOptionPane.showInputDialog(null, "Input for a.(either of the non hypt sides work)"));
                  }
                  else {
                    if (calcType == 11) {
                       un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input the temperature (°F) that you want converted"));
                    }
                    else{
                      if (calcType == 12) {
                         un= Double.parseDouble(JOptionPane.showInputDialog(null, "Input the temperature (°C) that you want converted"));
                      }
                      else {
                        if (calcType == 13) {
                          a= Double.parseDouble(JOptionPane.showInputDialog(null, "ax^2 + bx + c, Input for a"));
                          b= Double.parseDouble(JOptionPane.showInputDialog(null, "ax^2 + bx + c, Input for b"));
                          c= Double.parseDouble(JOptionPane.showInputDialog(null, "ax^2 + bx + c, Input for c"));
                        }
                      }
                    }
                  }
                }
             }
            }
          }
        }
      }
      }
    }
    if (calcType == 1) { //down here is where it detects your choice from earlier and actually does the math
          JOptionPane.showMessageDialog(null, "Your answer is " + (un + dos + tres));
      if (un + dos + tres == 69) {
        JOptionPane.showMessageDialog(null, "Nice, but why?");
        }
      if (un + dos + tres == 420) {
        JOptionPane.showMessageDialog(null, "Nice, but why though?");
        }
    }
    if (calcType == 2) {
      JOptionPane.showMessageDialog(null, "Your answer is " + (un - dos - tres));
      if (un - dos - tres == 69) {
        JOptionPane.showMessageDialog(null, "Nice, but why?");
        }
      if (un - dos - tres == 420) {
        JOptionPane.showMessageDialog(null, "Nice, but why though?");
        }
    }
    if (calcType == 3) {
      JOptionPane.showMessageDialog(null, "Your answer is " + (un * dos * tres));
      if (un * dos * tres == 69) {
        JOptionPane.showMessageDialog(null, "Nice, but why?");
        }
      if (un * dos * tres == 420) {
        JOptionPane.showMessageDialog(null, "Nice, but why though?");
        }
    }
    if (calcType == 4) {
      JOptionPane.showMessageDialog(null, "Your answer is " + (un / dos / tres));
      if (un / dos / tres == 69) {
        JOptionPane.showMessageDialog(null, "Nice, but why?");
        }
      if (un / dos / tres == 420) {
        JOptionPane.showMessageDialog(null, "Nice, but why though?");
        }
    }
    if (calcType == 5) {
      JOptionPane.showMessageDialog(null, "Your answer is " + Math.pow(un, dos));
      if (Math.pow(un, dos) == 69) {
        JOptionPane.showMessageDialog(null, "Nice, but why?");
        }
      if (Math.pow(un, dos) == 420) {
        JOptionPane.showMessageDialog(null, "Nice, but why though?");
        }
    }
    if (calcType == 6) {
      JOptionPane.showMessageDialog(null, "Your answer is " + (java.lang.Math.sqrt(un)));
      if (java.lang.Math.sqrt(un) == 69) {
        JOptionPane.showMessageDialog(null, "Nice, but why?");
        }
      if (java.lang.Math.sqrt(un) == 420) {
        JOptionPane.showMessageDialog(null, "Nice, but why though?");
        }
      
    }
    if (calcType == 7) {
      int guess = 0;
      guess = (Integer) JOptionPane.showInputDialog(
        null,
        "Pick a number",
        "RNG-Guess",
        JOptionPane.QUESTION_MESSAGE,
        null,
        oneten,
        oneten[0]);
      int RNG = (1 + (int)(Math.random() * 10));
      JOptionPane.showMessageDialog(null,"The number is " + RNG);
      int t = RNG - guess;
      if (t == 0){
        JOptionPane.showMessageDialog(null, "You are correct. :)");
      }
      else {
        JOptionPane.showMessageDialog(null, "You are " + (java.lang.Math.sqrt((Math.pow(t, 2)))) + " off.");
      }
    }
    if (calcType == 8) {
      c = ((Math.pow(un, 2)) + (Math.pow(dos, 2)));
      JOptionPane.showMessageDialog(null, "Your answer is the square root of " + ((Math.pow(un, 2)) + (Math.pow(dos, 2))));
        JOptionPane.showMessageDialog(null, "Or, " + (java.lang.Math.sqrt(c)));
    }
    if (calcType == 9) {
      final double INCHES_IN_MILE = 63360;
      final double FEET_IN_MILE = 5280;
      final double YARDS_IN_MILE = 1760;
      JOptionPane.showMessageDialog(null, "There are " + INCHES_IN_MILE * un + " inches in " + un + " miles");
      JOptionPane.showMessageDialog(null, "There are " + FEET_IN_MILE * un + " feet in " + un + " miles");
      JOptionPane.showMessageDialog(null, "There are " + YARDS_IN_MILE * un + " yards in " + un + " miles");
    }
    if (calcType == 10) {
      b = ((Math.pow(un, 2)) - (Math.pow(dos, 2)));
      JOptionPane.showMessageDialog(null, "Your answer is the square root of " + ((Math.pow(un, 2)) - (Math.pow(dos, 2))));
        JOptionPane.showMessageDialog(null, "Or, " + (java.lang.Math.sqrt(b)));
    }
    if (calcType == 11) {
      double Celcius = (un - 32) * (5/9);
      JOptionPane.showMessageDialog(null, "The conversion converts to " + Celcius + "°C");
    }
    if (calcType == 12) {
      double Farenheit = (un * (9/5)) + 32;
      JOptionPane.showMessageDialog(null, "The conversion converts to " + Farenheit + "°F");
    }
    if (calcType == 13) {
      double h = b / 2;
      h = h / a;
      double k = (Math.pow(b, 2) / 4);
      k = k / a;
      k = c - k;
      if (h >= 0) { 
        if (k >= 0) {
      JOptionPane.showMessageDialog(null, "Your answer is " + a +"(x + " + h + ")^2 + " + k);
      }
        else {
          k = Math.abs(h);
          JOptionPane.showMessageDialog(null, "Your answer is " + a +"(x + " + h + ")^2 - " + k);
        }
    }
      if (h < 0) {
        if (k >= 0) {
        h = Math.abs(h); 
      JOptionPane.showMessageDialog(null, "Your answer is " + a +"(x - " + h + ")^2 + " + k);
      }
        else
        {
          k = Math.abs(h);
          JOptionPane.showMessageDialog(null, "Your answer is " + a +"(x - " + h + ")^2 - " + k);
        }
      }
    }
    if (calcType == 14) {
      
    }
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
    amongUs();
  }
}