package com.google.android.gms.common.internal;

import java.util.Arrays;

/* renamed from: com.google.android.gms.common.internal.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0889y implements com.google.android.gms.common.api.e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0889y f10449b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10450a;

    static {
        f10449b = new C0889y(null);
    }

    public /* synthetic */ C0889y(String r12) {
        this.f10450a = r12;
    }

    public final boolean equals(Object r22) {
        if (r22 != this) goto L6;
        return true;
    L6:
        if ((r22 instanceof C0889y) == true) goto L10;
        return false;
    L10:
        return I.j(this.f10450a, ((C0889y) r22).f10450a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10450a});
    }
}
