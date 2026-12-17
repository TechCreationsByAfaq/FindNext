package X;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7254d;

    public /* synthetic */ p(int r12) {
        this.f7254d = r12;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f7254d) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        int r02 = this.f7253c;
        this.f7253c = r02 + 2;
        return this.f7251a[r02 + 1];
    L6:
        int r03 = this.f7253c;
        this.f7253c = r03 + 2;
        return this.f7251a[r03];
    L8:
        int r04 = this.f7253c;
        this.f7253c = r04 + 2;
        Object[] r22 = this.f7251a;
        return new a(r22[r04], r22[r04 + 1]);
    }
}
