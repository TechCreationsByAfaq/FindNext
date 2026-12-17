package com.google.gson;

import com.google.gson.internal.NonNullElementWrapperList;
import f5.f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {
    private final ArrayList<JsonElement> elements;

    public JsonArray() {
        this.elements = new ArrayList();
    }

    private JsonElement getAsSingleElement() {
        int r02 = this.elements.size();
        if (r02 != 1) goto L7;
        return this.elements.get(0);
    L7:
        throw new IllegalStateException(f.q(r02, "Array must have size 1, but has size "));
    }

    public void add(Boolean r32) {
        ArrayList<JsonElement> r02 = this.elements;
        if (r32 != null) goto L5;
        JsonElement r33 = JsonNull.INSTANCE;
    L6:
        r02.add(r33);
        return;
    L5:
        r33 = new JsonPrimitive(r32);
        goto L6
    }

    public void addAll(JsonArray r22) {
        this.elements.addAll(r22.elements);
    }

    public List<JsonElement> asList() {
        return new NonNullElementWrapperList(this.elements);
    }

    public boolean contains(JsonElement r22) {
        return this.elements.contains(r22);
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return deepCopy();
    }

    public boolean equals(Object r22) {
        if (r22 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r22 instanceof JsonArray) == true) goto L6;
    L8:
        return false;
    L6:
        if (((JsonArray) r22).elements.equals(this.elements) == false) goto L8;
        goto L8
    }

    public JsonElement get(int r22) {
        return this.elements.get(r22);
    }

    @Override // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
        return getAsSingleElement().getAsBigDecimal();
    }

    @Override // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
        return getAsSingleElement().getAsBigInteger();
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        return getAsSingleElement().getAsBoolean();
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        return getAsSingleElement().getAsByte();
    }

    @Override // com.google.gson.JsonElement
    @Deprecated
    public char getAsCharacter() {
        return getAsSingleElement().getAsCharacter();
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        return getAsSingleElement().getAsDouble();
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        return getAsSingleElement().getAsFloat();
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        return getAsSingleElement().getAsInt();
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        return getAsSingleElement().getAsLong();
    }

    @Override // com.google.gson.JsonElement
    public Number getAsNumber() {
        return getAsSingleElement().getAsNumber();
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        return getAsSingleElement().getAsShort();
    }

    @Override // com.google.gson.JsonElement
    public String getAsString() {
        return getAsSingleElement().getAsString();
    }

    public int hashCode() {
        return this.elements.hashCode();
    }

    public boolean isEmpty() {
        return this.elements.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.elements.iterator();
    }

    public boolean remove(JsonElement r22) {
        return this.elements.remove(r22);
    }

    public JsonElement set(int r22, JsonElement r32) {
        ArrayList<JsonElement> r02 = this.elements;
        if (r32 != null) goto L6;
        r32 = JsonNull.INSTANCE;
    L6:
        return r02.set(r22, r32);
    }

    public int size() {
        return this.elements.size();
    }

    public void add(Character r32) {
        ArrayList<JsonElement> r02 = this.elements;
        if (r32 != null) goto L5;
        JsonElement r33 = JsonNull.INSTANCE;
    L6:
        r02.add(r33);
        return;
    L5:
        r33 = new JsonPrimitive(r32);
        goto L6
    }

    @Override // com.google.gson.JsonElement
    public JsonArray deepCopy() {
        if (this.elements.isEmpty() == true) goto L10;
        JsonArray r02 = new JsonArray(this.elements.size());
        Iterator<JsonElement> r12 = this.elements.iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        r02.add(r12.next().deepCopy());
        goto L6
    L8:
        return r02;
    L10:
        return new JsonArray();
    }

    public JsonElement remove(int r22) {
        return this.elements.remove(r22);
    }

    public JsonArray(int r22) {
        this.elements = new ArrayList(r22);
    }

    public void add(Number r32) {
        ArrayList<JsonElement> r02 = this.elements;
        if (r32 != null) goto L5;
        JsonElement r33 = JsonNull.INSTANCE;
    L6:
        r02.add(r33);
        return;
    L5:
        r33 = new JsonPrimitive(r32);
        goto L6
    }

    public void add(String r32) {
        ArrayList<JsonElement> r02 = this.elements;
        if (r32 != null) goto L5;
        JsonElement r33 = JsonNull.INSTANCE;
    L6:
        r02.add(r33);
        return;
    L5:
        r33 = new JsonPrimitive(r32);
        goto L6
    }

    public void add(JsonElement r22) {
        if (r22 != null) goto L4;
        r22 = JsonNull.INSTANCE;
    L4:
        this.elements.add(r22);
    }
}
