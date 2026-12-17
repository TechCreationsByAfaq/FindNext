package c0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class t implements y, Map, C5.e {

    /* renamed from: a, reason: collision with root package name */
    public s f9707a;

    /* renamed from: b, reason: collision with root package name */
    public final n f9708b;

    /* renamed from: c, reason: collision with root package name */
    public final n f9709c;

    /* renamed from: d, reason: collision with root package name */
    public final n f9710d;

    public t() {
        X.c r02 = X.c.f7222c;
        s r12 = new s(r02);
        if (m.f9688a.get() == null) goto L5;
        s r22 = new s(r02);
        r22.f9634a = 1;
        r12.f9635b = r22;
    L5:
        this.f9707a = r12;
        this.f9708b = new n(this, 0);
        this.f9709c = new n(this, 1);
        this.f9710d = new n(this, 2);
    }

    public final s b() {
        s r02 = this.f9707a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (s) m.u(r02, this);
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f9707a;
    }

    @Override // java.util.Map
    public final void clear() {
        s r02 = this.f9707a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        s r03 = (s) m.i(r02);
        X.c r12 = X.c.f7222c;
        if (r12 == r03.f9705c) goto L19;
        s r04 = this.f9707a;
        kotlin.jvm.internal.l.e(r04, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r22 = m.f9689b;
        monitor-enter(r22);
        AbstractC0782g r32 = m.k();     // Catch: Throwable -> L12
        s r05 = (s) m.x(r04, this, r32);     // Catch: Throwable -> L12
        Object r42 = r.f9704b;     // Catch: Throwable -> L12
        monitor-enter(r42);     // Catch: Throwable -> L12
        r05.f9705c = r12;     // Catch: Throwable -> L14
        r05.f9706d++;
        monitor-exit(r42);     // Catch: Throwable -> L12
        monitor-exit(r22);
        m.o(r32, this);
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r22) {
        return b().f9705c.containsKey(r22);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r22) {
        return b().f9705c.containsValue(r22);
    }

    @Override // c0.y
    public final /* synthetic */ AbstractC0771A e(AbstractC0771A r12, AbstractC0771A r22, AbstractC0771A r32) {
        return null;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f9708b;
    }

    @Override // java.util.Map
    public final Object get(Object r22) {
        return b().f9705c.get(r22);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return b().f9705c.isEmpty();
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f9707a = (s) r22;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f9709c;
    }

    @Override // java.util.Map
    public final Object put(Object r9, Object r10) {
    L2:
        Object r02 = r.f9704b;
        monitor-enter(r02);
        s r12 = this.f9707a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L31
        s r13 = (s) m.i(r12);     // Catch: Throwable -> L31
        V.d r22 = r13.f9705c;     // Catch: Throwable -> L31
        int r14 = r13.f9706d;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r22);
        X.e r32 = (X.e) r22.i();
        Object r42 = r32.put(r9, r10);
        V.d r33 = r32.a();
        if (kotlin.jvm.internal.l.c(r33, r22) == true) goto L30;
        s r23 = this.f9707a;
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L24
        s r24 = (s) m.x(r23, this, r6);     // Catch: Throwable -> L24
        monitor-enter(r02);     // Catch: Throwable -> L24
        int r7 = r24.f9706d;     // Catch: Throwable -> L16
        if (r7 != r14) goto L18;
        r24.f9705c = r33;     // Catch: Throwable -> L16
        r24.f9706d = r7 + 1;     // Catch: Throwable -> L16
        boolean r15 = true;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L24
        monitor-exit(r52);
        m.o(r6, this);
        if (r15 == false) goto L2;
    L18:
        r15 = false;
        goto L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L30:
        return r42;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final void putAll(Map r8) {
    L2:
        Object r02 = r.f9704b;
        monitor-enter(r02);
        s r12 = this.f9707a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L31
        s r13 = (s) m.i(r12);     // Catch: Throwable -> L31
        V.d r22 = r13.f9705c;     // Catch: Throwable -> L31
        int r14 = r13.f9706d;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r22);
        X.e r32 = (X.e) r22.i();
        r32.putAll(r8);
        V.d r33 = r32.a();
        if (kotlin.jvm.internal.l.c(r33, r22) == true) goto L30;
        s r23 = this.f9707a;
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r42 = m.f9689b;
        monitor-enter(r42);
        AbstractC0782g r52 = m.k();     // Catch: Throwable -> L24
        s r24 = (s) m.x(r23, this, r52);     // Catch: Throwable -> L24
        monitor-enter(r02);     // Catch: Throwable -> L24
        int r6 = r24.f9706d;     // Catch: Throwable -> L16
        if (r6 != r14) goto L18;
        r24.f9705c = r33;     // Catch: Throwable -> L16
        r24.f9706d = r6 + 1;     // Catch: Throwable -> L16
        boolean r15 = true;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L24
        monitor-exit(r42);
        m.o(r52, this);
        if (r15 == false) goto L2;
        return;
    L18:
        r15 = false;
        goto L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L30:
        return;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final Object remove(Object r9) {
    L2:
        Object r02 = r.f9704b;
        monitor-enter(r02);
        s r12 = this.f9707a;     // Catch: Throwable -> L31
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L31
        s r13 = (s) m.i(r12);     // Catch: Throwable -> L31
        V.d r22 = r13.f9705c;     // Catch: Throwable -> L31
        int r14 = r13.f9706d;     // Catch: Throwable -> L31
        monitor-exit(r02);
        kotlin.jvm.internal.l.d(r22);
        V.c r32 = r22.i();
        Object r42 = r32.remove(r9);
        V.d r33 = r32.a();
        if (kotlin.jvm.internal.l.c(r33, r22) == true) goto L30;
        s r23 = this.f9707a;
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r52 = m.f9689b;
        monitor-enter(r52);
        AbstractC0782g r6 = m.k();     // Catch: Throwable -> L24
        s r24 = (s) m.x(r23, this, r6);     // Catch: Throwable -> L24
        monitor-enter(r02);     // Catch: Throwable -> L24
        int r7 = r24.f9706d;     // Catch: Throwable -> L16
        if (r7 != r14) goto L18;
        r24.f9705c = r33;     // Catch: Throwable -> L16
        r24.f9706d = r7 + 1;     // Catch: Throwable -> L16
        boolean r15 = true;
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L24
        monitor-exit(r52);
        m.o(r6, this);
        if (r15 == false) goto L2;
    L18:
        r15 = false;
        goto L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L30:
        return r42;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Map
    public final int size() {
        return b().f9705c.size();
    }

    public final String toString() {
        s r02 = this.f9707a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((s) m.i(r02)).f9705c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f9710d;
    }
}
