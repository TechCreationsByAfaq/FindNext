package com.google.android.gms.common.internal;

/* loaded from: classes.dex */
public final class J extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.a f10357a;

    public J(com.google.android.gms.common.a r32) {
        if (r32.f10148b != 0) goto L5;
    L7:
        boolean r02 = false;
    L8:
        I.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", r02);
        this.f10357a = r32;
        return;
    L5:
        if (r32.f10149c == null) goto L7;
        r02 = true;
        goto L8
    }
}
