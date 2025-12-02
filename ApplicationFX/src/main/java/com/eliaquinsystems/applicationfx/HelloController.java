package com.eliaquinsystems.applicationfx;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Controlador principal. Contiene implementaciones didácticas para:
 * LA1: unidades 1..6
 * LA2: unidades 1..4
 *
 * Todo el paso a paso se imprime con System.out.println(...) y adicionalmente
 * se redirige System.out hacia la TextArea de la interfaz para ver la traza.
 */
public class HelloController {

    @FXML private Label labelTitle;
    @FXML private Label labelInstructions;
    @FXML private ComboBox<String> cbUnidades;
    @FXML private TextField tfInput;
    @FXML private Button btnProcesar;
    @FXML private Button btnLimpiar;
    @FXML private TextArea taConsole;

    // listado de unidades (clave legible)
    private final List<String> unidades = Arrays.asList(
            // LA1
            "LA1 - Unidad 1: Teoría de lenguajes formales",
            "LA1 - Unidad 2: Expresiones regulares",
            "LA1 - Unidad 3: Autómatas finitos",
            "LA1 - Unidad 4: Análisis léxico",
            "LA1 - Unidad 5: Gramáticas",
            "LA1 - Unidad 6: Máquinas de Turing",
            // LA2
            "LA2 - Unidad 1: Análisis semántico",
            "LA2 - Unidad 2: Código intermedio (IR)",
            "LA2 - Unidad 3: Optimización",
            "LA2 - Unidad 4: Código objeto"
    );

