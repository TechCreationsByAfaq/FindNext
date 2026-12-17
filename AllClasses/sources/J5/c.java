package J5;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements i, d {

    /* renamed from: a, reason: collision with root package name */
    public final i f3132a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3133b;

    public c(i r22, int r32) {
        this.f3132a = r22;
        this.f3133b = r32;
        if (r32 < 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(("count must be non-negative, but was " + r32 + '.').toString());
    }

    @Override // J5.d
    public final i a(int r32) {
        int r02 = this.f3133b + r32;
        if (r02 >= 0) goto L6;
        return new c(this, r32);
    L6:
        return new c(this.f3132a, r02);
    }

    @Override // J5.i
    public final Iterator iterator() {
        return new b(this);
    }
}
