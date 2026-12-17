package D0;

import e0.AbstractC1005p;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import q5.C1581a;
import q5.C1582b;

/* renamed from: D0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0135q implements ListIterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1299a;

    /* renamed from: b, reason: collision with root package name */
    public int f1300b;

    /* renamed from: c, reason: collision with root package name */
    public int f1301c;

    /* renamed from: d, reason: collision with root package name */
    public int f1302d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1303e;

    public C0135q(C0136s r22, int r32, int r42) {
        this.f1299a = 0;
        if ((r42 & 1) == 0) goto L5;
        r32 = 0;
    L5:
        this(r22, r32, 0, r22.f1311d);
    }

    @Override // java.util.ListIterator
    public final void add(Object r32) {
        switch(this.f1299a) {
            case 0: goto L11;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        c();
        int r02 = this.f1300b;
        this.f1300b = r02 + 1;
        C1582b r12 = (C1582b) this.f1303e;
        r12.add(r02, r32);
        this.f1301c = -1;
        this.f1302d = C1582b.k(r12);
        return;
    L6:
        b();
        int r03 = this.f1300b;
        this.f1300b = r03 + 1;
        C1581a r13 = (C1581a) this.f1303e;
        r13.add(r03, r32);
        this.f1301c = -1;
        this.f1302d = C1581a.k(r13);
        return;
    L8:
        e();
        int r04 = this.f1300b + 1;
        c0.q r14 = (c0.q) this.f1303e;
        r14.add(r04, r32);
        this.f1301c = -1;
        this.f1300b++;
        this.f1302d = r14.m();
        return;
    L11:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void b() {
        if (C1582b.k(((C1581a) this.f1303e).f14977e) != this.f1302d) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    public void c() {
        if (C1582b.k((C1582b) this.f1303e) != this.f1302d) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    public void e() {
        if (((c0.q) this.f1303e).m() != this.f1302d) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch(this.f1299a) {
            case 0: goto L20;
            case 1: goto L15;
            case 2: goto L10;
            default: goto L5;
        };
    L5:
        if (this.f1300b >= ((C1582b) this.f1303e).f14980b) goto L7;
        return true;
    L7:
        return false;
    L10:
        if (this.f1300b >= ((C1581a) this.f1303e).f14975c) goto L12;
        return true;
    L12:
        return false;
    L15:
        if (this.f1300b < (((c0.q) this.f1303e).size() - 1)) goto L26;
        return false;
    L26:
        return true;
    L20:
        if (this.f1300b >= this.f1302d) goto L22;
        return true;
    L22:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch(this.f1299a) {
            case 0: goto L20;
            case 1: goto L15;
            case 2: goto L10;
            default: goto L5;
        };
    L5:
        if (this.f1300b <= 0) goto L7;
        return true;
    L7:
        return false;
    L10:
        if (this.f1300b <= 0) goto L12;
        return true;
    L12:
        return false;
    L15:
        if (this.f1300b < 0) goto L17;
        return true;
    L17:
        return false;
    L20:
        if (this.f1300b <= this.f1301c) goto L22;
        return true;
    L22:
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch(this.f1299a) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L10;
            default: goto L4;
        };
    L4:
        c();
        int r02 = this.f1300b;
        C1582b r12 = (C1582b) this.f1303e;
        if (r02 >= r12.f14980b) goto L9;
        this.f1300b = r02 + 1;
        this.f1301c = r02;
        return r12.f14979a[r02];
    L9:
        throw new NoSuchElementException();
    L10:
        b();
        int r03 = this.f1300b;
        C1581a r13 = (C1581a) this.f1303e;
        if (r03 >= r13.f14975c) goto L15;
        this.f1300b = r03 + 1;
        this.f1301c = r03;
        return r13.f14973a[r13.f14974b + r03];
    L15:
        throw new NoSuchElementException();
    L16:
        e();
        int r04 = this.f1300b + 1;
        this.f1301c = r04;
        c0.q r14 = (c0.q) this.f1303e;
        c0.r.a(r04, r14.size());
        Object r15 = r14.get(r04);
        this.f1300b = r04;
        return r15;
    L18:
        Object[] r05 = ((C0136s) this.f1303e).f1308a;
        int r16 = this.f1300b;
        this.f1300b = r16 + 1;
        Object r06 = r05[r16];
        kotlin.jvm.internal.l.e(r06, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC1005p) r06;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch(this.f1299a) {
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return this.f1300b;
    L7:
        return this.f1300b;
    L9:
        return this.f1300b + 1;
    L11:
        return this.f1300b - this.f1301c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch(this.f1299a) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L10;
            default: goto L4;
        };
    L4:
        c();
        int r02 = this.f1300b;
        if (r02 <= 0) goto L9;
        int r03 = r02 - 1;
        this.f1300b = r03;
        this.f1301c = r03;
        return ((C1582b) this.f1303e).f14979a[r03];
    L9:
        throw new NoSuchElementException();
    L10:
        b();
        int r04 = this.f1300b;
        if (r04 <= 0) goto L15;
        int r05 = r04 - 1;
        this.f1300b = r05;
        this.f1301c = r05;
        C1581a r12 = (C1581a) this.f1303e;
        return r12.f14973a[r12.f14974b + r05];
    L15:
        throw new NoSuchElementException();
    L16:
        e();
        int r06 = this.f1300b;
        c0.q r13 = (c0.q) this.f1303e;
        c0.r.a(r06, r13.size());
        int r07 = this.f1300b;
        this.f1301c = r07;
        this.f1300b--;
        return r13.get(r07);
    L18:
        Object[] r08 = ((C0136s) this.f1303e).f1308a;
        int r14 = this.f1300b - 1;
        this.f1300b = r14;
        Object r09 = r08[r14];
        kotlin.jvm.internal.l.e(r09, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC1005p) r09;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch(this.f1299a) {
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return this.f1300b - 1;
    L7:
        return this.f1300b - 1;
    L9:
        return this.f1300b;
    L11:
        return (this.f1300b - this.f1301c) - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch(this.f1299a) {
            case 0: goto L19;
            case 1: goto L16;
            case 2: goto L10;
            default: goto L4;
        };
    L4:
        c();
        int r02 = this.f1301c;
        if (r02 == (-1)) goto L9;
        C1582b r22 = (C1582b) this.f1303e;
        r22.e(r02);
        this.f1300b = this.f1301c;
        this.f1301c = -1;
        this.f1302d = C1582b.k(r22);
        return;
    L9:
        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
    L10:
        b();
        int r03 = this.f1301c;
        if (r03 == (-1)) goto L15;
        C1581a r23 = (C1581a) this.f1303e;
        r23.e(r03);
        this.f1300b = this.f1301c;
        this.f1301c = -1;
        this.f1302d = C1581a.k(r23);
        return;
    L15:
        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
    L16:
        e();
        int r04 = this.f1300b;
        c0.q r12 = (c0.q) this.f1303e;
        r12.remove(r04);
        this.f1300b--;
        this.f1301c = -1;
        this.f1302d = r12.m();
        return;
    L19:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object r32) {
        switch(this.f1299a) {
            case 0: goto L23;
            case 1: goto L16;
            case 2: goto L10;
            default: goto L4;
        };
    L4:
        c();
        int r02 = this.f1301c;
        if (r02 == (-1)) goto L9;
        ((C1582b) this.f1303e).set(r02, r32);
        return;
    L9:
        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
    L10:
        b();
        int r03 = this.f1301c;
        if (r03 == (-1)) goto L15;
        ((C1581a) this.f1303e).set(r03, r32);
        return;
    L15:
        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
    L16:
        e();
        int r04 = this.f1301c;
        if (r04 < 0) goto L21;
        c0.q r12 = (c0.q) this.f1303e;
        r12.set(r04, r32);
        this.f1302d = r12.m();
        return;
    L21:
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    L23:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public C0135q(C0136s r22, int r32, int r42, int r52) {
        this.f1299a = 0;
        this.f1303e = r22;
        this.f1300b = r32;
        this.f1301c = r42;
        this.f1302d = r52;
    }

    public C0135q(C1582b r22, int r32) {
        this.f1299a = 3;
        this.f1303e = r22;
        this.f1300b = r32;
        this.f1301c = -1;
        this.f1302d = C1582b.k(r22);
    }

    public C0135q(c0.q r22, int r32) {
        this.f1299a = 1;
        this.f1303e = r22;
        this.f1300b = r32 - 1;
        this.f1301c = -1;
        this.f1302d = r22.m();
    }

    public C0135q(C1581a r22, int r32) {
        this.f1299a = 2;
        this.f1303e = r22;
        this.f1300b = r32;
        this.f1301c = -1;
        this.f1302d = C1581a.k(r22);
    }
}
