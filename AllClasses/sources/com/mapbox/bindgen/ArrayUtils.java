package com.mapbox.bindgen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class ArrayUtils {
    private ArrayUtils() {
    }

    public static List<Boolean> convert(boolean[] r42) {
        ArrayList r02 = new ArrayList(r42.length);
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Boolean.valueOf(r42[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static Object[] convertListToArray(List<Object> r02) {
        return r02.toArray();
    }

    public static List<Byte> convert(byte[] r42) {
        ArrayList r02 = new ArrayList(r42.length);
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Byte.valueOf(r42[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Character> convert(char[] r42) {
        ArrayList r02 = new ArrayList(r42.length);
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Character.valueOf(r42[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Short> convert(short[] r42) {
        ArrayList r02 = new ArrayList(r42.length);
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Short.valueOf(r42[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Integer> convert(int[] r42) {
        ArrayList r02 = new ArrayList(r42.length);
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Integer.valueOf(r42[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Long> convert(long[] r52) {
        ArrayList r02 = new ArrayList(r52.length);
        int r12 = r52.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Long.valueOf(r52[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Float> convert(float[] r42) {
        ArrayList r02 = new ArrayList(r42.length);
        int r12 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Float.valueOf(r42[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Double> convert(double[] r52) {
        ArrayList r02 = new ArrayList(r52.length);
        int r12 = r52.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.add(Double.valueOf(r52[r22]));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static List<Object> convert(Object[] r02) {
        return Arrays.asList(r02);
    }
}
