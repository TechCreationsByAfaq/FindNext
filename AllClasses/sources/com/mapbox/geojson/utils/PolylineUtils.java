package com.mapbox.geojson.utils;

import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PolylineUtils {
    private static final boolean SIMPLIFY_DEFAULT_HIGHEST_QUALITY = false;
    private static final double SIMPLIFY_DEFAULT_TOLERANCE = 1.0d;

    private PolylineUtils() {
    }

    public static List<Point> decode(String r14, int r15) {
        int r02 = r14.length();
        double r12 = Math.pow(10.0d, r15);
        ArrayList r152 = new ArrayList((r02 + 1) / 2);
        int r42 = 0;
        int r52 = 0;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r42 >= r02) goto L22;
        int r8 = 1;
        int r10 = 0;
        int r9 = 1;
    L5:
        int r11 = r42 + 1;
        int r43 = r14.charAt(r42) - '@';
        r9 = r9 + (r43 << r10);
        r10 = r10 + 5;
        if (r43 < 31) goto L8;
        r42 = r11;
        goto L5
    L8:
        if ((r9 & 1) == 0) goto L10;
        int r44 = ~(r9 >> 1);
    L11:
        int r45 = r44 + r6;
        int r62 = 0;
    L12:
        int r92 = r11 + 1;
        int r102 = r14.charAt(r11) - '@';
        r8 = r8 + (r102 << r62);
        r62 = r62 + 5;
        if (r102 < 31) goto L15;
        r11 = r92;
        goto L12
    L15:
        if ((r8 & 1) == 0) goto L17;
        int r63 = ~(r8 >> 1);
    L18:
        r7 = r7 + r63;
        r152.add(Point.fromLngLat(r7 / r12, r45 / r12));
        r52 = r52 + 1;
        r6 = r45;
        r42 = r92;
        goto L3
    L17:
        r63 = r8 >> 1;
        goto L18
    L10:
        r44 = r9 >> 1;
        goto L11
    L22:
        return r152.subList(0, r52);
    }

    public static String encode(List<Point> r11, int r12) {
        StringBuilder r02 = new StringBuilder();
        double r13 = Math.pow(10.0d, r12);
        Iterator<Point> r112 = r11.iterator();
        long r32 = 0;
        long r52 = 0;
    L4:
        if (r112.hasNext() == false) goto L7;
        Point r122 = r112.next();
        long r7 = Math.round(r122.latitude() * r13);
        long r9 = Math.round(r122.longitude() * r13);
        encode(r7 - r32, r02);
        encode(r9 - r52, r02);
        r32 = r7;
        r52 = r9;
        goto L4
    L7:
        return r02.toString();
    }

    private static double getSqDist(Point r42, Point r52) {
        double r02 = r42.longitude() - r52.longitude();
        double r22 = r42.latitude() - r52.latitude();
        double r23 = r22 * r22;
        return r23 + (r02 * r02);
    }

    private static double getSqSegDist(Point r16, Point r17, Point r18) {
        double r02 = r17.longitude();
        double r22 = r17.latitude();
        double r42 = r18.longitude() - r02;
        double r6 = r18.latitude() - r22;
        if (r42 == 0.0d) goto L5;
    L6:
        double r10 = (r16.longitude() - r02) * r42;
        double r14 = r6 * r6;
        double r12 = (((r16.latitude() - r22) * r6) + r10) / (r14 + (r42 * r42));
        if (r12 <= SIMPLIFY_DEFAULT_TOLERANCE) goto L10;
        r02 = r18.longitude();
        r22 = r18.latitude();
    L12:
        double r43 = r16.longitude() - r02;
        double r03 = r16.latitude() - r22;
        double r04 = r03 * r03;
        return r04 + (r43 * r43);
    L10:
        if (r12 <= 0.0d) goto L12;
        r02 = r02 + (r42 * r12);
        r22 = r22 + (r6 * r12);
        goto L12
    L5:
        if (r6 == 0.0d) goto L12;
        goto L6
    }

    @Deprecated
    public static List<Point> simplify(List<Point> r32) {
        return simplify(r32, SIMPLIFY_DEFAULT_TOLERANCE, false);
    }

    private static List<Point> simplifyDouglasPeucker(List<Point> r8, double r9) {
        int r02 = r8.size() - 1;
        ArrayList r7 = new ArrayList();
        r7.add(r8.get(0));
        r7.addAll(simplifyDpStep(r8, 0, r02, r9, r7));
        r7.add(r8.get(r02));
        return r7;
    }

    private static List<Point> simplifyDpStep(List<Point> r10, int r11, int r12, double r13, List<Point> r15) {
        ArrayList r02 = new ArrayList();
        int r14 = r11 + 1;
        int r8 = 0;
        double r22 = r13;
    L3:
        if (r14 >= r12) goto L9;
        double r42 = getSqSegDist(r10.get(r14), r10.get(r11), r10.get(r12));
        if (r42 <= r22) goto L7;
        r8 = r14;
        r22 = r42;
    L7:
        r14 = r14 + 1;
        goto L3
    L9:
        if (r22 > r13) goto L11;
    L16:
        return r02;
    L11:
        if ((r8 - r11) <= 1) goto L13;
        r02.addAll(simplifyDpStep(r10, r11, r8, r13, r15));
    L13:
        r02.add(r10.get(r8));
        if ((r12 - r8) <= 1) goto L16;
        r02.addAll(simplifyDpStep(r10, r8, r12, r13, r15));
        goto L16
    }

    private static List<Point> simplifyRadialDist(List<Point> r7, double r8) {
        Point r02 = r7.get(0);
        ArrayList r12 = new ArrayList();
        r12.add(r02);
        int r22 = r7.size();
        Point r32 = null;
        int r42 = 1;
    L3:
        if (r42 >= r22) goto L9;
        r32 = r7.get(r42);
        if (getSqDist(r32, r02) <= r8) goto L7;
        r12.add(r32);
        r02 = r32;
    L7:
        r42 = r42 + 1;
        goto L3
    L9:
        if (r02.equals(r32) == true) goto L11;
        r12.add(r32);
    L11:
        return r12;
    }

    @Deprecated
    public static List<Point> simplify(List<Point> r12, double r22) {
        return simplify(r12, r22, false);
    }

    @Deprecated
    public static List<Point> simplify(List<Point> r22, boolean r32) {
        return simplify(r22, SIMPLIFY_DEFAULT_TOLERANCE, r32);
    }

    @Deprecated
    public static List<Point> simplify(List<Point> r22, double r32, boolean r52) {
        if (r22.size() > 2) goto L5;
        return r22;
    L5:
        double r33 = r32 * r32;
        if (r52 == true) goto L10;
        r22 = simplifyRadialDist(r22, r33);
    L10:
        return simplifyDouglasPeucker(r22, r33);
    }

    private static void encode(long r7, StringBuilder r9) {
        long r72 = r7 << 1;
        if (r7 >= 0) goto L6;
        r72 = ~r72;
    L6:
        if (r72 < 32) goto L8;
        r9.append(Character.toChars((int) ((32 | (31 & r72)) + 63)));
        r72 = r72 >> 5;
        goto L6
    L8:
        r9.append(Character.toChars((int) (r72 + 63)));
    }
}
