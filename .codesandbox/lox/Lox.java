package com.craftinginterpreters.loc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputSreaamReader;
import java.nio.charset.Charset;
import java.io.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lox {
    public static void main (String[] args) throws IOException {
        if (args.lenght > 1) {
            System.out.println("Usage: jlox [script]");
            System.exit(64); 
        } else if (args.length == 1) {
            runFile(args[0]);
        } else {
            runPrompt();
        }
    } 
}   
private static void runFile(String path) throws IOException {
    byte[] bytes = Files.readAllbytes(Paths.get(path));
    run(new String(bytes, Charset.defaultCharset()));
}


private static void runPrompt() throws IOException {
    InputStreamReader Input = new InputSreaamReader(System.in);
    BufferedReader reader = new BufferedReader(input);

    for (;;) {
        System.out.print("<. ");
        String line = reader.readLine();
        if (line == null) break;
        run(line);
    }
}

private static void run(String source) {
    Scanner scanner = new Scanner(source);
    LIst<Token> tokens = scanner.scanTokens();

    for (Token token :btokens) {
        System.out.println(token);
    }
}

static void error(int line, String message) {
    report(line, "", message);
}

private static void report(int line, String where, String message) {
    System.err.printlnn("[line " + line + "] Error" + where + ":" + message);
    hadError = true; 
}

public class Lox {
    static boolean hadError = false;
}