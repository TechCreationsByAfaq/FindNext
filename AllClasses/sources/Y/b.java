package Y;

import J5.h;
import V.e;
import X.c;
import java.util.Iterator;
import p5.AbstractC1541g;

/* loaded from: classes.dex */
public final class b extends AbstractC1541g implements e {

    /* renamed from: d, reason: collision with root package name */
    public static final b f7340d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f7341a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7342b;

    /* renamed from: c, reason: collision with root package name */
    public final c f7343c;

    static {
        Z.b r12 = Z.b.f7596a;
        f7340d = new b(r12, r12, c.f7222c);
    }

    public b(Object r12, Object r22, c r32) {
        this.f7341a = r12;
        this.f7342b = r22;
        this.f7343c = r32;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        c r02 = this.f7343c;
        r02.getClass();
        return r02.f7224b;
    }

    @Override // p5.AbstractC1535a, java.util.Collection, java.util.List
    public final boolean contains(Object r22) {
        return this.f7343c.containsKey(r22);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        c r12 = this.f7343c;
        return new h(this.f7341a, r12);
    }
}
