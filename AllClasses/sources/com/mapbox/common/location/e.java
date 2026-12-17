package com.mapbox.common.location;

import E0.B;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillManager$AutofillCallback;
import android.view.autofill.AutofillValue;

/* loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ ColorSpace.Named A() {
        return ColorSpace.Named.PRO_PHOTO_RGB;
    }

    public static /* bridge */ /* synthetic */ void B(android.location.Location r02, float r12) {
        r02.setBearingAccuracyDegrees(r12);
    }

    public static /* bridge */ /* synthetic */ boolean C(AutofillValue r02) {
        return r02.isText();
    }

    public static /* bridge */ /* synthetic */ boolean D(AutofillValue r02) {
        return r02.isDate();
    }

    public static /* bridge */ /* synthetic */ float a(android.location.Location r02) {
        return r02.getSpeedAccuracyMetersPerSecond();
    }

    public static /* bridge */ /* synthetic */ Bitmap.Config b() {
        return Bitmap.Config.RGBA_F16;
    }

    public static /* bridge */ /* synthetic */ Bitmap c(int r6, int r7, Bitmap.Config r8, boolean r9, ColorSpace r10) {
        return Bitmap.createBitmap(null, r6, r7, r8, r9, r10);
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named d() {
        return ColorSpace.Named.SRGB;
    }

    public static /* bridge */ /* synthetic */ ColorSpace e(Bitmap r02) {
        return r02.getColorSpace();
    }

    public static /* bridge */ /* synthetic */ AutofillId f(B r02) {
        return r02.getAutofillId();
    }

    public static /* bridge */ /* synthetic */ AutofillId g(ViewStructure r02) {
        return r02.getAutofillId();
    }

    public static /* bridge */ /* synthetic */ AutofillManager h(Object r02) {
        return (AutofillManager) r02;
    }

    public static /* bridge */ /* synthetic */ AutofillValue i(Object r02) {
        return (AutofillValue) r02;
    }

    public static /* bridge */ /* synthetic */ CharSequence j(AutofillValue r02) {
        return r02.getTextValue();
    }

    public static /* bridge */ /* synthetic */ Class k() {
        return AutofillManager.class;
    }

    public static /* bridge */ /* synthetic */ void l(B r12) {
        r12.setImportantForAutofill(1);
    }

    public static /* bridge */ /* synthetic */ void m(android.location.Location r02, float r12) {
        r02.setVerticalAccuracyMeters(r12);
    }

    public static /* bridge */ /* synthetic */ void n(ViewStructure r02, int r12) {
        r02.setAutofillType(r12);
    }

    public static /* bridge */ /* synthetic */ void o(ViewStructure r02, AutofillId r12, int r22) {
        r02.setAutofillId(r12, r22);
    }

    public static /* bridge */ /* synthetic */ void p(ViewStructure r02, String[] r12) {
        r02.setAutofillHints(r12);
    }

    public static /* bridge */ /* synthetic */ void q(AutofillManager r02, AutofillManager$AutofillCallback r12) {
        r02.unregisterCallback(r12);
    }

    public static /* bridge */ /* synthetic */ boolean r(android.location.Location r02) {
        return r02.hasSpeedAccuracy();
    }

    public static /* bridge */ /* synthetic */ boolean s(AutofillValue r02) {
        return r02.isToggle();
    }

    public static /* bridge */ /* synthetic */ float t(android.location.Location r02) {
        return r02.getBearingAccuracyDegrees();
    }

    public static /* bridge */ /* synthetic */ Bitmap.Config u() {
        return Bitmap.Config.HARDWARE;
    }

    public static /* bridge */ /* synthetic */ ColorSpace.Named v() {
        return ColorSpace.Named.NTSC_1953;
    }

    public static /* bridge */ /* synthetic */ void w(android.location.Location r02, float r12) {
        r02.setSpeedAccuracyMetersPerSecond(r12);
    }

    public static /* bridge */ /* synthetic */ void x(AutofillManager r02, AutofillManager$AutofillCallback r12) {
        r02.registerCallback(r12);
    }

    public static /* bridge */ /* synthetic */ boolean y(android.location.Location r02) {
        return r02.hasBearingAccuracy();
    }

    public static /* bridge */ /* synthetic */ boolean z(AutofillValue r02) {
        return r02.isList();
    }
}
