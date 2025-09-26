class HumanBMI {
    private double weight;
    private double height;
    private double bmi;

    public HumanBMI(double weight, double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than zero!");
        }
        this.weight = weight;
        this.height = height;
        recalcBmi();
    }

    private void recalcBmi() {
        bmi = weight / (height * height);
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
        recalcBmi();
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than zero!");
        }
        this.height = height;
        recalcBmi();
    }

    public double getBmi() {
        return bmi;
    }

    public String getResult() {
        if (bmi >= 18.5 && bmi < 25) {
            return "Normal";
        } else if (bmi >= 25 && bmi < 30) {
            return "Overweight (Warning)";
        } else if (bmi >= 30) {
            return "Obesity";
        } else if (bmi > 0 && bmi < 18.5) {
            return "Underweight";
        } else {
            return "Invalid data";
        }
    }
}