package c5;

/* loaded from: classes.dex */
public final class U extends W {

    /* renamed from: e, reason: collision with root package name */
    public final V f9910e;

    public U(String r42, V r52) {
        super(r52, r42, false);
        if (r42.endsWith("-bin") == true) goto L7;
        v0.c.t(r52, "marshaller");
        this.f9910e = r52;
        return;
    L7:
        throw new IllegalArgumentException(D5.b.F("ASCII header is named %s.  Only binary headers may end with %s", new Object[]{r42, "-bin"}));
    }

    @Override // c5.W
    public final Object a(byte[] r32) {
        String r02 = new String(r32, X2.b.f7292a);
        return this.f9910e.h(r02);
    }

    @Override // c5.W
    public final byte[] b(Object r22) {
        String r23 = this.f9910e.a(r22);
        v0.c.t(r23, "null marshaller.toAsciiString()");
        return r23.getBytes(X2.b.f7292a);
    }
}
