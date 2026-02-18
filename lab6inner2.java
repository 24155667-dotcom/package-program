class Bank {

    double principal = 5000; // non-static

    static class InterestCalculator {

        static void calculateSI(double p, double r, double t) {
            double si = (p * r * t) / 100;
            System.out.println("Simple Interest = " + si);
        }

    }

    public static void main(String[] args) {
        Bank.InterestCalculator.calculateSI(5000, 5, 2);
    }
}
