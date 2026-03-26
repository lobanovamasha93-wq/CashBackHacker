package ru.netology;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CashbackHackServiceTest {

    @Test
    public void shouldCalculateRemainIfAmountIsLess1000() {
        CashbackHackService service = new CashbackHackService();
        int amount = 900;
        int actual = service.remain(amount);
        int expected = 100;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldCalculateRemainIfAmountIs1000() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1000;
        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldCalculateRemainIfAmountIsMore1000() {
        CashbackHackService service = new CashbackHackService();
        int amount = 2100;
        int actual = service.remain(amount);
        int expected = 900;

        Assert.assertEquals(actual, expected);
    }
}