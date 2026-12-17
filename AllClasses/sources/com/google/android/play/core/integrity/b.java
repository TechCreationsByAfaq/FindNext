package com.google.android.play.core.integrity;

/* loaded from: classes.dex */
final class b extends bq {

    /* renamed from: a, reason: collision with root package name */
    private String f10573a;

    /* renamed from: b, reason: collision with root package name */
    private y f10574b;

    public b() {
    }

    @Override // com.google.android.play.core.integrity.bq
    public final bq a(y r12) {
        this.f10574b = r12;
        return this;
    }

    @Override // com.google.android.play.core.integrity.bq
    public final bq b(String r22) {
        if (r22 == null) goto L6;
        this.f10573a = r22;
        return this;
    L6:
        throw new NullPointerException("Null token");
    }

    @Override // com.google.android.play.core.integrity.bq
    public final br c() {
        String r02 = this.f10573a;
        if (r02 == null) goto L9;
        y r12 = this.f10574b;
        if (r12 == null) goto L9;
        return new br(r02, r12);
    L9:
        StringBuilder r03 = new StringBuilder();
        if (this.f10573a != null) goto L13;
        r03.append(" token");
    L13:
        if (this.f10574b != null) goto L16;
        r03.append(" integrityDialogWrapper");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r03.toString()));
    }
}
