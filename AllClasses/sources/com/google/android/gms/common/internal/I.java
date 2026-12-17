package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class I {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f10354a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f10355b;

    /* renamed from: c, reason: collision with root package name */
    public static int f10356c;

    static {
        f10354a = new Object();
    }

    public static void a(String r02, boolean r12) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r02));
    }

    public static void b(boolean r02) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void c(boolean r02, String r12, Object... r22) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r12, r22));
    }

    public static void d(Handler r42) {
        Looper r02 = Looper.myLooper();
        if (r02 == r42.getLooper()) goto L9;
        if (r02 == null) goto L6;
        String r03 = r02.getThread().getName();
    L7:
        String r43 = r42.getLooper().getThread().getName();
        int r22 = String.valueOf(r43).length();
        int r32 = String.valueOf(r03).length();
        StringBuilder r23 = new StringBuilder((r32 + (r22 + 35)) + 1);
        r23.append("Must be called on ");
        r23.append(r43);
        r23.append(" thread, but got ");
        r23.append(r03);
        r23.append(".");
        throw new IllegalStateException(r23.toString());
    L6:
        r03 = "null current looper";
        goto L7
    }

    public static void e(String r12) {
        if (TextUtils.isEmpty(r12) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Given String is empty or null");
    }

    public static void f(String r02, String r12) {
        if (TextUtils.isEmpty(r02) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r12);
    }

    public static void g(Object r12) {
        if (r12 == null) goto L5;
        return;
    L5:
        throw new NullPointerException("null reference");
    }

    public static void h(Object r02, String r12) {
        if (r02 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(r12);
    }

    public static void i(String r02, boolean r12) {
        if (r12 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r02));
    }

    public static boolean j(Object r22, Object r32) {
        if (r22 != r32) goto L5;
        return true;
    L5:
        if (r22 == null) goto L11;
        if (r22.equals(r32) == true) goto L13;
        return false;
    L13:
        return true;
    L11:
        return false;
    }

    public static com.google.android.gms.common.api.j k(Status r12) {
        if (r12.f10165c == null) goto L7;
        return new com.google.android.gms.common.api.u(r12);
    L7:
        return new com.google.android.gms.common.api.j(r12);
    }
}
