public class BMI {

    public String calculateBMI(double weight, double height) {
        if (!Double.isFinite(weight) || weight < 20.0 || weight > 300.0) {
            throw new IllegalArgumentException("Invalid weight");
        }
        if (!Double.isFinite(height) || height < 100.0 || height > 250.0) {
            throw new IllegalArgumentException("Invalid height");
        }

        double heightInMeters = height / 100.0;
        double bmi = weight / (heightInMeters * heightInMeters);

        if (bmi < 18.5) {
            return "underweight";
        }
        if (bmi <= 22.9) {
            return "normal";
        }
        if (bmi < 25.0) {
            return "overweight";
        }
        return "Obese";
    }

    public String calculateBMI(int weight, int height) {
        return calculateBMI((double) weight, (double) height);
    }
}
