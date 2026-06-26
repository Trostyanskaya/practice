package carPark;

import java.util.Calendar;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.random.RandomGenerator;

public class CarPark {
    private int[] years;

    public CarPark() {
        years = new int[50];
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < 50; i++) {
            years[i] = random.nextInt(2000,2026);
        }
    }

    public int[] getYears() {
        return years;
    }

    public void printCarAfter2015(){
        for (int year: years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }
    }
    public double averageAge() {
        int thisYear = Calendar.getInstance().get(Calendar.YEAR);
        int sumAge = 0;
        for (int year: years) {
            sumAge += thisYear - year;
        }
        return (double) sumAge / years.length;
    }
}
