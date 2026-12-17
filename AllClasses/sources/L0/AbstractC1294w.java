package l0;

import android.graphics.ColorSpace;

/* renamed from: l0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1294w {
    public static /* bridge */ /* synthetic */ ColorSpace.Named A() {
        return ColorSpace.Named.BT2020;
    }

    public static /* bridge */ /* synthetic */ double B(ColorSpace.Rgb.TransferParameters r22) {
        return r22.e;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named C() {
        return ColorSpace.Named.BT709;
    }

    public static /* bridge */ /* synthetic */ double D(ColorSpace.Rgb.TransferParameters r22) {
        return r22.f;
    }

    public static /* bridge */ /* synthetic */ double a(ColorSpace.Rgb.TransferParameters r22) {
        return r22.g;
    }

    public static /* bridge */ /* synthetic */ float b(ColorSpace r12) {
        return r12.getMinValue(0);
    }

    public static /* bridge */ /* synthetic */ int c(ColorSpace.Named r02) {
        return r02.ordinal();
    }

    public static /* bridge */ /* synthetic */ int d(ColorSpace.Rgb r02) {
        return r02.getId();
    }

    public static /* bridge */ /* synthetic */ int e(ColorSpace r02) {
        return r02.getId();
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named f() {
        return ColorSpace.Named.ACES;
    }

    public static /* synthetic */ ColorSpace.Rgb.TransferParameters g(double r16, double r18, double r20, double r22, double r24, double r26, double r28) {
        return new ColorSpace.Rgb.TransferParameters(r16, r18, r20, r22, r24, r26, r28);
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Rgb.TransferParameters h(ColorSpace.Rgb r02) {
        return r02.getTransferParameters();
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Rgb i(Object r02) {
        return (ColorSpace.Rgb) r02;
    }

    public static /* synthetic */ ColorSpace.Rgb j(String r12, float[] r22, float[] r32, ColorSpace.Rgb.TransferParameters r42) {
        return new ColorSpace.Rgb(r12, r22, r32, r42);
    }

    public static /* synthetic */ ColorSpace.Rgb k(String r9, float[] r10, float[] r11, y r12, y r13, float r14, float r15) {
        return new ColorSpace.Rgb(r9, r10, r11, r12, r13, r14, r15);
    }

    public static /* bridge */ /* synthetic */ ColorSpace l(ColorSpace.Named r02) {
        return ColorSpace.get(r02);
    }

    public static /* bridge */ /* synthetic */ ColorSpace m(Object r02) {
        return (ColorSpace) r02;
    }

    public static /* bridge */ /* synthetic */ String n(ColorSpace.Rgb r02) {
        return r02.getName();
    }

    public static /* bridge */ /* synthetic */ boolean o(Object r02) {
        return r02 instanceof ColorSpace.Rgb;
    }

    public static /* bridge */ /* synthetic */ float[] p(ColorSpace.Rgb r02) {
        return r02.getWhitePoint();
    }

    public static /* bridge */ /* synthetic */ double q(ColorSpace.Rgb.TransferParameters r22) {
        return r22.a;
    }

    public static /* bridge */ /* synthetic */ float r(ColorSpace r12) {
        return r12.getMaxValue(0);
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named s() {
        return ColorSpace.Named.SMPTE_C;
    }

    public static /* bridge */ /* synthetic */ float[] t(ColorSpace.Rgb r02) {
        return r02.getPrimaries();
    }

    public static /* bridge */ /* synthetic */ double u(ColorSpace.Rgb.TransferParameters r22) {
        return r22.b;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named v() {
        return ColorSpace.Named.ACESCG;
    }

    public static /* bridge */ /* synthetic */ float[] w(ColorSpace.Rgb r02) {
        return r02.getTransform();
    }

    public static /* bridge */ /* synthetic */ double x(ColorSpace.Rgb.TransferParameters r22) {
        return r22.c;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named y() {
        return ColorSpace.Named.ADOBE_RGB;
    }

    public static /* bridge */ /* synthetic */ double z(ColorSpace.Rgb.TransferParameters r22) {
        return r22.d;
    }
}