    @FXML
    private void initialize() {
        // UI setup
        labelTitle.setText("Compilador — Lenguajes y Autómatas I & II");
        cbUnidades.getItems().setAll(unidades);
        cbUnidades.getSelectionModel().selectFirst();
        updateInstructions(cbUnidades.getSelectionModel().getSelectedItem());

        // redirect System.out to the TextArea
        redirectSystemOutToTextArea();

        // handlers
        cbUnidades.setOnAction(e -> updateInstructions(cbUnidades.getSelectionModel().getSelectedItem()));
        btnProcesar.setOnAction(e -> procesar());
        btnLimpiar.setOnAction(e -> {
            tfInput.clear();
            taConsole.clear();
            System.out.println("Consola limpiada.");
        });
        tfInput.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) procesar();
        });

        System.out.println("Aplicacion iniciada. Seleccione una unidad y presione Procesar.");
    }

    private void updateInstructions(String unidad) {
        StringBuilder sb = new StringBuilder();
        sb.append("Unidad seleccionada:\n").append(unidad).append("\n\n");
        switch (unidad) {
            case "LA1 - Unidad 1: Teoria de lenguajes formales":
                sb.append("Breve: Alfabeto, palabras y lenguajes. Ingresa una cadena (ej: aabb).\n");
                sb.append("Se comprobara pertenencia a L = { a^n b^n } (demostración didáctica).\n");
                break;
            case "LA1 - Unidad 2: Expresiones regulares":
                sb.append("Breve: Expresiones regulares. Ingresa la cadena a validar (ej: abbb).\n");
                sb.append("Se validará contra la regex de ejemplo: a(b|c)*\n");
                break;
            case "LA1 - Unidad 3: Autómatas finitos":
                sb.append("Breve: DFA que reconoce cadenas binarias que terminan en '01'.\n");
                sb.append("Ingresa cadena en {0,1} (ej: 1101).\n");
                break;
            case "LA1 - Unidad 4: Análisis léxico":
                sb.append("Breve: Tokenizador simple. Ingresa una línea de código (ej: x = 12 + y;)\n");
                break;
            case "LA1 - Unidad 5: Gramáticas":
                sb.append("Breve: Parseo (expresiones aritméticas). Ingresa expresión (ej: (1+2)*3)\n");
                break;
            case "LA1 - Unidad 6: Máquinas de Turing":
                sb.append("Breve: Simulación de incremento binario (suma 1). Ingresa bits (ej: 0111)\n");
                break;
            case "LA2 - Unidad 1: Análisis semántico":
                sb.append("Breve: Comprobación de tipos simple en asignaciones (ej: a = 3 + true;)\n");
                break;
            case "LA2 - Unidad 2: Código intermedio (IR)":
                sb.append("Breve: Generación de 3-direcciones (TAC) desde expresión aritmética.\n");
                sb.append("Ingresa expresión (ej: (a+b)*c)\n");
                break;
            case "LA2 - Unidad 3: Optimización":
                sb.append("Breve: Plegado de constantes y eliminación simple de código muerto sobre TAC.\n");
                break;
            case "LA2 - Unidad 4: Código objeto":
                sb.append("Breve: Generación de pseudo-assembly desde TAC (ejemplo ilustrativo).\n");
                break;
            default:
                sb.append("Seleccione una unidad válida.\n");
        }
        labelInstructions.setText(sb.toString());
    }

    private void procesar() {
        String unidad = cbUnidades.getSelectionModel().getSelectedItem();
        String input = tfInput.getText() == null ? "" : tfInput.getText().trim();

        System.out.println("--------------------------------------------------");
        System.out.println("Unidad solicitada: " + unidad);
        System.out.println("Entrada: '" + input + "'\n");

        try {
            if (unidad.startsWith("LA1")) {
                switch (unidad) {
                    case "LA1 - Unidad 1: Teoría de lenguajes formales": la1_unit1(input); break;
                    case "LA1 - Unidad 2: Expresiones regulares": la1_unit2(input); break;
                    case "LA1 - Unidad 3: Autómatas finitos": la1_unit3(input); break;
                    case "LA1 - Unidad 4: Análisis léxico": la1_unit4(input); break;
                    case "LA1 - Unidad 5: Gramáticas": la1_unit5(input); break;
                    case "LA1 - Unidad 6: Máquinas de Turing": la1_unit6(input); break;
                }
            } else if (unidad.startsWith("LA2")) {
                switch (unidad) {
                    case "LA2 - Unidad 1: Análisis semántico": la2_unit1(input); break;
                    case "LA2 - Unidad 2: Código intermedio (IR)": la2_unit2(input); break;
                    case "LA2 - Unidad 3: Optimización": la2_unit3(input); break;
                    case "LA2 - Unidad 4: Código objeto": la2_unit4(input); break;
                }
            } else {
                System.out.println("Unidad desconocida.");
            }
        } catch (Exception ex) {
            System.out.println("Error al ejecutar la unidad: " + ex.getMessage());
            ex.printStackTrace(System.out);
        }

        System.out.println("\nProceso finalizado.\n");
    }

    // ---------------- LA1 implementations ----------------

    private void la1_unit1(String input) {
        System.out.println("[LA1-U1] Teoría de lenguajes formales - comprobando alfabeto y pertenencia simple");
        String alphabet = "ab";
        System.out.println("Alfabeto demo: {'a','b'}");
        if (input.isEmpty()) { System.out.println("No se ingreso cadena."); return; }

        // check alphabet
        boolean ok = true;
        for (char c : input.toCharArray()) {
            if (alphabet.indexOf(c) < 0) {
                System.out.println("Caracter no permitido: '" + c + "'");
                ok = false;
            }
        }
        if (!ok) { System.out.println("=> La cadena contiene caracteres fuera del alfabeto."); return; }
        System.out.println("=> Todos los caracteres pertenecen al alfabeto.");

        // membership test for a^n b^n
        System.out.println("Comprobando pertenencia a L = { a^n b^n | n >= 0 }");
        int i = 0, aCount = 0;
        while (i < input.length() && input.charAt(i) == 'a') { aCount++; i++; }
        int bCount = 0;
        while (i < input.length() && input.charAt(i) == 'b') { bCount++; i++; }
        if (i != input.length()) {
            System.out.println("Cadena con orden incorrecto u otros caracteres.");
            System.out.println("=> No pertenece a L");
        } else if (aCount == bCount) {
            System.out.println("aCount=" + aCount + ", bCount=" + bCount);
            System.out.println("=> Pertenece a L");
        } else {
            System.out.println("aCount=" + aCount + ", bCount=" + bCount);
            System.out.println("=> No pertenece a L");
        }
    }

    private void la1_unit2(String input) {
        System.out.println("[LA1-U2] Expresiones regulares - demo de compilacion y comprobacion");
        String sampleRegex = "a(b|c)*";
        System.out.println("Regex de ejemplo: " + sampleRegex);
        System.out.println("Compilando con java.util.regex.Pattern (demo)...");

        Pattern p = Pattern.compile(sampleRegex);
        System.out.println("Pattern compilado. Simulando pasos: tokenizacion -> NFA -> simulacion");
        boolean matches = p.matcher(input).matches();
        System.out.println("Resultado: matches=" + matches);
        System.out.println(matches ? "=> La cadena cumple la regex." : "=> La cadena NO cumple la regex.");
    }

    private void la1_unit3(String input) {
        System.out.println("[LA1-U3] Autómatas finitos - simulación de DFA que reconoce sufijo '01'");
        if (input.isEmpty()) { System.out.println("Ingrese cadena en {0,1}"); return; }
        String state = "q0";
        System.out.println("Estado inicial: q0");
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            System.out.println("Lectura: '" + c + "' desde estado " + state);
            if (state.equals("q0")) {
                if (c == '0') state = "q1";
                else if (c == '1') state = "q0";
                else { System.out.println("Caracter no válido: '" + c + "'"); state = "ERR"; break; }
            } else if (state.equals("q1")) {
                if (c == '0') state = "q1";
                else if (c == '1') state = "q2";
                else { System.out.println("Caracter no válido: '" + c + "'"); state = "ERR"; break; }
            } else if (state.equals("q2")) {
                if (c == '0') state = "q1";
                else if (c == '1') state = "q0";
                else { System.out.println("Caracter no válido: '" + c + "'"); state = "ERR"; break; }
            }
            System.out.println(" -> Nuevo estado: " + state);
        }
        boolean accept = state.equals("q2");
        System.out.println("Estado final: " + state);
        System.out.println(accept ? "=> ACEPTA (termina en 01)" : "=> RECHAZA");
    }

    private void la1_unit4(String input) {
        System.out.println("[LA1-U4] Análisis léxico - tokenizador simple");
        if (input.isEmpty()) { System.out.println("Ingrese una línea (ej: x = 12 + y;)"); return; }

        List<TokenPattern> tokenPatterns = Arrays.asList(
                new TokenPattern("NUMBER", "^(\\d+)(.*)$"),
                new TokenPattern("IDENT", "^([a-zA-Z_][a-zA-Z0-9_]*)(.*)$"),
                new TokenPattern("OP", "^([+\\-*/=])(.*)$"),
                new TokenPattern("PUNCT", "^([;()])(.*)$"),
                new TokenPattern("WS", "^(\\s+)(.*)$")
        );

        String s = input;
        int step = 0;
        while (!s.isEmpty()) {
            step++;
            System.out.println("Paso " + step + ": restante -> '" + s + "'");
            boolean matched = false;
            for (TokenPattern tp : tokenPatterns) {
                Pattern p = Pattern.compile(tp.regex);
                Matcher m = p.matcher(s);
                if (m.matches()) {
                    String tok = m.group(1);
                    s = m.group(2);
                    if (!tp.name.equals("WS")) {
                        System.out.println("  -> Token reconocido: <" + tp.name + ", '" + tok + "'>");
                    } else {
                        System.out.println("  -> Separador (whitespace) consumido");
                    }
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                System.out.println("  -> Error léxico: no se puede tokenizar el prefijo: '" + s + "'");
                break;
            }
        }
        System.out.println("Análisis léxico terminado.");
    }

    private void la1_unit5(String input) {
        System.out.println("[LA1-U5] Gramáticas - parseo recursivo-descendente (expresiones aritméticas)");
        if (input.isEmpty()) { System.out.println("Ingrese una expresión (ej: (1+2)*3)"); return; }

        ExprParser parser = new ExprParser(input);
        try {
            ExprNode root = parser.parseExpression();
            if (!parser.atEnd()) {
                System.out.println("Error: entrada restante -> '" + parser.remaining() + "'");
            } else {
                System.out.println("Parseo exitoso. Árbol (prefijo): ");
                root.printPrefix("");
            }
        } catch (RuntimeException ex) {
            System.out.println("Error de parseo: " + ex.getMessage());
        }
    }

    private void la1_unit6(String input) {
        System.out.println("[LA1-U6] Máquinas de Turing - simulación incremento binario (didáctico)");
        if (input.isEmpty()) { System.out.println("Ingrese una cadena binaria (ej: 0111)"); return; }

        char[] tape = new char[Math.max(32, input.length() + 5)];
        Arrays.fill(tape, '_');
        System.arraycopy(input.toCharArray(), 0, tape, 0, input.length());
        int head = input.length() - 1;
        System.out.println("Cinta inicial: " + new String(tape).replaceAll("_+$", ""));
        int steps = 0;
        boolean carry = true;
        while (carry && head >= 0) {
            steps++;
            System.out.println("Paso " + steps + ": head=" + head + ", read='" + tape[head] + "'");
            if (tape[head] == '0') { tape[head] = '1'; carry = false; System.out.println("Escribe 1, carry resuelto"); }
            else if (tape[head] == '1') { tape[head] = '0'; carry = true; System.out.println("Escribe 0, carry continúa"); }
            else { System.out.println("Caracter en cinta no valido, asumiendo 0"); tape[head] = '1'; carry = false; }
            head--;
        }
        if (carry) {
            String newTape = '1' + new String(tape).replaceAll("_+$", "");
            System.out.println("Carry final: cinta -> " + newTape);
        } else {
            String finalTape = new String(tape).replaceAll("_+$", "");
            System.out.println("Cinta final: " + finalTape);
        }
    }

    // ---------------- LA2 implementations ----------------

    private void la2_unit1(String input) {
        System.out.println("[LA2-U1] Análisis semántico - inferencia de tipos simple");
        if (!input.contains("=")) { System.out.println("Formato esperado: id = expr;"); return; }
        String[] parts = input.split("=", 2);
        String var = parts[0].trim();
        String expr = parts[1].trim();
        if (expr.endsWith(";")) expr = expr.substring(0, expr.length() - 1).trim();
        System.out.println("Variable: " + var + ", expresión: " + expr);
        String type = inferType(expr);
        System.out.println("Tipo inferido: " + type);
        String declaredType = "int"; // demo
        System.out.println("Tipo declarado de ejemplo: " + declaredType);
        if (!declaredType.equals(type)) System.out.println("=> ERROR SEMÁNTICO: asignación incompatible (" + declaredType + " <- " + type + ")");
        else System.out.println("=> Asignación semánticamente correcta.");
    }

    private void la2_unit2(String input) {
        System.out.println("[LA2-U2] Código intermedio (IR) - generación TAC (3-direcciones)");
        if (input.isEmpty()) { System.out.println("Ingrese una expresión aritmética (ej: (a+b)*c)"); return; }
        ExprParser parser = new ExprParser(input);
        try {
            ExprNode root = parser.parseExpression();
            TACGenerator gen = new TACGenerator();
            List<String> tac = gen.generate(root);
            System.out.println("TAC generado:");
            tac.forEach(s -> System.out.println("  " + s));
        } catch (RuntimeException ex) {
            System.out.println("Error al parsear para IR: " + ex.getMessage());
        }
    }

    private void la2_unit3(String input) {
        System.out.println("[LA2-U3] Optimización - plegado de constantes y eliminación simple de código muerto");
        System.out.println("Crearemos un TAC demo y aplicaremos optimizaciones simples.");

        List<String> tac = new ArrayList<>();
        tac.add("t1 = 2 + 3");
        tac.add("t2 = t1 * 4");
        tac.add("t3 = a + b");
        tac.add("t4 = t2 + 0");
        tac.add("RETURN t3");

        System.out.println("TAC original:");
        tac.forEach(s -> System.out.println("  " + s));

        // constant folding (very naive)
        System.out.println("\nAplicando plegado de constantes...");
        Map<String,Integer> constVals = new HashMap<>();
        List<String> folded = new ArrayList<>();
        for (String s : tac) {
            if (s.matches("t\\d+ = \\d+ \\+ \\d+")) {
                String[] parts = s.split(" = ");
                String lhs = parts[0].trim();
                String[] rhs = parts[1].split(" \\+ ");
                int v = Integer.parseInt(rhs[0].trim()) + Integer.parseInt(rhs[1].trim());
                constVals.put(lhs, v);
                folded.add(lhs + " = " + v);
                System.out.println("  Plegado: " + s + "  => " + lhs + " = " + v);
            } else {
                folded.add(s);
            }
        }

        System.out.println("\nEliminando código muerto (naive)...");
        Set<String> used = new HashSet<>();
        for (int i = folded.size()-1; i >= 0; i--) {
            String s = folded.get(i);
            if (s.startsWith("RETURN")) {
                String v = s.replace("RETURN", "").trim();
                used.add(v);
            } else if (s.matches("t\\d+ = .*")) {
                String lhs = s.split(" = ")[0].trim();
                String rhs = s.split(" = ")[1];
                for (String tok : rhs.split(" ")) if (tok.matches("t\\d+")) used.add(tok);
                if (!used.contains(lhs)) {
                    System.out.println("  Eliminado: " + s + " (" + lhs + " no usado)");
                    folded.remove(i);
                }
            }
        }

        System.out.println("\nTAC optimizado:");
        folded.forEach(s -> System.out.println("  " + s));
    }

    private void la2_unit4(String input) {
        System.out.println("[LA2-U4] Código objeto - pseudo-assembly desde TAC (ejemplo)");
        System.out.println("Ejemplo (TAC -> pseudo-assembly) para: t1 = a + b");
        System.out.println("  MOV R1, [a]");
        System.out.println("  MOV R2, [b]");
        System.out.println("  ADD R1, R2");
        System.out.println("  MOV [t1], R1");
        System.out.println("\n(Esto es ilustrativo; para una traducción real se necesita un backend completo.)");
    }

    // ---------------- Helpers ----------------

    private String inferType(String expr) {
        if (expr.contains("true") || expr.contains("false")) return "boolean";
        if (expr.matches("[0-9+\\-*/ ()]+")) return "int";
        return "unknown";
    }

    private void redirectSystemOutToTextArea() {
        OutputStream os = new OutputStream() {
            private final StringBuilder buf = new StringBuilder();
            @Override
            public void write(int b) {
                buf.append((char)b);
                if (b == '\n') {
                    String s = buf.toString();
                    buf.setLength(0);
                    Platform.runLater(() -> taConsole.appendText(s));
                }
            }
        };
        PrintStream ps = new PrintStream(os, true);
        System.setOut(ps);
        System.setErr(ps);
    }

    // TokenPattern for lexer
    private static class TokenPattern {
        final String name;
        final String regex;
        TokenPattern(String name, String regex) { this.name = name; this.regex = regex; }
    }

    // ---- Simple expression parser & AST for LA1-U5 and LA2-U2 ----
    private static class ExprParser {
        private final String s;
        private int pos = 0;
        ExprParser(String s) { this.s = s.trim(); }

        ExprNode parseExpression() { return parseE(); }

        private ExprNode parseE() {
            ExprNode left = parseT();
            skipWS();
            while (!atEnd() && peek() == '+') {
                consume(); skipWS();
                ExprNode right = parseT();
                left = new BinOpNode('+', left, right);
                skipWS();
            }
            return left;
        }
        private ExprNode parseT() {
            ExprNode left = parseF();
            skipWS();
            while (!atEnd() && peek() == '*') {
                consume(); skipWS();
                ExprNode right = parseF();
                left = new BinOpNode('*', left, right);
                skipWS();
            }
            return left;
        }
        private ExprNode parseF() {
            skipWS();
            if (atEnd()) throw new RuntimeException("Expresión incompleta");
            char c = peek();
            if (c == '(') {
                consume();
                ExprNode e = parseE();
                skipWS();
                if (atEnd() || peek() != ')') throw new RuntimeException("Se esperaba ')'");
                consume();
                return e;
            }
            if (Character.isDigit(c)) {
                StringBuilder sb = new StringBuilder();
                while (!atEnd() && Character.isDigit(peek())) sb.append(consume());
                return new NumberNode(Integer.parseInt(sb.toString()));
            }
            if (Character.isLetter(c)) {
                StringBuilder sb = new StringBuilder();
                while (!atEnd() && (Character.isLetterOrDigit(peek()) || peek() == '_')) sb.append(consume());
                return new IdentNode(sb.toString());
            }
            throw new RuntimeException("Token inesperado: '" + c + "'");
        }
        boolean atEnd() { skipWS(); return pos >= s.length(); }
        String remaining() { return s.substring(pos); }
        private void skipWS() { while (pos < s.length() && Character.isWhitespace(s.charAt(pos))) pos++; }
        private char peek() { return s.charAt(pos); }
        private char consume() { return s.charAt(pos++); }
    }

    private static abstract class ExprNode { abstract void printPrefix(String indent); }
    private static class NumberNode extends ExprNode { final int value; NumberNode(int v) { this.value = v; } void printPrefix(String indent) { System.out.println(indent + "NUMBER(" + value + ")"); } }
    private static class IdentNode extends ExprNode { final String name; IdentNode(String n) { this.name = n; } void printPrefix(String indent) { System.out.println(indent + "IDENT(" + name + ")"); } }
    private static class BinOpNode extends ExprNode { final char op; final ExprNode left, right; BinOpNode(char op, ExprNode l, ExprNode r) { this.op = op; left = l; right = r; } void printPrefix(String indent) { System.out.println(indent + "OP(" + op + ")"); left.printPrefix(indent + "  "); right.printPrefix(indent + "  "); } }

    // TAC generator (naive)
    private static class TACGenerator {
        private int tempCount = 0;
        private final List<String> code = new ArrayList<>();
        List<String> generate(ExprNode node) {
            code.clear(); tempCount = 0;
            String res = emit(node);
            code.add("RESULT = " + res);
            return new ArrayList<>(code);
        }
        private String emit(ExprNode node) {
            if (node instanceof NumberNode) return Integer.toString(((NumberNode) node).value);
            if (node instanceof IdentNode) return ((IdentNode) node).name;
            if (node instanceof BinOpNode) {
                BinOpNode b = (BinOpNode) node;
                String L = emit(b.left);
                String R = emit(b.right);
                String t = "t" + (++tempCount);
                code.add(t + " = " + L + " " + b.op + " " + R);
                return t;
            }
            throw new RuntimeException("Nodo desconocido");
        }
    }
}
