package org.example;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    @ParameterizedTest
    @MethodSource("nameData")
    @DisplayName("Test account")
    @Description("Test account")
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
