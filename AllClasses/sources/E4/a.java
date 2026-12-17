package E4;

import D4.n;
import D4.o;

/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: t, reason: collision with root package name */
    public static final k f2194t = null;

    /* renamed from: s, reason: collision with root package name */
    public final o f2195s;

    static {
        f2194t = new k(4);
    }

    public a(n r22, B5.c r32) {
        super(f2194t, r22);
        if (r32 == null) goto L5;
        r32.invoke(this);
    L5:
        this.f2195s = o.f1654e;
    }

    @Override // E4.d
    public final o o() {
        return this.f2195s;
    }
}
