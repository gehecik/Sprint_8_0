package org.exemple;

import org.example.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.NullString;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountTest {

    @ParameterizedTest
    @MethodSource("nameData")
    public void checkAccountValidNameTest(String name, boolean expected) {
        Account account = new Account(name);

        assertEquals(expected, account.checkNameToEmboss());
    }

    private static Stream<Arguments> nameData() {
        return Stream.of(
                Arguments.of("Name Surname", true),
                Arguments.of("N S", true),
                Arguments.of("Name Surnameeeeeeee", true),
                Arguments.of("LooooooooooooooongName S", false),
                Arguments.of("NameSurname", false),
                Arguments.of(" NameSurname", false),
                Arguments.of("NameSurname ", false),
                Arguments.of("Name  Surname", false),
                Arguments.of(" Name Surname ", false),
                Arguments.of(null, false),
                Arguments.of("", false),
                Arguments.of("   ", false)
        );
    }


}
