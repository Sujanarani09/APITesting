package com.sparta.clf.hamcrest;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;

public class CalculatorTests {

    @Nested
    class calculatorTests {

        @Test
        void given2And6_Add_Returns8Pt0() {
            Calculator calc = new Calculator(6, 2);

            Assertions.assertEquals(8.0, calc.add());
        }

        @Test
        void given6And3_DivisibleBy_ReturnsTrue() {
            Calculator calc = new Calculator(6, 2);

            Assertions.assertTrue(calc.divisibleBy());
        }

        @Test
        void given7And3_DivisibleBy_ReturnsFalse() {
            Calculator calc = new Calculator(7, 3);

            Assertions.assertFalse(calc.divisibleBy());
        }

        @Test
        void given7And3_ToString_OutputContainsCalculator() {
            Calculator calc = new Calculator(7, 3);

            Assertions.assertTrue(calc.toString().contains("Calculator"));
        }

        // Hamcrest tests

        @Test
        void given6And3_DivisibleBy_ReturnsTrue_Hamcrest() {
            Calculator calc = new Calculator(6, 2);
            MatcherAssert.assertThat(calc.divisibleBy(), Matchers.is(true));
        }

        @Test
        void given7And3_DivisibleBy_ReturnsFalse_Hamcrest() {
            Calculator calc = new Calculator(7, 3);
            MatcherAssert.assertThat(calc.divisibleBy(), Matchers.is(false));
        }

        @Test
        void given7And3_ToString_OutputContainsCalculator_Hamcrest() {
            Calculator calc = new Calculator(7, 3);
            MatcherAssert.assertThat(calc.toString(), Matchers.containsString("Calculator"));
        }

        @Test
        @DisplayName("More String matchers")
        public void moreStringMatchers(){
            var testString = "The quick brown fox jumps over the lazy dog.";

            MatcherAssert.assertThat(testString, Matchers.startsWith("The"));
            MatcherAssert.assertThat(testString, Matchers.endsWith("dog."));
            MatcherAssert.assertThat(testString, Matchers.containsStringIgnoringCase("the quick"));
            MatcherAssert.assertThat(testString, Matchers.stringContainsInOrder("quick", "jumps", "lazy"));
            MatcherAssert.assertThat(testString, Matchers.not(Matchers.emptyOrNullString()));
        }

        @Test
        void collectionMatchersExercise() {

            List<String> fruit = List.of(
                    "apple", "pear", "banana", "peach", "pomegranate", "pineapple", "lemon");

            MatcherAssert.assertThat(fruit, Matchers.hasSize(7));
            MatcherAssert.assertThat(fruit, Matchers.containsInRelativeOrder("apple", "banana", "pomegranate", "lemon"));
            MatcherAssert.assertThat(fruit, Matchers.hasItems("banana", "pear"));
            MatcherAssert.assertThat(fruit, Matchers.containsInAnyOrder("lemon", "pineapple", "pomegranate", "apple", "peach", "pear", "banana"));
            MatcherAssert.assertThat(fruit, Matchers.not(Matchers.hasItem(Matchers.endsWith("g"))));

        }
        @Test
        public void given7And3_ToString_OutputContainsCalculator_etc() {

            Calculator calc = new Calculator(7, 3);

            MatcherAssert.assertThat(
                    calc.toString(),
                    Matchers.allOf(
                            Matchers.containsString("Calculator"),
                            Matchers.containsString("7"),
                            Matchers.containsString("3")
                    ));

            MatcherAssert.assertThat(
                    calc.toString(),
                    Matchers.anyOf(
                            Matchers.containsString("NotCalculator"),
                            Matchers.containsString("7"),
                            Matchers.containsString("10")
                    ));
        }

    }
}