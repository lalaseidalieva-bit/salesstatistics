package ru.netology.stats;

public class StatsService {

    public long sumSales(long[] sales) {
        long sum = 0;
        for (long sale : sales) {
            sum = sum + sale;
        }
        return sum;


    }

    public long averageSales(long[] sales) {
        long sum = sumSales(sales);
        long avrg = sum / sales.length;
        return avrg;

    }

    public int maxMonthSales(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i <= sales.length - 1; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }

        }
        return maxMonth + 1;
    }

    public int minMonthSales(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i <= sales.length - 1; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    public int belowAverageMonthSales(long[] sales) {
        int count = 0;
        long average = averageSales(sales);

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < average) {
                count++;
            }
        }
        return count;
    }

    public int aboveAverageMonthSales(long[] sales) {
        int count = 0;
        long average = averageSales(sales);
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > average) {
                count++;
            }
        }
        return count;
    }

}