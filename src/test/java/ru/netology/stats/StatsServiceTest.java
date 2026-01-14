package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    @Test
    public void shouldFindSumOfSales() {
        StatsService statsService = new StatsService();

        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        long expectedSum = 180;
        long actualSum = statsService.sumSales(sales);

        Assertions.assertEquals(expectedSum, actualSum);


    }

    @Test
    public void shouldFindAvgSales() {
        StatsService statsService = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        long expectedAvg = 15;
        long actualAvg = statsService.averageSales(sales);

        Assertions.assertEquals(expectedAvg, actualAvg);
    }

    @Test
    public void shouldFindMaxMonthSales() {
        StatsService statsService = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int expectedMax = 8;
        int actualMax = statsService.maxMonthSales(sales);

        Assertions.assertEquals(expectedMax, actualMax);
    }

    @Test
    public void shouldFindMinMonthSales() {
        StatsService statsService = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int expectedMin = 9;
        int actualMin = statsService.minMonthSales(sales);

        Assertions.assertEquals(expectedMin, actualMin);

    }

    @Test
    public void shouldFindCountMonthAvrgSales() {
        StatsService statsService = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int expectedBelowAvg = 5;
        int actualBelowAvg = statsService.belowAverageMonthSales(sales);

        Assertions.assertEquals(expectedBelowAvg, actualBelowAvg);
    }

    @Test
    public void shouldFindCountMonthSales() {
        StatsService statsService = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        int expectedAboveAvg = 5;
        int actualAboveAvg = statsService.aboveAverageMonthSales(sales);

        Assertions.assertEquals(expectedAboveAvg, actualAboveAvg);
    }
}
