package S;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class O0 implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f6386a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6387b;

    /* renamed from: c, reason: collision with root package name */
    public final C0464d f6388c;

    public O0(y0 r12, int r22, J r32, C0464d r42) {
        this.f6386a = r12;
        this.f6387b = r22;
        this.f6388c = r42;
        r32.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0464d r12 = this.f6388c;
        return new I(this.f6386a, this.f6387b, null, r12);
    }
}
