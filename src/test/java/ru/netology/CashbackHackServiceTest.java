package ru.netology.service;

import org.testng.annotations.Test;
import org.testng.Assert;

public class CashbackHackServiceTestNGTest {

    @Test
    public void shouldReturn100For900() {
        CashbackHackService service = new CashbackHackService();
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для 900 рублей должно вернуть 100");
    }

    @Test
    public void shouldReturn0For1000() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        // ЭТОТ ТЕСТ УПАДЁТ ИЗ-ЗА БАГА!
        Assert.assertEquals(actual, expected, "Для 1000 рублей должно вернуть 0");
    }

    @Test
    public void shouldReturn500For500() {
        CashbackHackService service = new CashbackHackService();
        int amount = 500;
        int expected = 500;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для 500 рублей должно вернуть 500");
    }

    @Test
    public void shouldReturn750For1250() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1250;
        int expected = 750;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для 1250 рублей должно вернуть 750");
    }

    @Test
    public void shouldReturn1For999() {
        CashbackHackService service = new CashbackHackService();
        int amount = 999;
        int expected = 1;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для 999 рублей должно вернуть 1");
    }

    @Test
    public void shouldReturn999For1() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1;
        int expected = 999;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для 1 рубля должно вернуть 999");
    }
}