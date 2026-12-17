package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* loaded from: classes.dex */
final class am extends IntegrityTokenRequest.Builder {

    /* renamed from: a, reason: collision with root package name */
    private String f10550a;

    /* renamed from: b, reason: collision with root package name */
    private Long f10551b;

    public am() {
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest build() {
        String r02 = this.f10550a;
        if (r02 == null) goto L7;
        an r32 = null;
        return new ao(r02, this.f10551b, r32, r32);
    L7:
        throw new IllegalStateException("Missing required properties: nonce");
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setCloudProjectNumber(long r12) {
        this.f10551b = Long.valueOf(r12);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setNonce(String r22) {
        if (r22 == null) goto L6;
        this.f10550a = r22;
        return this;
    L6:
        throw new NullPointerException("Null nonce");
    }
}
