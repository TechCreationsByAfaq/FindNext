package K5;

import d4.AbstractC0984a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import o5.C1507g;
import p5.C1560z;

/* loaded from: classes.dex */
public final class b implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3496a;

    /* renamed from: b, reason: collision with root package name */
    public int f3497b;

    /* renamed from: c, reason: collision with root package name */
    public int f3498c;

    /* renamed from: d, reason: collision with root package name */
    public int f3499d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3501f;

    public b(C1560z r22) {
        this.f3496a = 1;
        this.f3501f = r22;
        this.f3498c = r22.f14922d;
        this.f3499d = r22.f14921c;
    }

    public void b() {
        int r02 = this.f3499d;
        int r12 = 0;
        if (r02 >= 0) goto L5;
        this.f3497b = 0;
        this.f3500e = null;
        return;
    L5:
        J5.g r22 = (J5.g) this.f3501f;
        r22.getClass();
        String r32 = (String) r22.f3140b;
        if (r02 <= r32.length()) goto L8;
        this.f3500e = new H5.g(this.f3498c, f.o0(r32), 1);
        this.f3499d = -1;
    L15:
        this.f3497b = 1;
        return;
    L8:
        C1507g r03 = (C1507g) ((n) r22.f3141c).invoke(r32, Integer.valueOf(this.f3499d));
        if (r03 != null) goto L11;
        this.f3500e = new H5.g(this.f3498c, f.o0(r32), 1);
        this.f3499d = -1;
        goto L15
    L11:
        int r23 = ((Number) r03.f14126a).intValue();
        int r04 = ((Number) r03.f14127b).intValue();
        this.f3500e = AbstractC0984a.X(this.f3498c, r23);
        int r24 = r23 + r04;
        this.f3498c = r24;
        if (r04 != 0) goto L14;
        r12 = 1;
    L14:
        this.f3499d = r24 + r12;
        goto L15
    }

    public boolean c() {
        this.f3497b = 3;
        int r02 = this.f3498c;
        if (r02 != 0) goto L5;
        this.f3497b = 2;
    L7:
        if (this.f3497b == 1) goto L11;
        return false;
    L11:
        return true;
    L5:
        C1560z r22 = (C1560z) this.f3501f;
        int r32 = this.f3499d;
        this.f3500e = r22.f14919a[r32];
        this.f3497b = 1;
        this.f3499d = (r32 + 1) % r22.f14920b;
        this.f3498c = r02 - 1;
        goto L7
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f3496a) {
            case 0: goto L16;
            default: goto L4;
        };
    L4:
        int r02 = this.f3497b;
        if (r02 == 0) goto L14;
        if (r02 != 1) goto L9;
        return true;
    L9:
        if (r02 != 2) goto L12;
        return false;
    L12:
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    L14:
        return c();
    L16:
        if (this.f3497b != (-1)) goto L19;
        b();
    L19:
        if (this.f3497b == 1) goto L25;
        return false;
    L25:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f3496a) {
            case 0: goto L16;
            default: goto L4;
        };
    L4:
        int r02 = this.f3497b;
        if (r02 != 1) goto L8;
        this.f3497b = 0;
        return this.f3500e;
    L8:
        if (r02 == 2) goto L14;
        if (c() == false) goto L14;
        this.f3497b = 0;
        return this.f3500e;
    L14:
        throw new NoSuchElementException();
    L16:
        if (this.f3497b != (-1)) goto L19;
        b();
    L19:
        if (this.f3497b == 0) goto L23;
        H5.g r03 = (H5.g) this.f3500e;
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f3500e = null;
        this.f3497b = -1;
        return r03;
    L23:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f3496a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L7:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public b(J5.g r22) {
        this.f3496a = 0;
        this.f3501f = r22;
        this.f3497b = -1;
        r22.getClass();
        int r23 = AbstractC0984a.w(0, 0, ((String) r22.f3140b).length());
        this.f3498c = r23;
        this.f3499d = r23;
    }
}
