package c0;

import S.C0464d;
import d4.AbstractC0984a;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: c0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0773C implements List, C5.c {

    /* renamed from: a, reason: collision with root package name */
    public final q f9639a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9640b;

    /* renamed from: c, reason: collision with root package name */
    public int f9641c;

    /* renamed from: d, reason: collision with root package name */
    public int f9642d;

    public C0773C(q r12, int r22, int r32) {
        this.f9639a = r12;
        this.f9640b = r22;
        this.f9641c = r12.m();
        this.f9642d = r32 - r22;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object r32) {
        c();
        int r12 = this.f9640b + this.f9642d;
        q r02 = this.f9639a;
        r02.add(r12, r32);
        this.f9642d++;
        this.f9641c = r02.m();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection r22) {
        return addAll(this.f9642d, r22);
    }

    public final void c() {
        if (this.f9639a.m() != this.f9641c) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f9642d <= 0) goto L37;
        c();
        q r02 = this.f9639a;
        int r12 = this.f9640b;
        int r22 = this.f9642d + r12;
    L5:
        Object r32 = r.f9703a;
        monitor-enter(r32);
        p r42 = r02.f9702a;     // Catch: Throwable -> L34
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L34
        p r43 = (p) m.i(r42);     // Catch: Throwable -> L34
        int r52 = r43.f9700d;     // Catch: Throwable -> L34
        W.c r44 = r43.f9699c;     // Catch: Throwable -> L34
        monitor-exit(r32);
        kotlin.jvm.internal.l.d(r44);
        W.f r6 = r44.m();
        r6.subList(r12, r22).clear();
        W.c r62 = r6.k();
        if (kotlin.jvm.internal.l.c(r62, r44) == true) goto L33;
        p r45 = r02.f9702a;
        kotlin.jvm.internal.l.e(r45, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r8 = m.f9689b;
        monitor-enter(r8);
        AbstractC0782g r9 = m.k();     // Catch: Throwable -> L27
        p r46 = (p) m.x(r45, r02, r9);     // Catch: Throwable -> L27
        monitor-enter(r32);     // Catch: Throwable -> L27
        int r10 = r46.f9700d;     // Catch: Throwable -> L19
        if (r10 != r52) goto L21;
        r46.f9699c = r62;     // Catch: Throwable -> L19
        r46.f9700d = r10 + 1;     // Catch: Throwable -> L19
        boolean r63 = true;
        r46.f9701e++;
    L22:
        monitor-exit(r32);     // Catch: Throwable -> L27
        monitor-exit(r8);
        m.o(r9, r02);
        if (r63 == false) goto L5;
    L21:
        r63 = false;
        goto L22
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L33:
        this.f9642d = 0;
        this.f9641c = this.f9639a.m();
        return;
    L34:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object r12) {
        if (indexOf(r12) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection r32) {
        Collection r33 = r32;
        if ((r33 instanceof Collection) == true) goto L5;
    L7:
        Iterator r34 = r33.iterator();
    L9:
        if (r34.hasNext() == false) goto L18;
        if (contains(r34.next()) == true) goto L9;
        return false;
    L18:
        return true;
    L5:
        if (r33.isEmpty() == false) goto L7;
        return true;
    }

    @Override // java.util.List
    public final Object get(int r22) {
        c();
        r.a(r22, this.f9642d);
        int r02 = this.f9640b + r22;
        return this.f9639a.get(r02);
    }

    @Override // java.util.List
    public final int indexOf(Object r52) {
        c();
        int r02 = this.f9642d;
        int r12 = this.f9640b;
        Iterator r03 = AbstractC0984a.X(r12, r02 + r12).iterator();
    L4:
        if (r03.hasNext() == false) goto L9;
        int r22 = ((H5.f) r03).b();
        if (kotlin.jvm.internal.l.c(r52, this.f9639a.get(r22)) == false) goto L4;
        return r22 - r12;
    L9:
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.f9642d != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object r42) {
        c();
        int r02 = this.f9642d;
        int r12 = this.f9640b;
        int r03 = (r02 + r12) - 1;
    L3:
        if (r03 < r12) goto L9;
        if (kotlin.jvm.internal.l.c(r42, this.f9639a.get(r03)) == true) goto L7;
        r03 = r03 - 1;
        goto L3
    L7:
        return r03 - r12;
    L9:
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object r12) {
        int r13 = indexOf(r12);
        if (r13 < 0) goto L5;
        remove(r13);
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection r42) {
        Iterator r43 = r42.iterator();
    L3:
        boolean r12 = false;
    L5:
        if (r43.hasNext() == false) goto L10;
        if (remove(r43.next()) == true) goto L9;
        if (r12 == false) goto L3;
    L9:
        r12 = true;
        goto L5
    L10:
        return r12;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection r14) {
        c();
        q r02 = this.f9639a;
        int r12 = this.f9640b;
        int r22 = this.f9642d + r12;
        int r32 = r02.size();
    L3:
        Object r42 = r.f9703a;
        monitor-enter(r42);
        p r52 = r02.f9702a;     // Catch: Throwable -> L38
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");     // Catch: Throwable -> L38
        p r53 = (p) m.i(r52);     // Catch: Throwable -> L38
        int r6 = r53.f9700d;     // Catch: Throwable -> L38
        W.c r54 = r53.f9699c;     // Catch: Throwable -> L38
        monitor-exit(r42);
        kotlin.jvm.internal.l.d(r54);
        W.f r7 = r54.m();
        r7.subList(r12, r22).retainAll(r14);
        W.c r72 = r7.k();
        if (kotlin.jvm.internal.l.c(r72, r54) == true) goto L31;
        p r55 = r02.f9702a;
        kotlin.jvm.internal.l.e(r55, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        Object r10 = m.f9689b;
        monitor-enter(r10);
        AbstractC0782g r11 = m.k();     // Catch: Throwable -> L25
        p r56 = (p) m.x(r55, r02, r11);     // Catch: Throwable -> L25
        monitor-enter(r42);     // Catch: Throwable -> L25
        int r122 = r56.f9700d;     // Catch: Throwable -> L17
        if (r122 != r6) goto L19;
        r56.f9699c = r72;     // Catch: Throwable -> L17
        r56.f9700d = r122 + 1;     // Catch: Throwable -> L17
        r56.f9701e++;
        boolean r57 = true;
    L20:
        monitor-exit(r42);     // Catch: Throwable -> L25
        monitor-exit(r10);
        m.o(r11, r02);
        if (r57 == false) goto L3;
    L19:
        r57 = false;
        goto L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L31:
        int r33 = r32 - r02.size();
        if (r33 <= 0) goto L34;
        this.f9641c = this.f9639a.m();
        this.f9642d -= r33;
    L34:
        if (r33 <= 0) goto L37;
        return true;
    L37:
        return false;
    L38:
        th = move-exception;
        throw th;
    }

    @Override // java.util.List
    public final Object set(int r22, Object r32) {
        r.a(r22, this.f9642d);
        c();
        int r23 = r22 + this.f9640b;
        q r02 = this.f9639a;
        Object r24 = r02.set(r23, r32);
        this.f9641c = r02.m();
        return r24;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f9642d;
    }

    @Override // java.util.List
    public final List subList(int r32, int r42) {
        if (r32 < 0) goto L7;
        if (r32 > r42) goto L7;
        if (r42 > this.f9642d) goto L7;
        boolean r02 = true;
    L8:
        if (r02 == false) goto L11;
        c();
        int r12 = this.f9640b;
        int r33 = r32 + r12;
        int r43 = r42 + r12;
        return new C0773C(this.f9639a, r33, r43);
    L11:
        C0464d.U("fromIndex or toIndex are out of bounds");
        throw null;
    L7:
        r02 = false;
        goto L8
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r22) {
        c();
        kotlin.jvm.internal.v r02 = new kotlin.jvm.internal.v();
        r02.f12979a = r22 - 1;
        return new C0772B(r02, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return kotlin.jvm.internal.k.b(this, r12);
    }

    @Override // java.util.List
    public final boolean addAll(int r32, Collection r42) {
        c();
        int r33 = r32 + this.f9640b;
        q r02 = this.f9639a;
        boolean r34 = r02.addAll(r33, r42);
        if (r34 == false) goto L5;
        int r12 = this.f9642d;
        this.f9642d = r42.size() + r12;
        this.f9641c = r02.m();
    L5:
        return r34;
    }

    @Override // java.util.List
    public final Object remove(int r32) {
        c();
        int r02 = this.f9640b + r32;
        q r33 = this.f9639a;
        Object r03 = r33.remove(r02);
        this.f9642d--;
        this.f9641c = r33.m();
        return r03;
    }

    @Override // java.util.List
    public final void add(int r22, Object r32) {
        c();
        int r02 = this.f9640b + r22;
        q r23 = this.f9639a;
        r23.add(r02, r32);
        this.f9642d++;
        this.f9641c = r23.m();
    }
}
