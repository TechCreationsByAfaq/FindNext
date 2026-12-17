package c5;

/* loaded from: classes.dex */
public final class X extends W {

    /* renamed from: e, reason: collision with root package name */
    public final Y f9915e;

    public X(String r32, boolean r42, Y r52) {
        super(r52, r32, r42);
        if (r32.endsWith("-bin") == true) goto L7;
        this.f9915e = r52;
        return;
    L7:
        throw new IllegalArgumentException(D5.b.F("ASCII header is named %s.  Only binary headers may end with %s", new Object[]{r32, "-bin"}));
    }

    @Override // c5.W
    public final Object a(byte[] r22) {
        return this.f9915e.d(r22);
    }

    @Override // c5.W
    public final byte[] b(Object r22) {
        byte[] r23 = this.f9915e.mo4a(r22);
        v0.c.t(r23, "null marshaller.toAsciiString()");
        return r23;
    }
}
