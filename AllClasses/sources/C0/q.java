package c0;

import D0.C0135q;
import P.C0441x0;
import S.C0464d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class q implements y, List, RandomAccess, C5.c {

    /* renamed from: a, reason: collision with root package name */
    public p f9702a;

    public q() {
        W.i r02 = W.i.f7163b;
        p r12 = new p(r02);
        if (m.f9688a.get() == null) goto L5;
        p r22 = new p(r02);
        r22.f9634a = 1;
        r12.f9635b = r22;
    L5:
        this.f9702a = r12;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object r10) {
    L2:
        Object r02 = r.f9703a;
        monitor-enter(r02);
        p r12 = this.f9702a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L31
        p r13 = (p) m.i(r12);     // Catch: Throwable -> L31
        int r22 = r13.f9700d;     // Catch: Throwable -> L31
        W.c r14 = r13.f9699c;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r14);
        W.c r32 = r14.k(r10);
        boolean r42 = false;
        if (r32.equals(r14) == true) goto L43;
        p r15 = this.f9702a;
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L25
        p r16 = (p) m.x(r15, this, r6);     // Catch: Throwable -> L25
        monitor-enter(r02);     // Catch: Throwable -> L25
        int r7 = r16.f9700d;     // Catch: Throwable -> L17
        if (r7 != r22) goto L19;
        r16.f9699c = r32;     // Catch: Throwable -> L17
        r16.f9701e++;
        r16.f9700d = r7 + 1;     // Catch: Throwable -> L17
        r42 = true;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L25
        monitor-exit(r52);
        m.o(r6, this);
        if (r42 == false) goto L2;
        return true;
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L43:
        return false;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final boolean addAll(int r22, Collection r32) {
        return n(new C0441x0(r22, r32));
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f9702a;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        p r02 = this.f9702a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r12 = m.f9689b;
        monitor-enter(r12);
        AbstractC0782g r22 = m.k();     // Catch: Throwable -> L11
        p r03 = (p) m.x(r02, this, r22);     // Catch: Throwable -> L11
        Object r32 = r.f9703a;     // Catch: Throwable -> L11
        monitor-enter(r32);     // Catch: Throwable -> L11
        r03.f9699c = W.i.f7163b;     // Catch: Throwable -> L13
        r03.f9700d++;
        r03.f9701e++;
        monitor-exit(r32);     // Catch: Throwable -> L11
        monitor-exit(r12);
        m.o(r22, this);
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r22) {
        return l().f9699c.contains(r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r22) {
        return l().f9699c.containsAll(r22);
    }

    @Override // c0.y
    public final /* synthetic */ AbstractC0771A e(AbstractC0771A r12, AbstractC0771A r22, AbstractC0771A r32) {
        return null;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        return l().f9699c.get(r22);
    }

    @Override // java.util.List
    public final int indexOf(Object r22) {
        return l().f9699c.indexOf(r22);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return l().f9699c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        r22.f9635b = this.f9702a;
        this.f9702a = (p) r22;
    }

    public final p l() {
        p r02 = this.f9702a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (p) m.u(r02, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r22) {
        return l().f9699c.lastIndexOf(r22);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0135q(this, 0);
    }

    public final int m() {
        p r02 = this.f9702a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((p) m.i(r02)).f9701e;
    }

    public final boolean n(B5.c r9) {
    L2:
        Object r02 = r.f9703a;
        monitor-enter(r02);
        p r12 = this.f9702a;     // Catch: Throwable -> L32
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        p r13 = (p) m.i(r12);     // Catch: Throwable -> L32
        int r22 = r13.f9700d;     // Catch: Throwable -> L32
        W.c r14 = r13.f9699c;     // Catch: Throwable -> L32
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r14);
        W.f r32 = r14.m();
        Object r42 = r9.invoke(r32);
        W.c r33 = r32.k();
        if (kotlin.jvm.internal.l.c(r33, r14) == true) goto L31;
        p r15 = this.f9702a;
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L24
        p r16 = (p) m.x(r15, this, r6);     // Catch: Throwable -> L24
        monitor-enter(r02);     // Catch: Throwable -> L24
        int r7 = r16.f9700d;     // Catch: Throwable -> L16
        if (r7 != r22) goto L18;
        r16.f9699c = r33;     // Catch: Throwable -> L16
        r16.f9700d = r7 + 1;     // Catch: Throwable -> L16
        boolean r34 = true;
        r16.f9701e++;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L24
        monitor-exit(r52);
        m.o(r6, this);
        if (r34 == false) goto L2;
    L18:
        r34 = false;
        goto L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L31:
        return ((Boolean) r42).booleanValue();
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final Object remove(int r9) {
        Object r02 = get(r9);
    L3:
        Object r12 = r.f9703a;
        monitor-enter(r12);
        p r22 = this.f9702a;     // Catch: Throwable -> L32
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        p r23 = (p) m.i(r22);     // Catch: Throwable -> L32
        int r32 = r23.f9700d;     // Catch: Throwable -> L32
        W.c r24 = r23.f9699c;     // Catch: Throwable -> L32
        monitor-exit(r12);
        kotlin.jvm.internal.l.d(r24);
        W.c r42 = r24.o(r9);
        if (kotlin.jvm.internal.l.c(r42, r24) == true) goto L25;
        p r25 = this.f9702a;
        kotlin.jvm.internal.l.e(r25, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L26
        p r26 = (p) m.x(r25, this, r6);     // Catch: Throwable -> L26
        monitor-enter(r12);     // Catch: Throwable -> L26
        int r7 = r26.f9700d;     // Catch: Throwable -> L18
        if (r7 != r32) goto L20;
        r26.f9699c = r42;     // Catch: Throwable -> L18
        boolean r43 = true;
        r26.f9701e++;
        r26.f9700d = r7 + 1;     // Catch: Throwable -> L18
    L21:
        monitor-exit(r12);     // Catch: Throwable -> L26
        monitor-exit(r52);
        m.o(r6, this);
        if (r43 == false) goto L3;
    L20:
        r43 = false;
        goto L21
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L25:
        return r02;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r10) {
    L2:
        Object r02 = r.f9703a;
        monitor-enter(r02);
        p r12 = this.f9702a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L31
        p r13 = (p) m.i(r12);     // Catch: Throwable -> L31
        int r22 = r13.f9700d;     // Catch: Throwable -> L31
        W.c r14 = r13.f9699c;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r14);
        W.c r32 = r14.n(new W.b(0, r10));
        boolean r42 = false;
        if (kotlin.jvm.internal.l.c(r32, r14) == true) goto L43;
        p r15 = this.f9702a;
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L25
        p r16 = (p) m.x(r15, this, r6);     // Catch: Throwable -> L25
        monitor-enter(r02);     // Catch: Throwable -> L25
        int r7 = r16.f9700d;     // Catch: Throwable -> L17
        if (r7 != r22) goto L19;
        r16.f9699c = r32;     // Catch: Throwable -> L17
        r16.f9701e++;
        r16.f9700d = r7 + 1;     // Catch: Throwable -> L17
        r42 = true;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L25
        monitor-exit(r52);
        m.o(r6, this);
        if (r42 == false) goto L2;
        return true;
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L43:
        return false;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r32) {
        return n(new W.b(2, r32));
    }

    @Override // java.util.List
    public final Object set(int r9, Object r10) {
        Object r02 = get(r9);
    L3:
        Object r12 = r.f9703a;
        monitor-enter(r12);
        p r22 = this.f9702a;     // Catch: Throwable -> L32
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L32
        p r23 = (p) m.i(r22);     // Catch: Throwable -> L32
        int r32 = r23.f9700d;     // Catch: Throwable -> L32
        W.c r24 = r23.f9699c;     // Catch: Throwable -> L32
        monitor-exit(r12);
        kotlin.jvm.internal.l.d(r24);
        W.c r42 = r24.p(r9, r10);
        if (r42.equals(r24) == true) goto L25;
        p r25 = this.f9702a;
        kotlin.jvm.internal.l.e(r25, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L26
        p r26 = (p) m.x(r25, this, r6);     // Catch: Throwable -> L26
        monitor-enter(r12);     // Catch: Throwable -> L26
        int r7 = r26.f9700d;     // Catch: Throwable -> L18
        if (r7 != r32) goto L20;
        r26.f9699c = r42;     // Catch: Throwable -> L18
        r26.f9700d = r7 + 1;     // Catch: Throwable -> L18
        boolean r27 = true;
    L21:
        monitor-exit(r12);     // Catch: Throwable -> L26
        monitor-exit(r52);
        m.o(r6, this);
        if (r27 == false) goto L3;
    L20:
        r27 = false;
        goto L21
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L25:
        return r02;
    L32:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return l().f9699c.c();
    }

    @Override // java.util.List
    public final List subList(int r22, int r32) {
        if (r22 < 0) goto L7;
        if (r22 > r32) goto L7;
        if (r32 > size()) goto L7;
        boolean r02 = true;
    L8:
        if (r02 == true) goto L10;
        C0464d.U("fromIndex or toIndex are out of bounds");
        throw null;
    L10:
        return new C0773C(this, r22, r32);
    L7:
        r02 = false;
        goto L8
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    public final String toString() {
        p r02 = this.f9702a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((p) m.i(r02)).f9699c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r10) {
    L2:
        Object r02 = r.f9703a;
        monitor-enter(r02);
        p r12 = this.f9702a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L31
        p r13 = (p) m.i(r12);     // Catch: Throwable -> L31
        int r22 = r13.f9700d;     // Catch: Throwable -> L31
        W.c r14 = r13.f9699c;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r14);
        W.c r32 = r14.l(r10);
        boolean r42 = false;
        if (kotlin.jvm.internal.l.c(r32, r14) == true) goto L43;
        p r15 = this.f9702a;
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L25
        p r16 = (p) m.x(r15, this, r6);     // Catch: Throwable -> L25
        monitor-enter(r02);     // Catch: Throwable -> L25
        int r7 = r16.f9700d;     // Catch: Throwable -> L17
        if (r7 != r22) goto L19;
        r16.f9699c = r32;     // Catch: Throwable -> L17
        r16.f9701e++;
        r16.f9700d = r7 + 1;     // Catch: Throwable -> L17
        r42 = true;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L25
        monitor-exit(r52);
        m.o(r6, this);
        if (r42 == false) goto L2;
        return true;
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L43:
        return false;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r22) {
        return new C0135q(this, r22);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return kotlin.jvm.internal.k.b(this, r12);
    }

    @Override // java.util.List
    public final void add(int r8, Object r9) {
    L2:
        Object r02 = r.f9703a;
        monitor-enter(r02);
        p r12 = this.f9702a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L31
        p r13 = (p) m.i(r12);     // Catch: Throwable -> L31
        int r22 = r13.f9700d;     // Catch: Throwable -> L31
        W.c r14 = r13.f9699c;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r14);
        W.c r32 = r14.e(r8, r9);
        if (r32.equals(r14) == true) goto L24;
        p r15 = this.f9702a;
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r42 = m.f9689b;
        monitor-enter(r42);
        AbstractC0782g r52 = m.k();     // Catch: Throwable -> L25
        p r16 = (p) m.x(r15, this, r52);     // Catch: Throwable -> L25
        monitor-enter(r02);     // Catch: Throwable -> L25
        int r6 = r16.f9700d;     // Catch: Throwable -> L17
        if (r6 != r22) goto L19;
        r16.f9699c = r32;     // Catch: Throwable -> L17
        boolean r33 = true;
        r16.f9701e++;
        r16.f9700d = r6 + 1;     // Catch: Throwable -> L17
    L20:
        monitor-exit(r02);     // Catch: Throwable -> L25
        monitor-exit(r42);
        m.o(r52, this);
        if (r33 == false) goto L2;
        return;
    L19:
        r33 = false;
        goto L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L24:
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r10) {
    L2:
        Object r02 = r.f9703a;
        monitor-enter(r02);
        p r12 = this.f9702a;     // Catch: Throwable -> L35
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L35
        p r13 = (p) m.i(r12);     // Catch: Throwable -> L35
        int r22 = r13.f9700d;     // Catch: Throwable -> L35
        W.c r14 = r13.f9699c;     // Catch: Throwable -> L35
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r14);
        int r32 = r14.indexOf(r10);
        if (r32 == (-1)) goto L9;
        W.c r33 = r14.o(r32);
    L10:
        boolean r42 = false;
        if (kotlin.jvm.internal.l.c(r33, r14) == true) goto L47;
        p r15 = this.f9702a;
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L29
        p r16 = (p) m.x(r15, this, r6);     // Catch: Throwable -> L29
        monitor-enter(r02);     // Catch: Throwable -> L29
        int r7 = r16.f9700d;     // Catch: Throwable -> L21
        if (r7 != r22) goto L23;
        r16.f9699c = r33;     // Catch: Throwable -> L21
        r16.f9701e++;
        r16.f9700d = r7 + 1;     // Catch: Throwable -> L21
        r42 = true;
    L23:
        monitor-exit(r02);     // Catch: Throwable -> L29
        monitor-exit(r52);
        m.o(r6, this);
        if (r42 == false) goto L2;
        return true;
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    L47:
        return false;
    L9:
        r33 = r14;
    L35:
        th = move-exception;
        throw th;
    }
}
