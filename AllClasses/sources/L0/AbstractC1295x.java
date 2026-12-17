package l0;

import android.graphics.ColorSpace;
import android.os.StrictMode;
import android.text.TextPaint;
import android.view.accessibility.AccessibilityNodeInfo;
import java.time.Duration;
import java.util.ArrayList;
import java.util.function.DoubleUnaryOperator;

/* renamed from: l0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1295x {
    public static /* bridge */ /* synthetic */ long a(Duration r22) {
        return r22.toMillis();
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named b() {
        return ColorSpace.Named.CIE_LAB;
    }

    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo.AccessibilityAction c() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
    }

    public static /* bridge */ /* synthetic */ String d(TextPaint r02) {
        return r02.getFontVariationSettings();
    }

    public static /* bridge */ /* synthetic */ DoubleUnaryOperator e(ColorSpace.Rgb r02) {
        return r02.getEotf();
    }

    public static /* synthetic */ void f() {
    }

    public static /* bridge */ /* synthetic */ void g(StrictMode.ThreadPolicy.Builder r02) {
        r02.detectUnbufferedIo();
    }

    public static /* bridge */ /* synthetic */ void h(AccessibilityNodeInfo r02, ArrayList r12) {
        r02.setAvailableExtraData(r12);
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named i() {
        return ColorSpace.Named.CIE_XYZ;
    }

    public static /* bridge */ /* synthetic */ DoubleUnaryOperator j(ColorSpace.Rgb r02) {
        return r02.getOetf();
    }

    public static /* synthetic */ void k() {
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named l() {
        return ColorSpace.Named.DCI_P3;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named m() {
        return ColorSpace.Named.DISPLAY_P3;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named n() {
        return ColorSpace.Named.EXTENDED_SRGB;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named o() {
        return ColorSpace.Named.LINEAR_EXTENDED_SRGB;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named p() {
        return ColorSpace.Named.LINEAR_SRGB;
    }
}
