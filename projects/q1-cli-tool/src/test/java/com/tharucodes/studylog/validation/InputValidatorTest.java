package com.tharucodes.studylog.validation;

import com.tharucodes.studylog.exception.InvalidInputException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InputValidatorTest {

    @Test
    void requireNonBlankTrimsValidString() {
        assertEquals("Two Sum", InputValidator.requireNonBlank("  Two Sum  ", "Title"));
    }

    @Test
    void requireNonBlankRejectsEmptyOrOversizedStrings() {
        assertThrows(InvalidInputException.class, () -> InputValidator.requireNonBlank("   ", "Title"));
        assertThrows(InvalidInputException.class, () -> InputValidator.requireNonBlank(null, "Title"));
        assertThrows(InvalidInputException.class,
                () -> InputValidator.requireNonBlank("a".repeat(121), "Title"));
    }

    @Test
    void parsePositiveIdRejectsZeroNegativeAndNonNumeric() {
        assertEquals(7, InputValidator.parsePositiveId("7"));
        assertThrows(InvalidInputException.class, () -> InputValidator.parsePositiveId("0"));
        assertThrows(InvalidInputException.class, () -> InputValidator.parsePositiveId("-3"));
        assertThrows(InvalidInputException.class, () -> InputValidator.parsePositiveId("abc"));
    }

    @Test
    void parseDateOrDefaultParsesIsoDateAndRejectsMalformed() {
        LocalDate fallback = LocalDate.of(2027, 1, 1);
        assertEquals(fallback, InputValidator.parseDateOrDefault(null, fallback));
        assertEquals(LocalDate.of(2027, 2, 10), InputValidator.parseDateOrDefault("2027-02-10", fallback));
        assertThrows(InvalidInputException.class,
                () -> InputValidator.parseDateOrDefault("10-02-2027", fallback));
    }
}
