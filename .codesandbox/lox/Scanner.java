package com.craftinginterpreter.loc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.list;
import java.util.map;
import static com.craftinginterpreters.lox.TokenType.*; 

class Scanner {
    private final String source;
    privatefinsl List<Token> tokens = new ArrayList<>()

    Scanner(String source) {
        this.source = source;
    }
} 

List<Token> scanTokens() { 
    while (!isAtEnd()) {
        scanToken
    }

    tokens.add(new Token(EOF, "", null, line));
    return tokens;
}
