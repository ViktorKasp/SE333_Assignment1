package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumberUtilsTest {

    @Test
    void add_leftNull_returnsNull() {
        // Arrange
        List<Integer> left = null;
        List<Integer> right = Arrays.asList(1, 2, 3);

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertNull(result);
    }

    @Test
    void add_rightNull_returnsNull() {
        // Arrange
        List<Integer> left = Arrays.asList(1, 2, 3);
        List<Integer> right = null;

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertNull(result);
    }

    @Test
    void add_bothEmpty_returnsZeroList() {
        // Arrange
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(Arrays.asList(0), result);
    }

    @Test
    void add_twoDigitPlusTwoDigit_noCarry_returnsSum() {
        // Arrange
        List<Integer> left = new ArrayList<>(Arrays.asList(2, 3));  // 23
        List<Integer> right = new ArrayList<>(Arrays.asList(4, 2)); // 42

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(Arrays.asList(6, 5), result); // 65
    }

    @Test
    void add_differentLengths_returnsSum() {
        // Arrange
        List<Integer> left = new ArrayList<>(Arrays.asList(1, 2, 3)); // 123
        List<Integer> right = new ArrayList<>(Collections.singletonList(9)); // 9

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(Arrays.asList(1, 3, 2), result); // 132
    }

    @Test
    void add_singleDigitCarry_createsTwoDigits() {
        // Arrange
        List<Integer> left = new ArrayList<>(Collections.singletonList(9));
        List<Integer> right = new ArrayList<>(Collections.singletonList(1));

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(Arrays.asList(1, 0), result); // 10
    }

    @Test
    void add_rightContainsDigitGreaterThanNine_throwsIllegalArgumentException() {
        // Arrange
        List<Integer> left = new ArrayList<>(Arrays.asList(1, 2, 3));
        List<Integer> right = new ArrayList<>(Arrays.asList(1, 10, 3));

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> NumberUtils.add(left, right));
    }

    @Test
    void add_leftContainsNegativeDigit_throwsIllegalArgumentException() {
        // Arrange
        List<Integer> left = new ArrayList<>(Arrays.asList(1, -1, 3));
        List<Integer> right = new ArrayList<>(Arrays.asList(1, 2, 3));

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> NumberUtils.add(left, right));
    }

    @Test
    void add_inputsWithLeadingZeros_resultHasNoLeadingZeros() {
        // Arrange
        List<Integer> left = new ArrayList<>(Arrays.asList(0, 0, 1, 2));  // 0012
        List<Integer> right = new ArrayList<>(Arrays.asList(0, 0, 0, 3)); // 0003

        // Act
        List<Integer> result = NumberUtils.add(left, right);

        // Assert
        assertEquals(Arrays.asList(1, 5), result); // 15
    }
}