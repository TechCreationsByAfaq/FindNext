package c0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p5.AbstractC1545k;
import p5.AbstractC1547m;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class n implements Set, C5.f {

    /* renamed from: a, reason: collision with root package name */
    public final t f9697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9698b;

    public n(t r12, int r22) {
        this.f9698b = r22;
        this.f9697a = r12;
    }

    private final boolean c(Collection r12) {
        Collection r122 = r12;
        int r02 = AbstractC1557w.X(AbstractC1547m.i0(r122));
        if (r02 >= 16) goto L5;
        r02 = 16;
    L5:
        LinkedHashMap r13 = new LinkedHashMap(r02);
        Iterator r123 = r122.iterator();
    L7:
        if (r123.hasNext() == false) goto L9;
        Map.Entry r03 = (Map.Entry) r123.next();
        r13.put(r03.getKey(), r03.getValue());
        goto L7
    L9:
        t r124 = this.f9697a;
        boolean r22 = false;
    L10:
        Object r32 = r.f9704b;
        monitor-enter(r32);
        s r42 = r124.f9707a;     // Catch: Throwable -> L47
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L47
        s r43 = (s) m.i(r42);     // Catch: Throwable -> L47
        V.d r52 = r43.f9705c;     // Catch: Throwable -> L47
        int r44 = r43.f9706d;     // Catch: Throwable -> L47
        monitor-exit(r32);
        kotlin.jvm.internal.l.d(r52);
        V.c r33 = r52.i();
        Iterator r6 = r124.f9708b.iterator();
    L15:
        boolean r8 = true;
        if (((x) r6).hasNext() == false) goto L22;
        Map.Entry r7 = (Map.Entry) ((x) r6).next();
        if (r13.containsKey(r7.getKey()) == false) goto L21;
        if (kotlin.jvm.internal.l.c(r13.get(r7.getKey()), r7.getValue()) == true) goto L15;
    L21:
        r33.remove(r7.getKey());
        r22 = true;
        goto L15
    L22:
        V.d r34 = r33.a();
        if (kotlin.jvm.internal.l.c(r34, r52) == true) goto L46;
        s r53 = r124.f9707a;
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r62 = m.f9689b;
        monitor-enter(r62);
        AbstractC0782g r72 = m.k();     // Catch: Throwable -> L40
        s r54 = (s) m.x(r53, r124, r72);     // Catch: Throwable -> L40
        Object r9 = r.f9704b;     // Catch: Throwable -> L40
        monitor-enter(r9);     // Catch: Throwable -> L40
        int r10 = r54.f9706d;     // Catch: Throwable -> L32
        if (r10 != r44) goto L34;
        r54.f9705c = r34;     // Catch: Throwable -> L32
        r54.f9706d = r10 + 1;     // Catch: Throwable -> L32
    L35:
        monitor-exit(r9);     // Catch: Throwable -> L40
        monitor-exit(r62);
        m.o(r72, r124);
        if (r8 == false) goto L10;
    L34:
        r8 = false;
        goto L35
    L32:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    L46:
        return r22;
    L47:
        th = move-exception;
        throw th;
    }

    private final boolean e(Collection r12) {
        Set r122 = AbstractC1545k.N0(r12);
        t r02 = this.f9697a;
        boolean r22 = false;
    L3:
        Object r32 = r.f9704b;
        monitor-enter(r32);
        s r42 = r02.f9707a;     // Catch: Throwable -> L38
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L38
        s r43 = (s) m.i(r42);     // Catch: Throwable -> L38
        V.d r52 = r43.f9705c;     // Catch: Throwable -> L38
        int r44 = r43.f9706d;     // Catch: Throwable -> L38
        monitor-exit(r32);
        kotlin.jvm.internal.l.d(r52);
        V.c r33 = r52.i();
        Iterator r6 = r02.f9708b.iterator();
    L8:
        boolean r8 = true;
        if (((x) r6).hasNext() == false) goto L13;
        Map.Entry r7 = (Map.Entry) ((x) r6).next();
        if (r122.contains(r7.getKey()) == true) goto L8;
        r33.remove(r7.getKey());
        r22 = true;
        goto L8
    L13:
        V.d r34 = r33.a();
        if (kotlin.jvm.internal.l.c(r34, r52) == true) goto L37;
        s r53 = r02.f9707a;
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r62 = m.f9689b;
        monitor-enter(r62);
        AbstractC0782g r72 = m.k();     // Catch: Throwable -> L31
        s r54 = (s) m.x(r53, r02, r72);     // Catch: Throwable -> L31
        Object r9 = r.f9704b;     // Catch: Throwable -> L31
        monitor-enter(r9);     // Catch: Throwable -> L31
        int r10 = r54.f9706d;     // Catch: Throwable -> L23
        if (r10 != r44) goto L25;
        r54.f9705c = r34;     // Catch: Throwable -> L23
        r54.f9706d = r10 + 1;     // Catch: Throwable -> L23
    L26:
        monitor-exit(r9);     // Catch: Throwable -> L31
        monitor-exit(r62);
        m.o(r72, r02);
        if (r8 == false) goto L3;
    L25:
        r8 = false;
        goto L26
    L23:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    L37:
        return r22;
    L38:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object r22) {
        switch(this.f9698b) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        r.i();
        throw null;
    L6:
        r.i();
        throw null;
    L8:
        Map.Entry r23 = (Map.Entry) r22;
        r.i();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection r12) {
        switch(this.f9698b) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        r.i();
        throw null;
    L6:
        r.i();
        throw null;
    L8:
        r.i();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f9697a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object r32) {
        switch(this.f9698b) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.f9697a.containsValue(r32);
    L7:
        return this.f9697a.containsKey(r32);
    L9:
        if ((r32 instanceof Map.Entry) == true) goto L11;
    L15:
        return false;
    L11:
        if ((r32 instanceof C5.a) == true) goto L13;
    L14:
        Map.Entry r33 = (Map.Entry) r32;
        Object r02 = r33.getKey();
        return kotlin.jvm.internal.l.c(this.f9697a.get(r02), r33.getValue());
    L13:
        if ((r32 instanceof C5.d) == false) goto L15;
        goto L14
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection r42) {
        switch(this.f9698b) {
            case 0: goto L28;
            case 1: goto L16;
            default: goto L4;
        };
    L4:
        Collection r43 = r42;
        if ((r43 instanceof Collection) == true) goto L7;
    L9:
        Iterator r44 = r43.iterator();
    L11:
        if (r44.hasNext() == false) goto L50;
        Object r02 = r44.next();
        if (this.f9697a.containsValue(r02) == true) goto L11;
        return false;
    L50:
        return true;
    L7:
        if (r43.isEmpty() == false) goto L9;
        return true;
    L16:
        Collection r45 = r42;
        if ((r45 instanceof Collection) == true) goto L19;
    L21:
        Iterator r46 = r45.iterator();
    L23:
        if (r46.hasNext() == false) goto L52;
        Object r03 = r46.next();
        if (this.f9697a.containsKey(r03) == true) goto L23;
        return false;
    L52:
        return true;
    L19:
        if (r45.isEmpty() == false) goto L21;
        return true;
    L28:
        Collection r47 = r42;
        if ((r47 instanceof Collection) == true) goto L31;
    L33:
        Iterator r48 = r47.iterator();
    L35:
        if (r48.hasNext() == false) goto L54;
        if (contains((Map.Entry) r48.next()) == true) goto L35;
        return false;
    L54:
        return true;
    L31:
        if (r47.isEmpty() == false) goto L33;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f9697a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch(this.f9698b) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        t r12 = this.f9697a;
        return new x(r12, ((V.b) r12.b().f9705c.entrySet()).iterator(), 2);
    L6:
        t r13 = this.f9697a;
        return new x(r13, ((V.b) r13.b().f9705c.entrySet()).iterator(), 1);
    L8:
        t r14 = this.f9697a;
        return new x(r14, ((V.b) r14.b().f9705c.entrySet()).iterator(), 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r52) {
        switch(this.f9698b) {
            case 0: goto L22;
            case 1: goto L17;
            default: goto L4;
        };
    L4:
        t r02 = this.f9697a;
        Iterator r12 = r02.f9708b.iterator();
    L6:
        if (((x) r12).hasNext() == false) goto L10;
        Object r22 = ((x) r12).next();
        if (kotlin.jvm.internal.l.c(((Map.Entry) r22).getValue(), r52) == false) goto L6;
    L11:
        Map.Entry r23 = (Map.Entry) r22;
        if (r23 == null) goto L14;
        r02.remove(r23.getKey());
        return true;
    L14:
        return false;
    L10:
        r22 = null;
        goto L11
    L17:
        if (this.f9697a.remove(r52) == null) goto L19;
        return true;
    L19:
        return false;
    L22:
        if ((r52 instanceof Map.Entry) == true) goto L24;
    L28:
        boolean r03 = false;
    L29:
        if (r03 == true) goto L32;
        return false;
    L32:
        if (this.f9697a.remove(((Map.Entry) r52).getKey()) != null) goto L34;
        return false;
    L34:
        return true;
    L24:
        if ((r52 instanceof C5.a) == true) goto L26;
    L27:
        r03 = true;
        goto L29
    L26:
        if ((r52 instanceof C5.d) == false) goto L28;
        goto L27
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection r12) {
        switch(this.f9698b) {
            case 0: goto L52;
            case 1: goto L43;
            default: goto L4;
        };
    L4:
        Set r122 = AbstractC1545k.N0(r12);
        t r02 = this.f9697a;
        boolean r22 = false;
    L5:
        Object r32 = r.f9704b;
        monitor-enter(r32);
        s r42 = r02.f9707a;     // Catch: Throwable -> L40
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L40
        s r43 = (s) m.i(r42);     // Catch: Throwable -> L40
        V.d r52 = r43.f9705c;     // Catch: Throwable -> L40
        int r44 = r43.f9706d;     // Catch: Throwable -> L40
        monitor-exit(r32);
        kotlin.jvm.internal.l.d(r52);
        V.c r33 = r52.i();
        Iterator r6 = r02.f9708b.iterator();
    L10:
        boolean r8 = true;
        if (((x) r6).hasNext() == false) goto L15;
        Map.Entry r7 = (Map.Entry) ((x) r6).next();
        if (r122.contains(r7.getValue()) == false) goto L10;
        r33.remove(r7.getKey());
        r22 = true;
        goto L10
    L15:
        V.d r34 = r33.a();
        if (kotlin.jvm.internal.l.c(r34, r52) == true) goto L39;
        s r53 = r02.f9707a;
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r62 = m.f9689b;
        monitor-enter(r62);
        AbstractC0782g r72 = m.k();     // Catch: Throwable -> L33
        s r54 = (s) m.x(r53, r02, r72);     // Catch: Throwable -> L33
        Object r9 = r.f9704b;     // Catch: Throwable -> L33
        monitor-enter(r9);     // Catch: Throwable -> L33
        int r10 = r54.f9706d;     // Catch: Throwable -> L25
        if (r10 != r44) goto L27;
        r54.f9705c = r34;     // Catch: Throwable -> L25
        r54.f9706d = r10 + 1;     // Catch: Throwable -> L25
    L28:
        monitor-exit(r9);     // Catch: Throwable -> L33
        monitor-exit(r62);
        m.o(r72, r02);
        if (r8 == false) goto L5;
    L27:
        r8 = false;
        goto L28
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    L39:
        return r22;
    L40:
        th = move-exception;
        throw th;
    L43:
        Iterator r123 = r12.iterator();
    L44:
        boolean r13 = false;
    L46:
        if (r123.hasNext() == false) goto L51;
        if (this.f9697a.remove(r123.next()) != null) goto L50;
        if (r13 == false) goto L44;
    L50:
        r13 = true;
        goto L46
    L51:
        return r13;
    L52:
        Iterator r124 = r12.iterator();
    L53:
        boolean r14 = false;
    L55:
        if (r124.hasNext() == false) goto L60;
        if (this.f9697a.remove(((Map.Entry) r124.next()).getKey()) != null) goto L59;
        if (r14 == false) goto L53;
    L59:
        r14 = true;
        goto L55
    L60:
        return r14;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection r12) {
        switch(this.f9698b) {
            case 0: goto L46;
            case 1: goto L44;
            default: goto L4;
        };
    L4:
        Set r122 = AbstractC1545k.N0(r12);
        t r02 = this.f9697a;
        boolean r22 = false;
    L5:
        Object r32 = r.f9704b;
        monitor-enter(r32);
        s r42 = r02.f9707a;     // Catch: Throwable -> L40
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");     // Catch: Throwable -> L40
        s r43 = (s) m.i(r42);     // Catch: Throwable -> L40
        V.d r52 = r43.f9705c;     // Catch: Throwable -> L40
        int r44 = r43.f9706d;     // Catch: Throwable -> L40
        monitor-exit(r32);
        kotlin.jvm.internal.l.d(r52);
        V.c r33 = r52.i();
        Iterator r6 = r02.f9708b.iterator();
    L10:
        boolean r8 = true;
        if (((x) r6).hasNext() == false) goto L15;
        Map.Entry r7 = (Map.Entry) ((x) r6).next();
        if (r122.contains(r7.getValue()) == true) goto L10;
        r33.remove(r7.getKey());
        r22 = true;
        goto L10
    L15:
        V.d r34 = r33.a();
        if (kotlin.jvm.internal.l.c(r34, r52) == true) goto L39;
        s r53 = r02.f9707a;
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        Object r62 = m.f9689b;
        monitor-enter(r62);
        AbstractC0782g r72 = m.k();     // Catch: Throwable -> L33
        s r54 = (s) m.x(r53, r02, r72);     // Catch: Throwable -> L33
        Object r9 = r.f9704b;     // Catch: Throwable -> L33
        monitor-enter(r9);     // Catch: Throwable -> L33
        int r10 = r54.f9706d;     // Catch: Throwable -> L25
        if (r10 != r44) goto L27;
        r54.f9705c = r34;     // Catch: Throwable -> L25
        r54.f9706d = r10 + 1;     // Catch: Throwable -> L25
    L28:
        monitor-exit(r9);     // Catch: Throwable -> L33
        monitor-exit(r62);
        m.o(r72, r02);
        if (r8 == false) goto L5;
    L27:
        r8 = false;
        goto L28
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    L39:
        return r22;
    L40:
        th = move-exception;
        throw th;
    L44:
        return e(r12);
    L46:
        return c(r12);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f9697a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.k.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] r12) {
        return kotlin.jvm.internal.k.b(this, r12);
    }
}
