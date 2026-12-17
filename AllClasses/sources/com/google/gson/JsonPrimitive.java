package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes.dex */
public final class JsonPrimitive extends JsonElement {
    private final Object value;

    public JsonPrimitive(Boolean r12) {
        Objects.requireNonNull(r12);
        this.value = r12;
    }

    private static boolean isIntegral(JsonPrimitive r22) {
        Object r23 = r22.value;
        if ((r23 instanceof Number) == false) goto L16;
        Number r24 = (Number) r23;
        if ((r24 instanceof BigInteger) == false) goto L7;
    L14:
        return true;
    L7:
        if ((r24 instanceof Long) == true) goto L14;
        if ((r24 instanceof Integer) == true) goto L14;
        if ((r24 instanceof Short) == true) goto L14;
        if ((r24 instanceof Byte) == true) goto L14;
        return false;
    L16:
        return false;
    }

    @Override // com.google.gson.JsonElement
    public JsonPrimitive deepCopy() {
        return this;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L56:
        return false;
    L8:
        if (JsonPrimitive.class != r7.getClass()) goto L56;
        JsonPrimitive r72 = (JsonPrimitive) r7;
        if (this.value != null) goto L18;
        if (r72.value != null) goto L16;
        return true;
    L16:
        return false;
    L18:
        if (isIntegral(this) == true) goto L20;
    L32:
        Object r22 = this.value;
        if ((r22 instanceof Number) == false) goto L55;
        Object r32 = r72.value;
        if ((r32 instanceof Number) == false) goto L55;
        if ((r22 instanceof BigDecimal) == true) goto L39;
    L45:
        double r23 = getAsDouble();
        double r42 = r72.getAsDouble();
        if (r23 != r42) goto L48;
        return true;
    L48:
        if (Double.isNaN(r23) == false) goto L53;
        if (Double.isNaN(r42) == false) goto L53;
        return true;
    L53:
        return false;
    L39:
        if ((r32 instanceof BigDecimal) == false) goto L45;
        if (getAsBigDecimal().compareTo(r72.getAsBigDecimal()) != 0) goto L44;
        return true;
    L44:
        return false;
    L55:
        return r22.equals(r72.value);
    L20:
        if (isIntegral(r72) == false) goto L32;
        if ((this.value instanceof BigInteger) == true) goto L31;
        if ((r72.value instanceof BigInteger) == true) goto L31;
        if (getAsNumber().longValue() != r72.getAsNumber().longValue()) goto L58;
        return true;
    L58:
        return false;
    L31:
        return getAsBigInteger().equals(r72.getAsBigInteger());
    }

    @Override // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
        Object r02 = this.value;
        if ((r02 instanceof BigDecimal) == false) goto L6;
        return (BigDecimal) r02;
    L6:
        return NumberLimits.parseBigDecimal(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
        Object r02 = this.value;
        if ((r02 instanceof BigInteger) == false) goto L6;
        return (BigInteger) r02;
    L6:
        if (isIntegral(this) == false) goto L9;
        return BigInteger.valueOf(getAsNumber().longValue());
    L9:
        return NumberLimits.parseBigInteger(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        if (isBoolean() == false) goto L7;
        return ((Boolean) this.value).booleanValue();
    L7:
        return Boolean.parseBoolean(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        if (isNumber() == false) goto L6;
        return getAsNumber().byteValue();
    L6:
        return Byte.parseByte(getAsString());
    }

    @Override // com.google.gson.JsonElement
    @Deprecated
    public char getAsCharacter() {
        String r02 = getAsString();
        if (r02.isEmpty() == true) goto L7;
        return r02.charAt(0);
    L7:
        throw new UnsupportedOperationException("String value is empty");
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        if (isNumber() == false) goto L6;
        return getAsNumber().doubleValue();
    L6:
        return Double.parseDouble(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        if (isNumber() == false) goto L6;
        return getAsNumber().floatValue();
    L6:
        return Float.parseFloat(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        if (isNumber() == false) goto L6;
        return getAsNumber().intValue();
    L6:
        return Integer.parseInt(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        if (isNumber() == false) goto L6;
        return getAsNumber().longValue();
    L6:
        return Long.parseLong(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public Number getAsNumber() {
        Object r02 = this.value;
        if ((r02 instanceof Number) == false) goto L7;
        return (Number) r02;
    L7:
        if ((r02 instanceof String) == false) goto L11;
        return new LazilyParsedNumber((String) r02);
    L11:
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        if (isNumber() == false) goto L6;
        return getAsNumber().shortValue();
    L6:
        return Short.parseShort(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public String getAsString() {
        Object r02 = this.value;
        if ((r02 instanceof String) == false) goto L7;
        return (String) r02;
    L7:
        if (isNumber() == false) goto L11;
        return getAsNumber().toString();
    L11:
        if (isBoolean() == false) goto L15;
        return ((Boolean) this.value).toString();
    L15:
        throw new AssertionError("Unexpected value type: " + this.value.getClass());
    }

    public int hashCode() {
        if (this.value != null) goto L7;
        return 31;
    L7:
        if (isIntegral(this) == false) goto L11;
        long r22 = getAsNumber().longValue();
    L10:
        return (int) ((r22 >>> 32) ^ r22);
    L11:
        Object r02 = this.value;
        if ((r02 instanceof Number) == false) goto L15;
        r22 = Double.doubleToLongBits(getAsNumber().doubleValue());
        goto L10
    L15:
        return r02.hashCode();
    }

    public boolean isBoolean() {
        return this.value instanceof Boolean;
    }

    public boolean isNumber() {
        return this.value instanceof Number;
    }

    public boolean isString() {
        return this.value instanceof String;
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return deepCopy();
    }

    public JsonPrimitive(Number r12) {
        Objects.requireNonNull(r12);
        this.value = r12;
    }

    public JsonPrimitive(String r12) {
        Objects.requireNonNull(r12);
        this.value = r12;
    }

    public JsonPrimitive(Character r12) {
        Objects.requireNonNull(r12);
        this.value = r12.toString();
    }
}
