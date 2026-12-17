package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.StandardIntegrityManager;

/* loaded from: classes.dex */
final class h extends StandardIntegrityManager.StandardIntegrityTokenRequest {

    /* renamed from: a, reason: collision with root package name */
    private final String f10625a;

    public /* synthetic */ h(String r12, g r22) {
        this.f10625a = r12;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest
    public final String a() {
        return this.f10625a;
    }

    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof StandardIntegrityManager.StandardIntegrityTokenRequest) == false) goto L15;
        StandardIntegrityManager.StandardIntegrityTokenRequest r43 = (StandardIntegrityManager.StandardIntegrityTokenRequest) r42;
        String r12 = this.f10625a;
        if (r12 != null) goto L14;
        if (r43.a() != null) goto L16;
        return true;
    L16:
        return false;
    L14:
        return r12.equals(r43.a());
    L15:
        return false;
    }

    public final int hashCode() {
        String r02 = this.f10625a;
        if (r02 != null) goto L5;
        int r03 = 0;
    L7:
        return r03 ^ 1000003;
    L5:
        r03 = r02.hashCode();
        goto L7
    }

    public final String toString() {
        return S0.r.u(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.f10625a, "}");
    }
}
