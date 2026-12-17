package com.google.android.gms.common.internal;

/* renamed from: com.google.android.gms.common.internal.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0879n {

    /* renamed from: a, reason: collision with root package name */
    public final String f10424a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10425b;

    public C0879n(String r7, String r8) {
        boolean r42 = false;
        Object[] r32 = {r7, 23};
        if (r7.length() > 23) goto L5;
        r42 = true;
    L5:
        I.c(r42, "tag \"%s\" is longer than the %d character maximum", r32);
        this.f10424a = r7;
        if (r8 != null) goto L8;
    L9:
        r8 = null;
    L10:
        this.f10425b = r8;
        return;
    L8:
        if (r8.length() > 0) goto L10;
        goto L9
    }
}
