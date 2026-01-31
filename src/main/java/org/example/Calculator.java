package org.example;

import java.util.function.*;

public class Calculator {
    static Supplier<Calculator> instance = () -> {
        Calculator calculator = new Calculator();
        return calculator;
    };
    /**
     * Сложение двух чисел
     */
    BinaryOperator<Integer> plus = (x, y) -> x + y;
    /**
     * Вычитание одного числа из другого
     */
    BinaryOperator<Integer> minus = (x, y) -> x - y;
    /**
     * Умножение двух чисел
     */
    BinaryOperator<Integer> multiply = (x, y) -> x * y;
    /**
     * Деление двух чисел
     */
    BinaryOperator<Integer> devide = (x, y) -> {
        if (y == 0) {
            throw new RuntimeException("На ноль делить нельзя");
        }
        return x / y;
    };
    /**
     * Возведение числа в квадрат
     */
    UnaryOperator<Integer> pow = x -> x * x;
    /**
     * Берет модуль от числа
     */
    UnaryOperator<Integer> abs = x -> x > 0 ? x : x * -1;
    /**
     * Для определения положительное ли число:
     */
    Predicate<Integer> isPositive = x -> x > 0;
    /**
     * Для вывода числа в консоль:
     */
    Consumer<Integer> println = System.out::println;
}
