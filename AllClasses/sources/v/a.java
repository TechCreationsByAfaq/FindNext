package V;

import java.util.List;
import p5.AbstractC1538d;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class a extends AbstractC1538d {

    /* renamed from: a, reason: collision with root package name */
    public final W.c f7078a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7079b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7080c;

    public a(W.c r12, int r22, int r32) {
        this.f7078a = r12;
        this.f7079b = r22;
        AbstractC1693g.q(r22, r32, r12.c());
        this.f7080c = r32 - r22;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f7080c;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        AbstractC1693g.n(r22, this.f7080c);
        int r02 = this.f7079b + r22;
        return this.f7078a.get(r02);
    }

    @Override // p5.AbstractC1538d, java.util.List
    public final List subList(int r32, int r42) {
        AbstractC1693g.q(r32, r42, this.f7080c);
        int r12 = this.f7079b;
        int r33 = r32 + r12;
        int r13 = r12 + r42;
        return new a(this.f7078a, r33, r13);
    }
}
