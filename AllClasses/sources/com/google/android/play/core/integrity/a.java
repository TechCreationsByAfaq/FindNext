package com.google.android.play.core.integrity;

/* loaded from: classes.dex */
final class a extends ap {

    /* renamed from: a, reason: collision with root package name */
    private String f10520a;

    /* renamed from: b, reason: collision with root package name */
    private y f10521b;

    public a() {
    }

    @Override // com.google.android.play.core.integrity.ap
    public final ap a(y r12) {
        this.f10521b = r12;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ap
    public final ap b(String r12) {
        this.f10520a = r12;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ap
    public final aq c() {
        String r02 = this.f10520a;
        if (r02 == null) goto L9;
        y r12 = this.f10521b;
        if (r12 == null) goto L9;
        return new aq(r02, r12);
    L9:
        StringBuilder r03 = new StringBuilder();
        if (this.f10520a != null) goto L13;
        r03.append(" token");
    L13:
        if (this.f10521b != null) goto L16;
        r03.append(" integrityDialogWrapper");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r03.toString()));
    }
}
