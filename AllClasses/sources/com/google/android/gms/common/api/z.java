package com.google.android.gms.common.api;

/* loaded from: classes.dex */
public final class z extends UnsupportedOperationException {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.c f10313a;

    public z(com.google.android.gms.common.c r12) {
        this.f10313a = r12;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f10313a));
    }
}
