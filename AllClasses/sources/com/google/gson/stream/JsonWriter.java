package com.google.gson.stream;

import com.google.gson.FormattingStyle;
import com.google.gson.Strictness;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class JsonWriter implements Closeable, Flushable {
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS = null;
    private static final String[] REPLACEMENT_CHARS = null;
    private static final Pattern VALID_JSON_NUMBER_PATTERN = null;
    private String deferredName;
    private String formattedColon;
    private String formattedComma;
    private FormattingStyle formattingStyle;
    private boolean htmlSafe;
    private final Writer out;
    private boolean serializeNulls;
    private int[] stack;
    private int stackSize;
    private Strictness strictness;
    private boolean usesEmptyNewlineAndIndent;

    static {
        VALID_JSON_NUMBER_PATTERN = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
        REPLACEMENT_CHARS = new String[128];
        int r22 = 0;
    L4:
        if (r22 > 31) goto L6;
        REPLACEMENT_CHARS[r22] = String.format("\\u%04x", new Object[]{Integer.valueOf(r22)});
        r22 = r22 + 1;
        goto L4
    L6:
        String[] r02 = REPLACEMENT_CHARS;
        r02[34] = "\\\"";
        r02[92] = "\\\\";
        r02[9] = "\\t";
        r02[8] = "\\b";
        r02[10] = "\\n";
        r02[13] = "\\r";
        r02[12] = "\\f";
        String[] r03 = (String[]) r02.clone();
        HTML_SAFE_REPLACEMENT_CHARS = r03;
        r03[60] = "\\u003c";
        r03[62] = "\\u003e";
        r03[38] = "\\u0026";
        r03[61] = "\\u003d";
        r03[39] = "\\u0027";
    }

    public JsonWriter(Writer r22) {
        this.stack = new int[32];
        this.stackSize = 0;
        push(6);
        this.strictness = Strictness.LEGACY_STRICT;
        this.serializeNulls = true;
        Objects.requireNonNull(r22, "out == null");
        this.out = r22;
        setFormattingStyle(FormattingStyle.COMPACT);
    }

    private static boolean alwaysCreatesValidJsonNumber(Class<? extends Number> r12) {
        if (r12 != Integer.class) goto L5;
    L20:
        return true;
    L5:
        if (r12 == Long.class) goto L20;
        if (r12 == Byte.class) goto L20;
        if (r12 == Short.class) goto L20;
        if (r12 == BigDecimal.class) goto L20;
        if (r12 == BigInteger.class) goto L20;
        if (r12 == AtomicInteger.class) goto L20;
        if (r12 == AtomicLong.class) goto L20;
        return false;
    }

    private void beforeName() {
        int r02 = peek();
        if (r02 != 5) goto L6;
        this.out.write(this.formattedComma);
    L7:
        newline();
        replaceTop(4);
        return;
    L6:
        if (r02 == 3) goto L7;
        throw new IllegalStateException("Nesting problem.");
    }

    private void beforeValue() {
        int r02 = peek();
        if (r02 == 1) goto L20;
        if (r02 != 2) goto L6;
        this.out.append(this.formattedComma);
        newline();
        return;
    L6:
        if (r02 != 4) goto L8;
        this.out.append(this.formattedColon);
        replaceTop(5);
        return;
    L8:
        if (r02 == 6) goto L17;
        if (r02 != 7) goto L16;
        if (this.strictness == Strictness.LENIENT) goto L17;
        throw new IllegalStateException("JSON must have only one top-level value.");
    L16:
        throw new IllegalStateException("Nesting problem.");
    L17:
        replaceTop(7);
        return;
    L20:
        replaceTop(2);
        newline();
    }

    private JsonWriter closeScope(int r22, int r32, char r42) {
        int r02 = peek();
        if (r02 == r32) goto L9;
        if (r02 == r22) goto L9;
        throw new IllegalStateException("Nesting problem.");
    L9:
        if (this.deferredName != null) goto L16;
        this.stackSize--;
        if (r02 != r32) goto L13;
        newline();
    L13:
        this.out.write(r42);
        return this;
    L16:
        throw new IllegalStateException("Dangling name: " + this.deferredName);
    }

    private void newline() {
        if (this.usesEmptyNewlineAndIndent == false) goto L5;
        return;
    L5:
        this.out.write(this.formattingStyle.getNewline());
        int r02 = this.stackSize;
        int r12 = 1;
    L6:
        if (r12 >= r02) goto L8;
        this.out.write(this.formattingStyle.getIndent());
        r12 = r12 + 1;
        goto L6
    }

    private JsonWriter openScope(int r12, char r22) {
        beforeValue();
        push(r12);
        this.out.write(r22);
        return this;
    }

    private int peek() {
        int r02 = this.stackSize;
        if (r02 == 0) goto L7;
        return this.stack[r02 - 1];
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void push(int r42) {
        int r02 = this.stackSize;
        int[] r12 = this.stack;
        if (r02 != r12.length) goto L5;
        this.stack = Arrays.copyOf(r12, r02 * 2);
    L5:
        int[] r03 = this.stack;
        int r13 = this.stackSize;
        this.stackSize = r13 + 1;
        r03[r13] = r42;
    }

    private void replaceTop(int r32) {
        this.stack[this.stackSize - 1] = r32;
    }

    private void string(String r9) {
        if (this.htmlSafe == false) goto L5;
        String[] r02 = HTML_SAFE_REPLACEMENT_CHARS;
    L6:
        this.out.write(34);
        int r12 = r9.length();
        int r32 = 0;
        int r42 = 0;
    L7:
        if (r32 >= r12) goto L23;
        char r52 = r9.charAt(r32);
        if (r52 >= 128) goto L14;
        String r53 = r02[r52];
        if (r53 == null) goto L22;
    L19:
        if (r42 >= r32) goto L21;
        this.out.write(r9, r42, r32 - r42);
    L21:
        this.out.write(r53);
        r42 = r32 + 1;
    L22:
        r32 = r32 + 1;
        goto L7
    L14:
        if (r52 != 8232) goto L17;
        r53 = "\\u2028";
        goto L19
    L17:
        if (r52 != 8233) goto L22;
        r53 = "\\u2029";
        goto L19
    L23:
        if (r42 >= r12) goto L25;
        this.out.write(r9, r42, r12 - r42);
    L25:
        this.out.write(34);
        return;
    L5:
        r02 = REPLACEMENT_CHARS;
        goto L6
    }

    private void writeDeferredName() {
        if (this.deferredName == null) goto L6;
        beforeName();
        string(this.deferredName);
        this.deferredName = null;
        return;
    }

    public JsonWriter beginArray() {
        writeDeferredName();
        return openScope(1, '[');
    }

    public JsonWriter beginObject() {
        writeDeferredName();
        return openScope(3, '{');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.out.close();
        int r02 = this.stackSize;
        if (r02 > 1) goto L10;
        if (r02 == 1) goto L6;
    L7:
        this.stackSize = 0;
        return;
    L6:
        if (this.stack[r02 - 1] == 7) goto L7;
    L10:
        throw new IOException("Incomplete document");
    }

    public JsonWriter endArray() {
        return closeScope(1, 2, ']');
    }

    public JsonWriter endObject() {
        return closeScope(3, 5, '}');
    }

    public void flush() {
        if (this.stackSize == 0) goto L7;
        this.out.flush();
        return;
    L7:
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final FormattingStyle getFormattingStyle() {
        return this.formattingStyle;
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final Strictness getStrictness() {
        return this.strictness;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        if (this.strictness != Strictness.LENIENT) goto L5;
        return true;
    L5:
        return false;
    }

    public JsonWriter jsonValue(String r22) {
        if (r22 == null) goto L4;
        writeDeferredName();
        beforeValue();
        this.out.append(r22);
        return this;
    L4:
        return nullValue();
    }

    public JsonWriter name(String r32) {
        Objects.requireNonNull(r32, "name == null");
        if (this.deferredName != null) goto L14;
        int r02 = peek();
        if (r02 != 3) goto L7;
    L11:
        this.deferredName = r32;
        return this;
    L7:
        if (r02 == 5) goto L11;
        throw new IllegalStateException("Please begin an object before writing a name.");
    L14:
        throw new IllegalStateException("Already wrote a name, expecting a value.");
    }

    public JsonWriter nullValue() {
        if (this.deferredName != null) goto L5;
    L9:
        beforeValue();
        this.out.write("null");
        return this;
    L5:
        if (this.serializeNulls == false) goto L7;
        writeDeferredName();
        goto L9
    L7:
        this.deferredName = null;
        return this;
    }

    public final void setFormattingStyle(FormattingStyle r22) {
        Objects.requireNonNull(r22);
        this.formattingStyle = r22;
        this.formattedComma = ",";
        if (r22.usesSpaceAfterSeparators() == false) goto L7;
        this.formattedColon = ": ";
        if (this.formattingStyle.getNewline().isEmpty() == false) goto L9;
        this.formattedComma = ", ";
    L9:
        if (this.formattingStyle.getNewline().isEmpty() == true) goto L11;
    L13:
        boolean r23 = false;
    L14:
        this.usesEmptyNewlineAndIndent = r23;
        return;
    L11:
        if (this.formattingStyle.getIndent().isEmpty() == false) goto L13;
        r23 = true;
        goto L14
    L7:
        this.formattedColon = ":";
        goto L9
    }

    public final void setHtmlSafe(boolean r12) {
        this.htmlSafe = r12;
    }

    public final void setIndent(String r22) {
        if (r22.isEmpty() == false) goto L5;
        setFormattingStyle(FormattingStyle.COMPACT);
        return;
    L5:
        setFormattingStyle(FormattingStyle.PRETTY.withIndent(r22));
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

    public final void setSerializeNulls(boolean r12) {
        this.serializeNulls = r12;
    }

    public final void setStrictness(Strictness r12) {
        Objects.requireNonNull(r12);
        this.strictness = r12;
    }

    public JsonWriter value(String r12) {
        if (r12 == null) goto L4;
        writeDeferredName();
        beforeValue();
        string(r12);
        return this;
    L4:
        return nullValue();
    }

    public JsonWriter value(boolean r22) {
        writeDeferredName();
        beforeValue();
        Writer r02 = this.out;
        if (r22 == false) goto L5;
        String r23 = "true";
    L6:
        r02.write(r23);
        return this;
    L5:
        r23 = "false";
        goto L6
    }

    public JsonWriter value(Boolean r22) {
        if (r22 == null) goto L4;
        writeDeferredName();
        beforeValue();
        Writer r02 = this.out;
        if (r22.booleanValue() == false) goto L8;
        String r23 = "true";
    L9:
        r02.write(r23);
        return this;
    L8:
        r23 = "false";
        goto L9
    L4:
        return nullValue();
    }

    public JsonWriter value(float r42) {
        writeDeferredName();
        if (this.strictness != Strictness.LENIENT) goto L5;
    L11:
        beforeValue();
        this.out.append(Float.toString(r42));
        return this;
    L5:
        if (Float.isNaN(r42) == true) goto L10;
        if (Float.isInfinite(r42) == false) goto L11;
    L10:
        throw new IllegalArgumentException("Numeric values must be finite, but was " + r42);
    }

    public JsonWriter value(double r42) {
        writeDeferredName();
        if (this.strictness != Strictness.LENIENT) goto L5;
    L11:
        beforeValue();
        this.out.append(Double.toString(r42));
        return this;
    L5:
        if (Double.isNaN(r42) == true) goto L10;
        if (Double.isInfinite(r42) == false) goto L11;
    L10:
        throw new IllegalArgumentException("Numeric values must be finite, but was " + r42);
    }

    public JsonWriter value(long r22) {
        writeDeferredName();
        beforeValue();
        this.out.write(Long.toString(r22));
        return this;
    }

    public JsonWriter value(Number r52) {
        if (r52 == null) goto L4;
        writeDeferredName();
        String r02 = r52.toString();
        Class<?> r53 = r52.getClass();
        if (alwaysCreatesValidJsonNumber(r53) == false) goto L8;
    L28:
        beforeValue();
        this.out.append(r02);
        return this;
    L8:
        if (r02.equals("-Infinity") == true) goto L24;
        if (r02.equals("Infinity") == true) goto L24;
        if (r02.equals("NaN") == true) goto L24;
        if (r53 == Float.class) goto L28;
        if (r53 == Double.class) goto L28;
        if (VALID_JSON_NUMBER_PATTERN.matcher(r02).matches() == true) goto L28;
        throw new IllegalArgumentException("String created by " + r53 + " is not a valid JSON number: " + r02);
    L24:
        if (this.strictness == Strictness.LENIENT) goto L28;
        throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(r02));
    L4:
        return nullValue();
    }
}
