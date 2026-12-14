public class BMI {
    public double calculateBmi(double weight, double height) {
        if (weight < 20.0) {
             throw new IllegalArgumentException("weight must be between 20.0 and 300.0");
        }
        if (weight > 300.0) {
             throw new IllegalArgumentException("weight must be between 20.0 and 300.0");
        }
        if (height < 100.0) {
             throw new IllegalArgumentException("height must be between 100.0 and 250.0");
        }
        if (height > 250.0) {
             throw new IllegalArgumentException("height must be between 100.0 and 250.0");
        }
        return weight / (height * height);
    }
    public double classify(double bmi) {
        if (bmi < 18.5) {
            return "UNDERWEIGHT";
        }else if (bmi >= 18.5 && bmi < 22.9) {
            return "NORMAL";
        }else if (bmi >= 23.0 && bmi < 24.9) {
            return "OVERWEIGHT";
        }
        return "OBESE";
    }
}
