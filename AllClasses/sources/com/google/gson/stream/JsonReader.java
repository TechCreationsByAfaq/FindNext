package com.google.gson.stream;

import S0.r;
import com.google.gson.Strictness;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.TroubleshootingGuide;
import f5.f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public class JsonReader implements Closeable {
    static final int BUFFER_SIZE = 1024;
    static final int DEFAULT_NESTING_LIMIT = 255;
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 17;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final char[] buffer;
    private final Reader in;
    private int limit;
    private int lineNumber;
    private int lineStart;
    private int nestingLimit;
    private int[] pathIndices;
    private String[] pathNames;
    int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int pos;
    private int[] stack;
    private int stackSize;
    private Strictness strictness;

    static {
        JsonReaderInternalAccess.INSTANCE = new AnonymousClass1();
    }

    public JsonReader(Reader r52) {
        this.strictness = Strictness.LEGACY_STRICT;
        this.nestingLimit = DEFAULT_NESTING_LIMIT;
        this.buffer = new char[BUFFER_SIZE];
        this.pos = 0;
        this.limit = 0;
        this.lineNumber = 0;
        this.lineStart = 0;
        this.peeked = 0;
        int[] r22 = new int[32];
        this.stack = r22;
        this.stackSize = 1;
        r22[0] = 6;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        Objects.requireNonNull(r52, "in == null");
        this.in = r52;
    }

    public static /* synthetic */ IllegalStateException access$000(JsonReader r02, String r12) {
        return r02.unexpectedTokenError(r12);
    }

    private void checkLenient() {
        if (this.strictness != Strictness.LENIENT) goto L6;
        return;
    L6:
        throw syntaxError("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
    }

    private void consumeNonExecutePrefix() {
        nextNonWhitespace(true);
        int r02 = this.pos;
        this.pos = r02 - 1;
        if ((r02 + 4) > this.limit) goto L5;
    L7:
        int r03 = this.pos;
        char[] r12 = this.buffer;
        if (r12[r03] == ')') goto L10;
        return;
    L10:
        if (r12[r03 + 1] == ']') goto L12;
        return;
    L12:
        if (r12[r03 + 2] == '}') goto L14;
        return;
    L14:
        if (r12[r03 + 3] == '\'') goto L16;
        return;
    L16:
        if (r12[r03 + 4] != '\n') goto L24;
        this.pos = r03 + 5;
        return;
    L24:
        return;
    L5:
        if (fillBuffer(5) == true) goto L7;
    }

    private boolean fillBuffer(int r8) {
        char[] r02 = this.buffer;
        int r12 = this.lineStart;
        int r22 = this.pos;
        this.lineStart = r12 - r22;
        int r13 = this.limit;
        if (r13 == r22) goto L5;
        int r14 = r13 - r22;
        this.limit = r14;
        System.arraycopy(r02, r22, r02, 0, r14);
    L6:
        this.pos = 0;
    L7:
        Reader r15 = this.in;
        int r23 = this.limit;
        int r16 = r15.read(r02, r23, r02.length - r23);
        if (r16 == (-1)) goto L19;
        int r24 = this.limit + r16;
        this.limit = r24;
        if (this.lineNumber != 0) goto L17;
        int r17 = this.lineStart;
        if (r17 != 0) goto L17;
        if (r24 <= 0) goto L17;
        if (r02[0] != 65279) goto L17;
        this.pos++;
        this.lineStart = r17 + 1;
        r8 = r8 + 1;
    L17:
        if (r24 < r8) goto L7;
        return true;
    L19:
        return false;
    L5:
        this.limit = 0;
        goto L6
    }

    private String getPath(boolean r52) {
        StringBuilder r02 = new StringBuilder("$");
        int r12 = 0;
    L3:
        int r22 = this.stackSize;
        if (r12 >= r22) goto L21;
        int r32 = this.stack[r12];
        switch(r32) {
            case 1: goto L12;
            case 2: goto L12;
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L19;
            case 7: goto L19;
            case 8: goto L19;
            default: goto L8;
        };
    L9:
        r02.append('.');
        String r23 = this.pathNames[r12];
        if (r23 == null) goto L19;
        r02.append(r23);
        goto L19
    L12:
        int r33 = this.pathIndices[r12];
        if (r52 == false) goto L18;
        if (r33 <= 0) goto L18;
        if (r12 != (r22 - 1)) goto L18;
        r33 = r33 - 1;
    L18:
        r02.append('[');
        r02.append(r33);
        r02.append(']');
        goto L19
    L8:
        throw new AssertionError(f.q(r32, "Unknown scope value: "));
    L19:
        r12 = r12 + 1;
        goto L3
    L21:
        return r02.toString();
    }

    private boolean isLiteral(char r22) {
        if (r22 != '\t') goto L5;
        return false;
    L5:
        if (r22 != '\n') goto L7;
        return false;
    L7:
        if (r22 != '\f') goto L9;
        return false;
    L9:
        if (r22 != '\r') goto L11;
        return false;
    L11:
        if (r22 != ' ') goto L13;
        return false;
    L13:
        if (r22 != '#') goto L15;
    L31:
        checkLenient();
        return false;
    L15:
        if (r22 != ',') goto L17;
        return false;
    L17:
        if (r22 == '/') goto L31;
        if (r22 == '=') goto L31;
        if (r22 != '{') goto L23;
        return false;
    L23:
        if (r22 != '}') goto L25;
        return false;
    L25:
        if (r22 != ':') goto L27;
        return false;
    L27:
        if (r22 == ';') goto L31;
        switch(r22) {
            case 91: goto L43;
            case 92: goto L31;
            case 93: goto L43;
            default: goto L29;
        };
    L29:
        return true;
    L43:
        return false;
    }

    private int nextNonWhitespace(boolean r9) {
        char[] r02 = this.buffer;
        int r12 = this.pos;
        int r22 = this.limit;
    L4:
        if (r12 != r22) goto L13;
        this.pos = r12;
        if (fillBuffer(1) == false) goto L7;
        r12 = this.pos;
        r22 = this.limit;
        goto L13
    L7:
        if (r9 == true) goto L11;
        return -1;
    L11:
        throw new EOFException("End of input" + locationString());
    L13:
        int r42 = r12 + 1;
        char r52 = r02[r12];
        if (r52 == '\n') goto L15;
        if (r52 == ' ') goto L45;
        if (r52 == '\r') goto L45;
        if (r52 == '\t') goto L45;
        if (r52 == '/') goto L25;
        if (r52 != '#') goto L43;
        this.pos = r42;
        checkLenient();
        skipToEndOfLine();
        r12 = this.pos;
        r22 = this.limit;
        goto L4
    L43:
        this.pos = r42;
        return r52;
    L25:
        this.pos = r42;
        if (r42 != r22) goto L30;
        this.pos = r12;
        boolean r13 = fillBuffer(2);
        this.pos++;
        if (r13 == true) goto L30;
        return r52;
    L30:
        checkLenient();
        int r14 = this.pos;
        char r23 = r02[r14];
        if (r23 != '*') goto L32;
        this.pos = r14 + 1;
        if (skipTo("*/") == false) goto L39;
        r12 = this.pos + 2;
        r22 = this.limit;
        goto L4
    L39:
        throw syntaxError("Unterminated comment");
    L32:
        if (r23 != '/') goto L33;
        this.pos = r14 + 1;
        skipToEndOfLine();
        r12 = this.pos;
        r22 = this.limit;
        goto L4
    L33:
        return r52;
    L45:
        r12 = r42;
        goto L4
    L15:
        this.lineNumber++;
        this.lineStart = r42;
        goto L45
    }

    private String nextQuotedValue(char r11) {
        char[] r02 = this.buffer;
        StringBuilder r12 = null;
    L3:
        int r22 = this.pos;
        int r32 = this.limit;
    L4:
        int r42 = r32;
        int r33 = r22;
    L6:
        if (r22 >= r42) goto L31;
        int r7 = r22 + 1;
        char r23 = r02[r22];
        if (this.strictness == Strictness.STRICT) goto L10;
    L14:
        if (r23 == r11) goto L15;
        if (r23 == '\\') goto L23;
        if (r23 != '\n') goto L30;
        this.lineNumber++;
        this.lineStart = r7;
    L30:
        r22 = r7;
        goto L6
    L23:
        this.pos = r7;
        int r72 = r7 - r33;
        int r24 = r72 - 1;
        if (r12 != null) goto L26;
        r12 = new StringBuilder(Math.max(r72 * 2, PEEKED_NUMBER));
    L26:
        r12.append(r02, r33, r24);
        r12.append(readEscapeCharacter());
        r22 = this.pos;
        r32 = this.limit;
        goto L4
    L15:
        this.pos = r7;
        int r73 = (r7 - r33) - 1;
        if (r12 == null) goto L18;
        r12.append(r02, r33, r73);
        return r12.toString();
    L18:
        return new String(r02, r33, r73);
    L10:
        if (r23 >= ' ') goto L14;
        throw syntaxError("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
    L31:
        if (r12 != null) goto L33;
        r12 = new StringBuilder(Math.max((r22 - r33) * 2, PEEKED_NUMBER));
    L33:
        r12.append(r02, r33, r22 - r33);
        this.pos = r22;
        if (fillBuffer(1) == true) goto L3;
        throw syntaxError("Unterminated string");
    }

    private String nextUnquotedValue() {
        StringBuilder r02 = null;
        int r12 = 0;
    L3:
        int r22 = 0;
    L4:
        int r32 = this.pos;
        if ((r32 + r22) < this.limit) goto L6;
        if (r22 >= this.buffer.length) goto L41;
        if (fillBuffer(r22 + 1) == true) goto L4;
    L40:
        r12 = r22;
    L45:
        if (r02 != null) goto L47;
        String r03 = new String(this.buffer, this.pos, r12);
    L48:
        this.pos += r12;
        return r03;
    L47:
        r02.append(this.buffer, this.pos, r12);
        r03 = r02.toString();
        goto L48
    L41:
        if (r02 != null) goto L43;
        r02 = new StringBuilder(Math.max(r22, PEEKED_NUMBER));
    L43:
        r02.append(this.buffer, this.pos, r22);
        this.pos += r22;
        if (fillBuffer(1) == true) goto L3;
    L6:
        char r33 = this.buffer[r32 + r22];
        if (r33 == '\t') goto L40;
        if (r33 == '\n') goto L40;
        if (r33 == '\f') goto L40;
        if (r33 == '\r') goto L40;
        if (r33 == ' ') goto L40;
        if (r33 == '#') goto L34;
        if (r33 == ',') goto L40;
        if (r33 == '/') goto L34;
        if (r33 == '=') goto L34;
        if (r33 == '{') goto L40;
        if (r33 == '}') goto L40;
        if (r33 == ':') goto L40;
        if (r33 == ';') goto L34;
        switch(r33) {
            case 91: goto L40;
            case 92: goto L34;
            case 93: goto L40;
            default: goto L33;
        };
    L33:
        r22 = r22 + 1;
    L34:
        checkLenient();
        goto L40
    }

    private int peekKeyword() {
        char r02 = this.buffer[this.pos];
        if (r02 != 't') goto L5;
    L20:
        String r03 = "true";
        String r12 = "TRUE";
        int r32 = 5;
    L22:
        if (this.strictness == Strictness.STRICT) goto L24;
        boolean r42 = true;
    L25:
        int r52 = r03.length();
        int r6 = 0;
    L26:
        if (r6 >= r52) goto L41;
        if ((this.pos + r6) >= this.limit) goto L30;
    L32:
        char r7 = this.buffer[this.pos + r6];
        if (r7 == r03.charAt(r6)) goto L39;
        if (r42 == false) goto L38;
        if (r7 == r12.charAt(r6)) goto L39;
    L38:
        return 0;
    L39:
        r6 = r6 + 1;
        goto L26
    L30:
        if (fillBuffer(r6 + 1) == true) goto L32;
        return 0;
    L41:
        if ((this.pos + r52) < this.limit) goto L45;
        if (fillBuffer(r52 + 1) == true) goto L45;
    L47:
        this.pos += r52;
        this.peeked = r32;
        return r32;
    L45:
        if (isLiteral(this.buffer[this.pos + r52]) == false) goto L47;
        return 0;
    L24:
        r42 = false;
        goto L25
    L5:
        if (r02 == 'T') goto L20;
        if (r02 != 'f') goto L10;
    L19:
        r03 = "false";
        r12 = "FALSE";
        r32 = 6;
        goto L22
    L10:
        if (r02 == 'F') goto L19;
        if (r02 != 'n') goto L15;
    L18:
        r03 = "null";
        r12 = "NULL";
        r32 = 7;
        goto L22
    L15:
        if (r02 == 'N') goto L18;
        return 0;
    }

    private int peekNumber() {
        char[] r12 = this.buffer;
        int r22 = this.pos;
        int r32 = this.limit;
        int r6 = 0;
        int r8 = 0;
        char r9 = 0;
        boolean r13 = false;
        boolean r10 = true;
        long r11 = 0;
    L4:
        if ((r22 + r8) == r32) goto L6;
    L12:
        char r14 = r12[r22 + r8];
        if (r14 != '+') goto L15;
        char r42 = 6;
        r6 = 0;
        if (r9 != 5) goto L101;
    L82:
        r9 = r42;
    L100:
        r8 = r8 + 1;
        goto L4
    L101:
        return 0;
    L15:
        if (r14 != 'E') goto L17;
    L90:
        r6 = 0;
        if (r9 != 2) goto L93;
    L96:
        r9 = 5;
        goto L100
    L93:
        if (r9 == 4) goto L96;
        return 0;
    L17:
        if (r14 == 'e') goto L90;
        if (r14 == '-') goto L84;
        r42 = 3;
        if (r14 != '.') goto L23;
        r6 = 0;
        if (r9 == 2) goto L82;
        return 0;
    L23:
        if (r14 < '0') goto L54;
        if (r14 > '9') goto L54;
        if (r9 == 1) goto L52;
        if (r9 == 0) goto L52;
        if (r9 == 2) goto L32;
        if (r9 != 3) goto L48;
        r6 = 0;
        r9 = 4;
        goto L100
    L48:
        if (r9 != 5) goto L50;
    L51:
        r6 = 0;
        r9 = 7;
        goto L100
    L50:
        if (r9 == 6) goto L51;
    L44:
        r6 = 0;
        goto L100
    L32:
        if (r11 == 0) goto L33;
        long r43 = (10 * r11) - (r14 - '0');
        if (r11 > MIN_INCOMPLETE_INTEGER) goto L42;
        if (r11 == MIN_INCOMPLETE_INTEGER) goto L39;
    L41:
        boolean r62 = false;
    L43:
        r10 = r10 & r62;
        r11 = r43;
        goto L44
    L39:
        if (r43 >= r11) goto L41;
    L42:
        r62 = true;
        goto L43
    L33:
        return 0;
    L52:
        r11 = -(r14 - '0');
        r9 = 2;
    L54:
        if (isLiteral(r14) == true) goto L78;
    L55:
        if (r9 != 2) goto L68;
        if (r10 == false) goto L68;
        if (r11 != Long.MIN_VALUE) goto L61;
        if (r13 == false) goto L68;
    L61:
        if (r11 != 0) goto L63;
        if (r13 == true) goto L68;
    L63:
        if (r13 == true) goto L66;
        r11 = -r11;
    L66:
        this.peekedLong = r11;
        this.pos += r8;
        this.peeked = PEEKED_LONG;
        return PEEKED_LONG;
    L68:
        if (r9 != 2) goto L70;
    L76:
        this.peekedNumberLength = r8;
        this.peeked = PEEKED_NUMBER;
        return PEEKED_NUMBER;
    L70:
        if (r9 == 4) goto L76;
        if (r9 == 7) goto L76;
        return 0;
    L78:
        return 0;
    L84:
        r42 = 6;
        r6 = 0;
        if (r9 != 0) goto L87;
        r9 = 1;
        r13 = true;
        goto L100
    L87:
        if (r9 == 5) goto L82;
        return 0;
    L6:
        if (r8 == r12.length) goto L7;
        if (fillBuffer(r8 + 1) == false) goto L55;
        r22 = this.pos;
        r32 = this.limit;
        goto L12
    L7:
        return r6;
    }

    private void push(int r42) {
        int r02 = this.stackSize;
        if ((r02 - 1) >= this.nestingLimit) goto L10;
        int[] r12 = this.stack;
        if (r02 != r12.length) goto L7;
        int r03 = r02 * 2;
        this.stack = Arrays.copyOf(r12, r03);
        this.pathIndices = Arrays.copyOf(this.pathIndices, r03);
        this.pathNames = (String[]) Arrays.copyOf(this.pathNames, r03);
    L7:
        int[] r04 = this.stack;
        int r13 = this.stackSize;
        this.stackSize = r13 + 1;
        r04[r13] = r42;
        return;
    L10:
        throw new MalformedJsonException("Nesting limit " + this.nestingLimit + " reached" + locationString());
    }

    private char readEscapeCharacter() {
        if (this.pos == this.limit) goto L5;
    L9:
        char[] r02 = this.buffer;
        int r12 = this.pos;
        int r42 = r12 + 1;
        this.pos = r42;
        char r03 = r02[r12];
        if (r03 == '\n') goto L72;
        if (r03 != '\"') goto L14;
    L76:
        return r03;
    L14:
        if (r03 == '\'') goto L75;
        if (r03 == '/') goto L76;
        if (r03 == '\\') goto L76;
        if (r03 != 'b') goto L22;
        return '\b';
    L22:
        if (r03 != 'f') goto L24;
        return '\f';
    L24:
        if (r03 != 'n') goto L26;
        return '\n';
    L26:
        if (r03 != 'r') goto L28;
        return '\r';
    L28:
        if (r03 != 't') goto L30;
        return '\t';
    L30:
        if (r03 != 'u') goto L61;
        if ((r12 + 5) > this.limit) goto L34;
    L38:
        int r04 = this.pos;
        int r13 = r04 + 4;
        int r22 = 0;
    L39:
        if (r04 >= r13) goto L58;
        char[] r52 = this.buffer;
        char r6 = r52[r04];
        int r23 = r22 << 4;
        if (r6 < '0') goto L47;
        if (r6 > '9') goto L47;
        int r62 = r6 - '0';
    L45:
        r22 = r62 + r23;
        r04 = r04 + 1;
    L47:
        if (r6 < 'a') goto L51;
        if (r6 > 'f') goto L51;
        r62 = r6 - 'W';
    L51:
        if (r6 < 'A') goto L57;
        if (r6 > 'F') goto L57;
        r62 = r6 - '7';
    L57:
        throw syntaxError("Malformed Unicode escape \\u".concat(new String(r52, this.pos, 4)));
    L58:
        this.pos += 4;
        return (char) r22;
    L34:
        if (fillBuffer(4) == true) goto L38;
        throw syntaxError("Unterminated escape sequence");
    L61:
        throw syntaxError("Invalid escape sequence");
    L75:
        if (this.strictness != Strictness.STRICT) goto L76;
        throw syntaxError("Invalid escaped character \"'\" in strict mode");
    L72:
        if (this.strictness == Strictness.STRICT) goto L80;
        this.lineNumber++;
        this.lineStart = r42;
        goto L75
    L80:
        throw syntaxError("Cannot escape a newline character in strict mode");
    L5:
        if (fillBuffer(1) == true) goto L9;
        throw syntaxError("Unterminated escape sequence");
    }

    private void skipQuotedValue(char r7) {
        char[] r02 = this.buffer;
    L3:
        int r12 = this.pos;
        int r22 = this.limit;
    L5:
        if (r12 >= r22) goto L17;
        int r42 = r12 + 1;
        char r13 = r02[r12];
        if (r13 == r7) goto L8;
        if (r13 == '\\') goto L12;
        if (r13 != '\n') goto L16;
        this.lineNumber++;
        this.lineStart = r42;
    L16:
        r12 = r42;
        goto L5
    L12:
        this.pos = r42;
        readEscapeCharacter();
        r12 = this.pos;
        r22 = this.limit;
        goto L5
    L8:
        this.pos = r42;
        return;
    L17:
        this.pos = r12;
        if (fillBuffer(1) == true) goto L3;
        throw syntaxError("Unterminated string");
    }

    private boolean skipTo(String r7) {
        int r02 = r7.length();
    L3:
        int r32 = 0;
        if ((this.pos + r02) > this.limit) goto L6;
    L9:
        char[] r12 = this.buffer;
        int r22 = this.pos;
        if (r12[r22] != '\n') goto L12;
        this.lineNumber++;
        this.lineStart = r22 + 1;
    L15:
        this.pos++;
    L12:
        if (r32 >= r02) goto L17;
        if (this.buffer[this.pos + r32] != r7.charAt(r32)) goto L15;
        r32 = r32 + 1;
        goto L12
    L17:
        return true;
    L6:
        if (fillBuffer(r02) == true) goto L9;
        return false;
    }

    private void skipToEndOfLine() {
    L3:
        if (this.pos >= this.limit) goto L5;
    L6:
        char[] r02 = this.buffer;
        int r12 = this.pos;
        int r32 = r12 + 1;
        this.pos = r32;
        char r03 = r02[r12];
        if (r03 == '\n') goto L8;
        if (r03 != '\r') goto L3;
        return;
    L8:
        this.lineNumber++;
        this.lineStart = r32;
        return;
    L5:
        if (fillBuffer(1) == true) goto L6;
    }

    private void skipUnquotedValue() {
    L2:
        int r02 = 0;
    L3:
        int r12 = this.pos;
        if ((r12 + r02) >= this.limit) goto L36;
        char r13 = this.buffer[r12 + r02];
        if (r13 == '\t') goto L34;
        if (r13 == '\n') goto L34;
        if (r13 == '\f') goto L34;
        if (r13 == '\r') goto L34;
        if (r13 == ' ') goto L34;
        if (r13 == '#') goto L33;
        if (r13 == ',') goto L34;
        if (r13 == '/') goto L33;
        if (r13 == '=') goto L33;
        if (r13 == '{') goto L34;
        if (r13 == '}') goto L34;
        if (r13 == ':') goto L34;
        if (r13 == ';') goto L33;
        switch(r13) {
            case 91: goto L34;
            case 92: goto L33;
            case 93: goto L34;
            default: goto L32;
        };
    L32:
        r02 = r02 + 1;
    L33:
        checkLenient();
    L34:
        this.pos += r02;
        return;
    L36:
        this.pos = r12 + r02;
        if (fillBuffer(1) == true) goto L2;
    }

    private MalformedJsonException syntaxError(String r32) {
        throw new MalformedJsonException(r32 + locationString() + "\nSee " + TroubleshootingGuide.createUrl("malformed-json"));
    }

    private IllegalStateException unexpectedTokenError(String r52) {
        if (peek() != JsonToken.NULL) goto L5;
        String r02 = "adapter-not-null-safe";
    L6:
        StringBuilder r53 = r.v("Expected ", r52, " but was ");
        r53.append(peek());
        r53.append(locationString());
        r53.append("\nSee ");
        r53.append(TroubleshootingGuide.createUrl(r02));
        return new IllegalStateException(r53.toString());
    L5:
        r02 = "unexpected-json-structure";
        goto L6
    }

    public void beginArray() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 3) goto L10;
        push(1);
        this.pathIndices[this.stackSize - 1] = 0;
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("BEGIN_ARRAY");
    }

    public void beginObject() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 1) goto L10;
        push(3);
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("BEGIN_OBJECT");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    public int doPeek() {
        int[] r02 = this.stack;
        int r12 = this.stackSize;
        int r22 = r02[r12 - 1];
        if (r22 != 1) goto L5;
        r02[r12 - 1] = 2;
    L46:
        int r03 = nextNonWhitespace(true);
        if (r03 == 34) goto L84;
        if (r03 == 39) goto L82;
        if (r03 == 44) goto L75;
        if (r03 == 59) goto L75;
        if (r03 == 91) goto L73;
        if (r03 != 93) goto L55;
        if (r22 != 1) goto L75;
        this.peeked = 4;
        return 4;
    L55:
        if (r03 == 123) goto L68;
        this.pos--;
        int r04 = peekKeyword();
        if (r04 == 0) goto L59;
        return r04;
    L59:
        int r05 = peekNumber();
        if (r05 == 0) goto L63;
        return r05;
    L63:
        if (isLiteral(this.buffer[this.pos]) == false) goto L67;
        checkLenient();
        this.peeked = 10;
        return 10;
    L67:
        throw syntaxError("Expected value");
    L68:
        this.peeked = 1;
        return 1;
    L73:
        this.peeked = 3;
        return 3;
    L75:
        if (r22 == 1) goto L80;
        if (r22 == 2) goto L80;
        throw syntaxError("Unexpected value");
    L80:
        checkLenient();
        this.pos--;
        this.peeked = 7;
        return 7;
    L82:
        checkLenient();
        this.peeked = 8;
        return 8;
    L84:
        this.peeked = 9;
        return 9;
    L5:
        if (r22 != 2) goto L16;
        int r06 = nextNonWhitespace(true);
        if (r06 == 44) goto L46;
        if (r06 == 59) goto L14;
        if (r06 != 93) goto L13;
        this.peeked = 4;
        return 4;
    L13:
        throw syntaxError("Unterminated array");
    L14:
        checkLenient();
        goto L46
    L16:
        if (r22 == 3) goto L88;
        if (r22 == 5) goto L88;
        if (r22 != 4) goto L34;
        r02[r12 - 1] = 5;
        int r07 = nextNonWhitespace(true);
        if (r07 == 58) goto L46;
        if (r07 != 61) goto L32;
        checkLenient();
        if (this.pos >= this.limit) goto L27;
    L28:
        char[] r08 = this.buffer;
        int r13 = this.pos;
        if (r08[r13] != '>') goto L46;
        this.pos = r13 + 1;
        goto L46
    L27:
        if (fillBuffer(1) == false) goto L46;
    L32:
        throw syntaxError("Expected ':'");
    L34:
        if (r22 == 6) goto L36;
        if (r22 == 7) goto L41;
        if (r22 != 8) goto L46;
        throw new IllegalStateException("JsonReader is closed");
    L41:
        if (nextNonWhitespace(false) != (-1)) goto L44;
        this.peeked = 17;
        return 17;
    L44:
        checkLenient();
        this.pos--;
        goto L46
    L36:
        if (this.strictness != Strictness.LENIENT) goto L38;
        consumeNonExecutePrefix();
    L38:
        this.stack[this.stackSize - 1] = 7;
    L88:
        r02[r12 - 1] = 4;
        if (r22 != 5) goto L99;
        int r14 = nextNonWhitespace(true);
        if (r14 == 44) goto L99;
        if (r14 == 59) goto L98;
        if (r14 != 125) goto L97;
        this.peeked = 2;
        return 2;
    L97:
        throw syntaxError("Unterminated object");
    L98:
        checkLenient();
    L99:
        int r15 = nextNonWhitespace(true);
        if (r15 == 34) goto L117;
        if (r15 != 39) goto L103;
        checkLenient();
        this.peeked = 12;
        return 12;
    L103:
        if (r15 == 125) goto L110;
        checkLenient();
        this.pos--;
        if (isLiteral((char) r15) == false) goto L109;
        this.peeked = 14;
        return 14;
    L109:
        throw syntaxError("Expected name");
    L110:
        if (r22 == 5) goto L114;
        this.peeked = 2;
        return 2;
    L114:
        throw syntaxError("Expected name");
    L117:
        this.peeked = 13;
        return 13;
    }

    public void endArray() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 4) goto L10;
        int r03 = this.stackSize;
        this.stackSize = r03 - 1;
        int[] r12 = this.pathIndices;
        int r04 = r03 - 2;
        r12[r04] = r12[r04] + 1;
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("END_ARRAY");
    }

    public void endObject() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 2) goto L10;
        int r03 = this.stackSize;
        int r22 = r03 - 1;
        this.stackSize = r22;
        this.pathNames[r22] = null;
        int[] r23 = this.pathIndices;
        int r04 = r03 - 2;
        r23[r04] = r23[r04] + 1;
        this.peeked = 0;
        return;
    L10:
        throw unexpectedTokenError("END_OBJECT");
    }

    public final int getNestingLimit() {
        return this.nestingLimit;
    }

    public String getPreviousPath() {
        return getPath(true);
    }

    public final Strictness getStrictness() {
        return this.strictness;
    }

    public boolean hasNext() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 2) goto L8;
    L12:
        return false;
    L8:
        if (r02 == 4) goto L12;
        if (r02 == 17) goto L12;
        return true;
    }

    public final boolean isLenient() {
        if (this.strictness != Strictness.LENIENT) goto L5;
        return true;
    L5:
        return false;
    }

    public String locationString() {
        return " at line " + (this.lineNumber + 1) + " column " + ((this.pos - this.lineStart) + 1) + " path " + getPath();
    }

    public boolean nextBoolean() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 5) goto L10;
        this.peeked = 0;
        int[] r03 = this.pathIndices;
        int r12 = this.stackSize - 1;
        r03[r12] = r03[r12] + 1;
        return true;
    L10:
        if (r02 != 6) goto L14;
        this.peeked = 0;
        int[] r04 = this.pathIndices;
        int r13 = this.stackSize - 1;
        r04[r13] = r04[r13] + 1;
        return false;
    L14:
        throw unexpectedTokenError("a boolean");
    }

    public double nextDouble() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != PEEKED_LONG) goto L10;
        this.peeked = 0;
        int[] r03 = this.pathIndices;
        int r12 = this.stackSize - 1;
        r03[r12] = r03[r12] + 1;
        return this.peekedLong;
    L10:
        if (r02 != PEEKED_NUMBER) goto L13;
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    L28:
        this.peeked = 11;
        double r04 = Double.parseDouble(this.peekedString);
        if (this.strictness != Strictness.LENIENT) goto L31;
    L37:
        this.peekedString = null;
        this.peeked = 0;
        int[] r22 = this.pathIndices;
        int r32 = this.stackSize - 1;
        r22[r32] = r22[r32] + 1;
        return r04;
    L31:
        if (Double.isNaN(r04) == true) goto L36;
        if (Double.isInfinite(r04) == false) goto L37;
    L36:
        throw syntaxError("JSON forbids NaN and infinities: " + r04);
    L13:
        if (r02 != 8) goto L15;
    L24:
        if (r02 != 8) goto L26;
        char r05 = '\'';
    L27:
        this.peekedString = nextQuotedValue(r05);
        goto L28
    L26:
        r05 = '\"';
        goto L27
    L15:
        if (r02 == 9) goto L24;
        if (r02 != 10) goto L20;
        this.peekedString = nextUnquotedValue();
        goto L28
    L20:
        if (r02 == 11) goto L28;
        throw unexpectedTokenError("a double");
    }

    public int nextInt() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != PEEKED_LONG) goto L14;
        long r03 = this.peekedLong;
        int r42 = (int) r03;
        if (r03 != r42) goto L12;
        this.peeked = 0;
        int[] r04 = this.pathIndices;
        int r12 = this.stackSize - 1;
        r04[r12] = r04[r12] + 1;
        return r42;
    L12:
        throw new NumberFormatException("Expected an int but was " + this.peekedLong + locationString());
    L14:
        if (r02 != PEEKED_NUMBER) goto L17;
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    L32:
        this.peeked = 11;
        double r05 = Double.parseDouble(this.peekedString);
        int r43 = (int) r05;
        if (r43 != r05) goto L37;
        this.peekedString = null;
        this.peeked = 0;
        int[] r06 = this.pathIndices;
        int r13 = this.stackSize - 1;
        r06[r13] = r06[r13] + 1;
        return r43;
    L37:
        throw new NumberFormatException("Expected an int but was " + this.peekedString + locationString());
    L17:
        if (r02 != 8) goto L19;
    L24:
        if (r02 != 10) goto L26;
        this.peekedString = nextUnquotedValue();
    L39:
        int r07 = Integer.parseInt(this.peekedString);     // Catch: NumberFormatException -> L38
        this.peeked = 0;     // Catch: NumberFormatException -> L38
        int[] r14 = this.pathIndices;     // Catch: NumberFormatException -> L38
        int r44 = this.stackSize - 1;
        r14[r44] = r14[r44] + 1;     // Catch: NumberFormatException -> L38
        return r07;
    L26:
        if (r02 != 8) goto L28;
        char r08 = '\'';
    L29:
        this.peekedString = nextQuotedValue(r08);
        goto L39
    L28:
        r08 = '\"';
        goto L29
    L19:
        if (r02 == 9) goto L24;
        if (r02 == 10) goto L24;
        throw unexpectedTokenError("an int");
    }

    public long nextLong() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != PEEKED_LONG) goto L10;
        this.peeked = 0;
        int[] r03 = this.pathIndices;
        int r12 = this.stackSize - 1;
        r03[r12] = r03[r12] + 1;
        return this.peekedLong;
    L10:
        if (r02 != PEEKED_NUMBER) goto L13;
        this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
    L28:
        this.peeked = 11;
        double r04 = Double.parseDouble(this.peekedString);
        long r32 = (long) r04;
        if (r32 != r04) goto L33;
        this.peekedString = null;
        this.peeked = 0;
        int[] r05 = this.pathIndices;
        int r13 = this.stackSize - 1;
        r05[r13] = r05[r13] + 1;
        return r32;
    L33:
        throw new NumberFormatException("Expected a long but was " + this.peekedString + locationString());
    L13:
        if (r02 != 8) goto L15;
    L20:
        if (r02 != 10) goto L22;
        this.peekedString = nextUnquotedValue();
    L35:
        long r06 = Long.parseLong(this.peekedString);     // Catch: NumberFormatException -> L34
        this.peeked = 0;     // Catch: NumberFormatException -> L34
        int[] r33 = this.pathIndices;     // Catch: NumberFormatException -> L34
        int r42 = this.stackSize - 1;
        r33[r42] = r33[r42] + 1;     // Catch: NumberFormatException -> L34
        return r06;
    L22:
        if (r02 != 8) goto L24;
        char r07 = '\'';
    L25:
        this.peekedString = nextQuotedValue(r07);
        goto L35
    L24:
        r07 = '\"';
        goto L25
    L15:
        if (r02 == 9) goto L20;
        if (r02 == 10) goto L20;
        throw unexpectedTokenError("a long");
    }

    public String nextName() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 14) goto L9;
        String r03 = nextUnquotedValue();
    L14:
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = r03;
        return r03;
    L9:
        if (r02 != 12) goto L12;
        r03 = nextQuotedValue('\'');
        goto L14
    L12:
        if (r02 != 13) goto L17;
        r03 = nextQuotedValue('\"');
        goto L14
    L17:
        throw unexpectedTokenError("a name");
    }

    public void nextNull() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 7) goto L10;
        this.peeked = 0;
        int[] r03 = this.pathIndices;
        int r12 = this.stackSize - 1;
        r03[r12] = r03[r12] + 1;
        return;
    L10:
        throw unexpectedTokenError("null");
    }

    public String nextString() {
        int r02 = this.peeked;
        if (r02 != 0) goto L6;
        r02 = doPeek();
    L6:
        if (r02 != 10) goto L9;
        String r03 = nextUnquotedValue();
    L23:
        this.peeked = 0;
        int[] r12 = this.pathIndices;
        int r22 = this.stackSize - 1;
        r12[r22] = r12[r22] + 1;
        return r03;
    L9:
        if (r02 != 8) goto L12;
        r03 = nextQuotedValue('\'');
        goto L23
    L12:
        if (r02 != 9) goto L15;
        r03 = nextQuotedValue('\"');
        goto L23
    L15:
        if (r02 != 11) goto L18;
        r03 = this.peekedString;
        this.peekedString = null;
        goto L23
    L18:
        if (r02 != PEEKED_LONG) goto L21;
        r03 = Long.toString(this.peekedLong);
        goto L23
    L21:
        if (r02 != PEEKED_NUMBER) goto L26;
        r03 = new String(this.buffer, this.pos, this.peekedNumberLength);
        this.pos += this.peekedNumberLength;
        goto L23
    L26:
        throw unexpectedTokenError("a string");
    }

    public JsonToken peek() {
        int r02 = this.peeked;
        if (r02 != 0) goto L5;
        r02 = doPeek();
    L5:
        switch(r02) {
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L21;
            case 5: goto L19;
            case 6: goto L19;
            case 7: goto L17;
            case 8: goto L15;
            case 9: goto L15;
            case 10: goto L15;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L13;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L11;
            case 17: goto L9;
            default: goto L7;
        };
    L7:
        throw new AssertionError();
    L9:
        return JsonToken.END_DOCUMENT;
    L11:
        return JsonToken.NUMBER;
    L13:
        return JsonToken.NAME;
    L15:
        return JsonToken.STRING;
    L17:
        return JsonToken.NULL;
    L19:
        return JsonToken.BOOLEAN;
    L21:
        return JsonToken.END_ARRAY;
    L23:
        return JsonToken.BEGIN_ARRAY;
    L25:
        return JsonToken.END_OBJECT;
    L27:
        return JsonToken.BEGIN_OBJECT;
    }

    @Deprecated
    public final void setLenient(boolean r12) {
        if (r12 == false) goto L4;
        Strictness r13 = Strictness.LENIENT;
    L5:
        setStrictness(r13);
        return;
    L4:
        r13 = Strictness.LEGACY_STRICT;
        goto L5
    }

    public final void setNestingLimit(int r32) {
        if (r32 < 0) goto L6;
        this.nestingLimit = r32;
        return;
    L6:
        throw new IllegalArgumentException(f.q(r32, "Invalid nesting limit: "));
    }

    public final void setStrictness(Strictness r12) {
        Objects.requireNonNull(r12);
        this.strictness = r12;
    }

    public void skipValue() {
        int r12 = 0;
    L3:
        int r22 = this.peeked;
        if (r22 != 0) goto L7;
        r22 = doPeek();
    L7:
        switch(r22) {
            case 1: goto L30;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L31;
            case 6: goto L31;
            case 7: goto L31;
            case 8: goto L22;
            case 9: goto L21;
            case 10: goto L20;
            case 11: goto L31;
            case 12: goto L17;
            case 13: goto L14;
            case 14: goto L11;
            case 15: goto L31;
            case 16: goto L10;
            case 17: goto L9;
            default: goto L31;
        };
    L10:
        this.pos += this.peekedNumberLength;
        goto L31
    L11:
        skipUnquotedValue();
        if (r12 != 0) goto L31;
        this.pathNames[this.stackSize - 1] = "<skipped>";
        goto L31
    L14:
        skipQuotedValue('\"');
        if (r12 != 0) goto L31;
        this.pathNames[this.stackSize - 1] = "<skipped>";
        goto L31
    L17:
        skipQuotedValue('\'');
        if (r12 != 0) goto L31;
        this.pathNames[this.stackSize - 1] = "<skipped>";
        goto L31
    L20:
        skipUnquotedValue();
        goto L31
    L21:
        skipQuotedValue('\"');
        goto L31
    L22:
        skipQuotedValue('\'');
        goto L31
    L23:
        this.stackSize--;
    L24:
        r12 = r12 - 1;
        goto L31
    L25:
        push(1);
    L26:
        r12 = r12 + 1;
        goto L31
    L27:
        if (r12 != 0) goto L29;
        this.pathNames[this.stackSize - 1] = null;
    L29:
        this.stackSize--;
        goto L24
    L30:
        push(3);
    L31:
        this.peeked = 0;
        if (r12 > 0) goto L3;
        int[] r02 = this.pathIndices;
        int r13 = this.stackSize - 1;
        r02[r13] = r02[r13] + 1;
        return;
    }

    public String toString() {
        return getClass().getSimpleName() + locationString();
    }

    public String getPath() {
        return getPath(false);
    }
}
