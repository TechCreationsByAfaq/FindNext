package C0;

/* loaded from: classes.dex */
public final class a extends v0.c {

    /* renamed from: e, reason: collision with root package name */
    public e f880e;

    @Override // v0.c
    public final boolean A(g r22) {
        if (r22 != this.f880e.getKey()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // v0.c
    public final Object L(g r22) {
        if (r22 == this.f880e.getKey()) goto L5;
        D5.b.P("Check failed.");
        throw null;
    L5:
        return this.f880e.getValue();
    }
}
