package org.example;

public class Account {
    private final String name;

    public Account(String name) {
        this.name = name;
    }

    public boolean checkNameToEmboss() {
        if (name == null || name.isBlank()) {
            return false;
        }

        return checkLength(name) && checkNameRe(name);
    }

    public boolean checkLength(String name) {
        int len = name.length();
        return len >= 3 && len <= 19;
    }

    public boolean checkNameRe(String name) {
//        if (name.chars().filter(ch -> ch == ' ').count() != 1) {
//            return false;
//        }
        return name.matches("^[^ ]{1,17} [^ ]+$");
    }

    public boolean checkStartsEnds(String name) {
        return ! (name.startsWith(" ") || name.endsWith(" "));
    }

}
