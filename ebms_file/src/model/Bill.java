class Bill {
    public static double calculate(int units) {
        if (units <= 100)
            return units * 1.5;
        else if (units <= 200)
            return 100 * 1.5 + (units - 100) * 2;
        else
            return 100 * 1.5 + 100 * 2 + (units - 200) * 3;
    }
}