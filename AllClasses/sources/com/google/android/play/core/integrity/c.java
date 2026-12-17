package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.StandardIntegrityManager;

/* loaded from: classes.dex */
final class c extends StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder {

    /* renamed from: a, reason: collision with root package name */
    private long f10621a;

    /* renamed from: b, reason: collision with root package name */
    private byte f10622b;

    public c() {
    }

    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder a(int r12) {
        this.f10622b = (byte) (this.f10622b | 2);
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest build() {
        if (this.f10622b == 3) goto L13;
        StringBuilder r02 = new StringBuilder();
        if ((this.f10622b & 1) != 0) goto L8;
        r02.append(" cloudProjectNumber");
    L8:
        if ((this.f10622b & 2) != 0) goto L11;
        r02.append(" webViewRequestMode");
    L11:
        throw new IllegalStateException("Missing required properties:".concat(r02.toString()));
    L13:
        return new e(this.f10621a, 0, null);
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder setCloudProjectNumber(long r12) {
        this.f10621a = r12;
        this.f10622b = (byte) (this.f10622b | 1);
        return this;
    }
}
