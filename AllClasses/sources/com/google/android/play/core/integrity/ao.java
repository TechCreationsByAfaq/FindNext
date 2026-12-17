package com.google.android.play.core.integrity;

/* loaded from: classes.dex */
final class ao extends IntegrityTokenRequest {

    /* renamed from: a, reason: collision with root package name */
    private final String f10552a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f10553b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f10554c;

    public /* synthetic */ ao(String r12, Long r22, Object r32, an r42) {
        this.f10552a = r12;
        this.f10553b = r22;
        this.f10554c = null;
    }

    private static boolean a() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f10553b;
    }

    public final boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof IntegrityTokenRequest) == false) goto L14;
        IntegrityTokenRequest r12 = (IntegrityTokenRequest) r6;
        if (this.f10552a.equals(r12.nonce()) == false) goto L14;
        Long r32 = this.f10553b;
        if (r32 != null) goto L16;
        if (r12.cloudProjectNumber() != null) goto L14;
    L13:
        boolean r13 = true;
    L19:
        if ((r6 instanceof ao) == false) goto L27;
        if (a() == false) goto L27;
        ao r62 = (ao) r6;
        if (r13 == false) goto L29;
        Object r63 = r62.f10554c;
        return true;
    L29:
        return false;
    L27:
        return r13;
    L16:
        if (r32.equals(r12.cloudProjectNumber()) == true) goto L13;
    L14:
        r13 = false;
        goto L19
    }

    public final int hashCode() {
        int r02 = this.f10552a.hashCode() ^ 1000003;
        Long r22 = this.f10553b;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r03 = (r02 * 1000003) ^ r23;
        if (a() == true) goto L9;
        return r03;
    L9:
        return r03 * 1000003;
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f10552a;
    }

    public final String toString() {
        String r02 = "IntegrityTokenRequest{nonce=" + this.f10552a + ", cloudProjectNumber=" + this.f10553b;
        if (a() == false) goto L6;
        r02 = r02.concat(", network=null");
    L6:
        return r02.concat("}");
    }
}
