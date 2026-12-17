package X;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

/* loaded from: classes.dex */
public class f extends d {

    /* renamed from: d, reason: collision with root package name */
    public final e f7234d;

    /* renamed from: e, reason: collision with root package name */
    public Object f7235e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7236f;

    /* renamed from: l, reason: collision with root package name */
    public int f7237l;

    public f(e r22, o[] r32) {
        super(r22.f7230c, r32);
        this.f7234d = r22;
        this.f7237l = r22.f7232e;
    }

    public final void e(int r6, n r7, Object r8, int r9) {
        int r02 = r9 * 5;
        o[] r12 = this.f7225a;
        if (r02 <= 30) goto L10;
        o r62 = r12[r9];
        Object[] r72 = r7.f7250d;
        r62.b(r72, r72.length, 0);
    L5:
        o r63 = r12[r9];
        if (kotlin.jvm.internal.l.c(r63.f7251a[r63.f7253c], r8) == true) goto L8;
        r12[r9].f7253c += 2;
        goto L5
    L8:
        this.f7226b = r9;
        return;
    L10:
        int r03 = 1 << v0.c.V(r6, r02);
        if (r7.h(r03) == false) goto L14;
        r12[r9].b(r7.f7250d, Integer.bitCount(r7.f7247a) * 2, r7.f(r03));
        this.f7226b = r9;
        return;
    L14:
        int r04 = r7.t(r03);
        n r32 = r7.s(r04);
        r12[r9].b(r7.f7250d, Integer.bitCount(r7.f7247a) * 2, r04);
        e(r6, r32, r8, r9 + 1);
    }

    @Override // X.d, java.util.Iterator
    public final Object next() {
        if (this.f7234d.f7232e != this.f7237l) goto L11;
        if (this.f7227c == false) goto L9;
        o r02 = this.f7225a[this.f7226b];
        this.f7235e = r02.f7251a[r02.f7253c];
        this.f7236f = true;
        return super.next();
    L9:
        throw new NoSuchElementException();
    L11:
        throw new ConcurrentModificationException();
    }

    @Override // X.d, java.util.Iterator
    public final void remove() {
        if (this.f7236f == false) goto L18;
        boolean r02 = this.f7227c;
        e r22 = this.f7234d;
        if (r02 == false) goto L14;
        if (r02 == false) goto L13;
        o r03 = this.f7225a[this.f7226b];
        Object r04 = r03.f7251a[r03.f7253c];
        A.c(r22).remove(this.f7235e);
        if (r04 == null) goto L10;
        int r32 = r04.hashCode();
    L11:
        e(r32, r22.f7230c, r04, 0);
    L15:
        this.f7235e = null;
        this.f7236f = false;
        this.f7237l = r22.f7232e;
        return;
    L10:
        r32 = 0;
        goto L11
    L13:
        throw new NoSuchElementException();
    L14:
        A.c(r22).remove(this.f7235e);
        goto L15
    L18:
        throw new IllegalStateException();
    }
}
