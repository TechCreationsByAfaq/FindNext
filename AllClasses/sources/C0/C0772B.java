package c0;

import java.util.ListIterator;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.C1558x;
import p5.C1559y;

/* renamed from: c0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0772B implements ListIterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9636a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9638c;

    public C0772B(C1559y r22, int r32) {
        this.f9636a = 2;
        this.f9638c = r22;
        this.f9637b = r22.f14918a.listIterator(AbstractC1545k.p0(r32, r22));
    }

    @Override // java.util.ListIterator
    public final void add(Object r22) {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        ListIterator r02 = (ListIterator) this.f9637b;
        r02.add(r22);
        r02.previous();
        return;
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L9:
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return ((ListIterator) this.f9637b).hasPrevious();
    L7:
        return ((ListIterator) this.f9637b).hasPrevious();
    L9:
        if (((kotlin.jvm.internal.v) this.f9637b).f12979a < (((C0773C) this.f9638c).f9642d - 1)) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return ((ListIterator) this.f9637b).hasNext();
    L7:
        return ((ListIterator) this.f9637b).hasNext();
    L9:
        if (((kotlin.jvm.internal.v) this.f9637b).f12979a < 0) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch(this.f9636a) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L5;
        };
    L8:
        kotlin.jvm.internal.v r02 = (kotlin.jvm.internal.v) this.f9637b;
        int r12 = r02.f12979a + 1;
        C0773C r22 = (C0773C) this.f9638c;
        r.a(r12, r22.f9642d);
        r02.f12979a = r12;
        return r22.get(r12);
    L5:
        return ((ListIterator) this.f9637b).previous();
    L7:
        return ((ListIterator) this.f9637b).previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        int r02 = ((ListIterator) this.f9637b).previousIndex();
        return AbstractC1546l.d0((C1559y) this.f9638c) - r02;
    L6:
        int r03 = ((ListIterator) this.f9637b).previousIndex();
        return AbstractC1546l.d0((C1558x) this.f9638c) - r03;
    L9:
        return ((kotlin.jvm.internal.v) this.f9637b).f12979a + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch(this.f9636a) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L5;
        };
    L8:
        kotlin.jvm.internal.v r02 = (kotlin.jvm.internal.v) this.f9637b;
        int r12 = r02.f12979a;
        C0773C r22 = (C0773C) this.f9638c;
        r.a(r12, r22.f9642d);
        r02.f12979a = r12 - 1;
        return r22.get(r12);
    L5:
        return ((ListIterator) this.f9637b).next();
    L7:
        return ((ListIterator) this.f9637b).next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        int r02 = ((ListIterator) this.f9637b).nextIndex();
        return AbstractC1546l.d0((C1559y) this.f9638c) - r02;
    L6:
        int r03 = ((ListIterator) this.f9637b).nextIndex();
        return AbstractC1546l.d0((C1558x) this.f9638c) - r03;
    L9:
        return ((kotlin.jvm.internal.v) this.f9637b).f12979a;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        ((ListIterator) this.f9637b).remove();
        return;
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L9:
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object r22) {
        switch(this.f9636a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        ((ListIterator) this.f9637b).set(r22);
        return;
    L5:
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    L9:
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public C0772B(C1558x r22, int r32) {
        this.f9636a = 1;
        this.f9638c = r22;
        this.f9637b = r22.f14917a.listIterator(AbstractC1545k.p0(r32, r22));
    }

    public C0772B(kotlin.jvm.internal.v r22, C0773C r32) {
        this.f9636a = 0;
        this.f9637b = r22;
        this.f9638c = r32;
    }
}
