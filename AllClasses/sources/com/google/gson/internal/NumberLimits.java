package com.google.gson.internal;

import f5.f;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class NumberLimits {
    private static final int MAX_NUMBER_STRING_LENGTH = 10000;

    private NumberLimits() {
    }

    private static void checkNumberStringLength(String r42) {
        if (r42.length() > MAX_NUMBER_STRING_LENGTH) goto L6;
        return;
    L6:
        throw new NumberFormatException("Number string too large: " + r42.substring(0, 30) + "...");
    }

    public static BigDecimal parseBigDecimal(String r52) {
        checkNumberStringLength(r52);
        BigDecimal r02 = new BigDecimal(r52);
        if (Math.abs(r02.scale()) >= 10000) goto L6;
        return r02;
    L6:
        throw new NumberFormatException(f.r("Number has unsupported scale: ", r52));
    }

    public static BigInteger parseBigInteger(String r12) {
        checkNumberStringLength(r12);
        return new BigInteger(r12);
    }
}
