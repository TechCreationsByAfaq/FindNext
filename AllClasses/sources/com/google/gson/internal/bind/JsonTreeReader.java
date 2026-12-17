package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class JsonTreeReader extends JsonReader {
    private static final Object SENTINEL_CLOSED = null;
    private static final Reader UNREADABLE_READER = null;
    private int[] pathIndices;
    private String[] pathNames;
    private Object[] stack;
    private int stackSize;

    /* renamed from: com.google.gson.internal.bind.JsonTreeReader$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken = null;

        static {
            int[] r02 = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = r02;
            r02[JsonToken.NAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_ARRAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_OBJECT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_DOCUMENT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        UNREADABLE_READER = new AnonymousClass1();
        SENTINEL_CLOSED = new Object();
    }

    public JsonTreeReader(JsonElement r32) {
        super(UNREADABLE_READER);
        this.stack = new Object[32];
        this.stackSize = 0;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        push(r32);
    }

    private void expect(JsonToken r42) {
        if (peek() != r42) goto L6;
        return;
    L6:
        throw new IllegalStateException("Expected " + r42 + " but was " + peek() + locationString());
    }

    private String getPath(boolean r7) {
        StringBuilder r02 = new StringBuilder("$");
        int r12 = 0;
    L3:
        int r22 = this.stackSize;
        if (r12 >= r22) goto L31;
        Object[] r32 = this.stack;
        Object r42 = r32[r12];
        if ((r42 instanceof JsonArray) == false) goto L21;
        r12 = r12 + 1;
        if (r12 >= r22) goto L29;
        if ((r32[r12] instanceof Iterator) == false) goto L29;
        int r33 = this.pathIndices[r12];
        if (r7 == false) goto L19;
        if (r33 <= 0) goto L19;
        if (r12 != (r22 - 1)) goto L17;
    L18:
        r33 = r33 - 1;
        goto L19
    L17:
        if (r12 == (r22 - 2)) goto L18;
    L19:
        r02.append('[');
        r02.append(r33);
        r02.append(']');
    L29:
        r12 = r12 + 1;
        goto L3
    L21:
        if ((r42 instanceof JsonObject) == false) goto L29;
        r12 = r12 + 1;
        if (r12 >= r22) goto L29;
        if ((r32[r12] instanceof Iterator) == false) goto L29;
        r02.append('.');
        String r23 = this.pathNames[r12];
        if (r23 == null) goto L29;
        r02.append(r23);
        goto L29
    L31:
        return r02.toString();
    }

    private String locationString() {
        return " at path " + getPath();
    }

    private String nextName(boolean r52) {
        expect(JsonToken.NAME);
        Map.Entry r02 = (Map.Entry) ((Iterator) peekStack()).next();
        String r12 = (String) r02.getKey();
        String[] r22 = this.pathNames;
        int r32 = this.stackSize - 1;
        if (r52 == false) goto L5;
        String r53 = "<skipped>";
    L6:
        r22[r32] = r53;
        push(r02.getValue());
        return r12;
    L5:
        r53 = r12;
        goto L6
    }

    private Object peekStack() {
        return this.stack[this.stackSize - 1];
    }

    private Object popStack() {
        Object[] r02 = this.stack;
        int r12 = this.stackSize - 1;
        this.stackSize = r12;
        Object r22 = r02[r12];
        r02[r12] = null;
        return r22;
    }

    private void push(Object r42) {
        int r02 = this.stackSize;
        Object[] r12 = this.stack;
        if (r02 != r12.length) goto L5;
        int r03 = r02 * 2;
        this.stack = Arrays.copyOf(r12, r03);
        this.pathIndices = Arrays.copyOf(this.pathIndices, r03);
        this.pathNames = (String[]) Arrays.copyOf(this.pathNames, r03);
    L5:
        Object[] r04 = this.stack;
        int r13 = this.stackSize;
        this.stackSize = r13 + 1;
        r04[r13] = r42;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() {
        expect(JsonToken.BEGIN_ARRAY);
        push(((JsonArray) peekStack()).iterator());
        this.pathIndices[this.stackSize - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() {
        expect(JsonToken.BEGIN_OBJECT);
        push(((JsonObject) peekStack()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.stack = new Object[]{SENTINEL_CLOSED};
        this.stackSize = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() {
        expect(JsonToken.END_ARRAY);
        popStack();
        popStack();
        int r02 = this.stackSize;
        if (r02 <= 0) goto L6;
        int[] r12 = this.pathIndices;
        int r03 = r02 - 1;
        r12[r03] = r12[r03] + 1;
        return;
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() {
        expect(JsonToken.END_OBJECT);
        this.pathNames[this.stackSize - 1] = null;
        popStack();
        popStack();
        int r02 = this.stackSize;
        if (r02 <= 0) goto L6;
        int[] r12 = this.pathIndices;
        int r03 = r02 - 1;
        r12[r03] = r12[r03] + 1;
        return;
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPreviousPath() {
        return getPath(true);
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() {
        JsonToken r02 = peek();
        if (r02 != JsonToken.END_OBJECT) goto L5;
    L9:
        return false;
    L5:
        if (r02 == JsonToken.END_ARRAY) goto L9;
        if (r02 == JsonToken.END_DOCUMENT) goto L9;
        return true;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() {
        expect(JsonToken.BOOLEAN);
        boolean r02 = ((JsonPrimitive) popStack()).getAsBoolean();
        int r12 = this.stackSize;
        if (r12 <= 0) goto L5;
        int[] r22 = this.pathIndices;
        int r13 = r12 - 1;
        r22[r13] = r22[r13] + 1;
    L5:
        return r02;
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() {
        JsonToken r02 = peek();
        JsonToken r12 = JsonToken.NUMBER;
        if (r02 != r12) goto L5;
    L9:
        double r03 = ((JsonPrimitive) peekStack()).getAsDouble();
        if (isLenient() == false) goto L12;
    L18:
        popStack();
        int r22 = this.stackSize;
        if (r22 <= 0) goto L21;
        int[] r32 = this.pathIndices;
        int r23 = r22 - 1;
        r32[r23] = r32[r23] + 1;
    L21:
        return r03;
    L12:
        if (Double.isNaN(r03) == true) goto L17;
        if (Double.isInfinite(r03) == false) goto L18;
    L17:
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + r03);
    L5:
        if (r02 == JsonToken.STRING) goto L9;
        throw new IllegalStateException("Expected " + r12 + " but was " + r02 + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() {
        JsonToken r02 = peek();
        JsonToken r12 = JsonToken.NUMBER;
        if (r02 != r12) goto L5;
    L9:
        int r03 = ((JsonPrimitive) peekStack()).getAsInt();
        popStack();
        int r13 = this.stackSize;
        if (r13 <= 0) goto L12;
        int[] r22 = this.pathIndices;
        int r14 = r13 - 1;
        r22[r14] = r22[r14] + 1;
    L12:
        return r03;
    L5:
        if (r02 == JsonToken.STRING) goto L9;
        throw new IllegalStateException("Expected " + r12 + " but was " + r02 + locationString());
    }

    public JsonElement nextJsonElement() {
        JsonToken r02 = peek();
        if (r02 == JsonToken.NAME) goto L13;
        if (r02 == JsonToken.END_ARRAY) goto L13;
        if (r02 == JsonToken.END_OBJECT) goto L13;
        if (r02 == JsonToken.END_DOCUMENT) goto L13;
        JsonElement r03 = (JsonElement) peekStack();
        skipValue();
        return r03;
    L13:
        throw new IllegalStateException("Unexpected " + r02 + " when reading a JsonElement.");
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() {
        JsonToken r02 = peek();
        JsonToken r12 = JsonToken.NUMBER;
        if (r02 != r12) goto L5;
    L9:
        long r03 = ((JsonPrimitive) peekStack()).getAsLong();
        popStack();
        int r22 = this.stackSize;
        if (r22 <= 0) goto L12;
        int[] r32 = this.pathIndices;
        int r23 = r22 - 1;
        r32[r23] = r32[r23] + 1;
    L12:
        return r03;
    L5:
        if (r02 == JsonToken.STRING) goto L9;
        throw new IllegalStateException("Expected " + r12 + " but was " + r02 + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() {
        expect(JsonToken.NULL);
        popStack();
        int r02 = this.stackSize;
        if (r02 <= 0) goto L6;
        int[] r12 = this.pathIndices;
        int r03 = r02 - 1;
        r12[r03] = r12[r03] + 1;
        return;
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextString() {
        JsonToken r02 = peek();
        JsonToken r12 = JsonToken.STRING;
        if (r02 != r12) goto L5;
    L9:
        String r03 = ((JsonPrimitive) popStack()).getAsString();
        int r13 = this.stackSize;
        if (r13 <= 0) goto L12;
        int[] r22 = this.pathIndices;
        int r14 = r13 - 1;
        r22[r14] = r22[r14] + 1;
    L12:
        return r03;
    L5:
        if (r02 == JsonToken.NUMBER) goto L9;
        throw new IllegalStateException("Expected " + r12 + " but was " + r02 + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken peek() {
        if (this.stackSize == 0) goto L5;
        Object r02 = peekStack();
        if ((r02 instanceof Iterator) == false) goto L20;
        boolean r12 = this.stack[this.stackSize - 2] instanceof JsonObject;
        Iterator r03 = (Iterator) r02;
        if (r03.hasNext() == false) goto L15;
        if (r12 == true) goto L12;
        push(r03.next());
        return peek();
    L12:
        return JsonToken.NAME;
    L15:
        if (r12 == false) goto L18;
        return JsonToken.END_OBJECT;
    L18:
        return JsonToken.END_ARRAY;
    L20:
        if ((r02 instanceof JsonObject) == false) goto L24;
        return JsonToken.BEGIN_OBJECT;
    L24:
        if ((r02 instanceof JsonArray) == false) goto L28;
        return JsonToken.BEGIN_ARRAY;
    L28:
        if ((r02 instanceof JsonPrimitive) == false) goto L44;
        JsonPrimitive r04 = (JsonPrimitive) r02;
        if (r04.isString() == false) goto L34;
        return JsonToken.STRING;
    L34:
        if (r04.isBoolean() == false) goto L38;
        return JsonToken.BOOLEAN;
    L38:
        if (r04.isNumber() == false) goto L42;
        return JsonToken.NUMBER;
    L42:
        throw new AssertionError();
    L44:
        if ((r02 instanceof JsonNull) == false) goto L48;
        return JsonToken.NULL;
    L48:
        if (r02 != SENTINEL_CLOSED) goto L52;
        throw new IllegalStateException("JsonReader is closed");
    L52:
        throw new MalformedJsonException("Custom JsonElement subclass " + r02.getClass().getName() + " is not supported");
    L5:
        return JsonToken.END_DOCUMENT;
    }

    public void promoteNameToValue() {
        expect(JsonToken.NAME);
        Map.Entry r02 = (Map.Entry) ((Iterator) peekStack()).next();
        push(r02.getValue());
        push(new JsonPrimitive((String) r02.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() {
        JsonToken r02 = peek();
        int r03 = AnonymousClass2.$SwitchMap$com$google$gson$stream$JsonToken[r02.ordinal()];
        if (r03 != 1) goto L5;
        nextName(true);
        return;
    L5:
        if (r03 != 2) goto L7;
        endArray();
        return;
    L7:
        if (r03 != 3) goto L9;
        endObject();
        return;
    L9:
        if (r03 == 4) goto L17;
        popStack();
        int r04 = this.stackSize;
        if (r04 <= 0) goto L18;
        int[] r22 = this.pathIndices;
        int r05 = r04 - 1;
        r22[r05] = r22[r05] + 1;
        return;
    L18:
        return;
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return "JsonTreeReader" + locationString();
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextName() {
        return nextName(false);
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPath() {
        return getPath(false);
    }
}
