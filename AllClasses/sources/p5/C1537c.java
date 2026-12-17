package p5;

import A.AbstractC0028w;
import d4.AbstractC0984a;
import java.util.RandomAccess;

/* renamed from: p5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1537c extends AbstractC1538d implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1538d f14904a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14905b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14906c;

    public C1537c(AbstractC1538d r12, int r22, int r32) {
        this.f14904a = r12;
        this.f14905b = r22;
        AbstractC0984a.m(r22, r32, r12.c());
        this.f14906c = r32 - r22;
    }

    @Override // p5.AbstractC1535a
    public final int c() {
        return this.f14906c;
    }

    @Override // java.util.List
    public final Object get(int r52) {
        int r02 = this.f14906c;
        if (r52 < 0) goto L8;
        if (r52 >= r02) goto L8;
        int r03 = this.f14905b + r52;
        return this.f14904a.get(r03);
    L8:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("index: ", r52, r02, ", size: "));
    }
}
