package X;

/* loaded from: classes.dex */
public final class q extends o {

    /* renamed from: d, reason: collision with root package name */
    public final h f7255d;

    public q(h r12) {
        this.f7255d = r12;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int r02 = this.f7253c;
        this.f7253c = r02 + 2;
        Object[] r22 = this.f7251a;
        Object r32 = r22[r02];
        Object r03 = r22[r02 + 1];
        return new b(this.f7255d, r32, r03);
    }
}
