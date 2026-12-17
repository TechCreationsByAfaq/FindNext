package r;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import s.AbstractC1670a;
import s.C1671b;
import s.C1672c;

/* renamed from: r.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1606o {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final C1671b lock;
    private final C1672c map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public C1606o(int r12) {
        this.maxSize = r12;
        if (r12 <= 0) goto L6;
        this.map = new C1672c();
        this.lock = new C1671b();
        return;
    L6:
        AbstractC1670a.c("maxSize <= 0");
        throw null;
    }

    public final int a(Object r32, Object r42) {
        int r02 = sizeOf(r32, r42);
        if (r02 < 0) goto L5;
        return r02;
    L5:
        String r33 = "Negative size: " + r32 + '=' + r42;
        kotlin.jvm.internal.l.g(r33, "message");
        throw new IllegalStateException(r33);
    }

    public Object create(Object r22) {
        kotlin.jvm.internal.l.g(r22, "key");
        return null;
    }

    public final int createCount() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.createCount;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public void entryRemoved(boolean r12, Object r22, Object r32, Object r42) {
        kotlin.jvm.internal.l.g(r22, "key");
        kotlin.jvm.internal.l.g(r32, "oldValue");
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.evictionCount;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final Object get(Object r6) {
        kotlin.jvm.internal.l.g(r6, "key");
        C1671b r02 = this.lock;
        monitor-enter(r02);
        C1672c r12 = this.map;     // Catch: Throwable -> L9
        r12.getClass();     // Catch: Throwable -> L9
        Object r13 = r12.f15423a.get(r6);     // Catch: Throwable -> L9
        if (r13 == null) goto L11;
        this.hitCount++;
        monitor-exit(r02);
        return r13;
    L11:
        this.missCount++;
        monitor-exit(r02);
        Object r03 = create(r6);
        if (r03 != null) goto L17;
        return null;
    L17:
        C1671b r14 = this.lock;
        monitor-enter(r14);
        this.createCount++;
        Object r22 = this.map.f15423a.put(r6, r03);     // Catch: Throwable -> L22
        if (r22 == null) goto L24;
        this.map.f15423a.put(r6, r22);     // Catch: Throwable -> L22
    L25:
        monitor-exit(r14);
        if (r22 == null) goto L28;
        entryRemoved(false, r6, r03, r22);
        return r22;
    L28:
        trimToSize(this.maxSize);
        return r03;
    L24:
        this.size += a(r6, r03);
    L22:
        th = move-exception;
        throw th;
    L9:
        th = move-exception;
        throw th;
    }

    public final int hitCount() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.hitCount;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final int maxSize() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.maxSize;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final int missCount() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.missCount;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final Object put(Object r52, Object r6) {
        kotlin.jvm.internal.l.g(r52, "key");
        kotlin.jvm.internal.l.g(r6, "value");
        C1671b r02 = this.lock;
        monitor-enter(r02);
        this.putCount++;
        this.size += a(r52, r6);
        Object r12 = this.map.f15423a.put(r52, r6);     // Catch: Throwable -> L8
        if (r12 == null) goto L10;
        this.size -= a(r52, r12);
    L10:
        monitor-exit(r02);
        if (r12 == null) goto L13;
        entryRemoved(false, r52, r12, r6);
    L13:
        trimToSize(this.maxSize);
        return r12;
    L8:
        th = move-exception;
        throw th;
    }

    public final int putCount() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.putCount;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final Object remove(Object r52) {
        kotlin.jvm.internal.l.g(r52, "key");
        C1671b r02 = this.lock;
        monitor-enter(r02);
        C1672c r12 = this.map;     // Catch: Throwable -> L8
        r12.getClass();     // Catch: Throwable -> L8
        Object r13 = r12.f15423a.remove(r52);     // Catch: Throwable -> L8
        if (r13 == null) goto L10;
        this.size -= a(r52, r13);
    L10:
        monitor-exit(r02);
        if (r13 == null) goto L13;
        entryRemoved(false, r52, r13, null);
    L13:
        return r13;
    L8:
        th = move-exception;
        throw th;
    }

    public void resize(int r22) {
        if (r22 <= 0) goto L4;
        boolean r02 = true;
    L5:
        if (r02 == false) goto L15;
        C1671b r03 = this.lock;
        monitor-enter(r03);
        this.maxSize = r22;     // Catch: Throwable -> L12
        monitor-exit(r03);
        trimToSize(r22);
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        AbstractC1670a.c("maxSize <= 0");
        throw null;
    L4:
        r02 = false;
        goto L5
    }

    public final int size() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        int r12 = this.size;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public int sizeOf(Object r22, Object r32) {
        kotlin.jvm.internal.l.g(r22, "key");
        kotlin.jvm.internal.l.g(r32, "value");
        return 1;
    }

    public final Map<Object, Object> snapshot() {
        C1671b r02 = this.lock;
        monitor-enter(r02);
        Set r22 = this.map.f15423a.entrySet();     // Catch: Throwable -> L9
        kotlin.jvm.internal.l.f(r22, "map.entries");     // Catch: Throwable -> L9
        LinkedHashMap r12 = new LinkedHashMap(r22.size());     // Catch: Throwable -> L9
        Set r23 = this.map.f15423a.entrySet();     // Catch: Throwable -> L9
        kotlin.jvm.internal.l.f(r23, "map.entries");     // Catch: Throwable -> L9
        Iterator r24 = r23.iterator();     // Catch: Throwable -> L9
    L5:
        if (r24.hasNext() == false) goto L11;
        Map.Entry r32 = (Map.Entry) r24.next();     // Catch: Throwable -> L9
        r12.put(r32.getKey(), r32.getValue());     // Catch: Throwable -> L9
        goto L5
    L11:
        monitor-exit(r02);
        return r12;
    L9:
        th = move-exception;
        throw th;
    }

    public String toString() {
        C1671b r12 = this.lock;
        monitor-enter(r12);
        int r22 = this.hitCount;     // Catch: Throwable -> L7
        int r32 = this.missCount + r22;     // Catch: Throwable -> L7
        if (r32 == 0) goto L9;
        int r23 = (r22 * 100) / r32;     // Catch: Throwable -> L7
    L10:
        String r02 = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + r23 + "%]";     // Catch: Throwable -> L7
        monitor-exit(r12);
        return r02;
    L9:
        r23 = 0;
    L7:
        th = move-exception;
        throw th;
    }

    public void trimToSize(int r8) {
    L2:
        C1671b r02 = this.lock;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.size >= 0) goto L7;
    L14:
        boolean r12 = false;
    L15:
        if (r12 == false) goto L41;
        if (this.size <= r8) goto L38;
        if (this.map.f15423a.isEmpty() == true) goto L38;
        Set r13 = this.map.f15423a.entrySet();     // Catch: Throwable -> L11
        kotlin.jvm.internal.l.f(r13, "map.entries");     // Catch: Throwable -> L11
        Set r14 = r13;     // Catch: Throwable -> L11
        if ((r14 instanceof List) == false) goto L27;
        List r15 = (List) r14;     // Catch: Throwable -> L11
        if (r15.isEmpty() == false) goto L26;
    L25:
        Object r16 = null;
    L31:
        Map.Entry r17 = (Map.Entry) r16;     // Catch: Throwable -> L11
        if (r17 == null) goto L33;
        Object r22 = r17.getKey();     // Catch: Throwable -> L11
        Object r18 = r17.getValue();     // Catch: Throwable -> L11
        C1672c r42 = this.map;     // Catch: Throwable -> L11
        r42.getClass();     // Catch: Throwable -> L11
        kotlin.jvm.internal.l.g(r22, "key");     // Catch: Throwable -> L11
        r42.f15423a.remove(r22);     // Catch: Throwable -> L11
        this.size -= a(r22, r18);
        this.evictionCount++;
        monitor-exit(r02);
        entryRemoved(true, r22, r18, null);
        goto L2
    L33:
        monitor-exit(r02);
        return;
    L26:
        r16 = r15.get(0);     // Catch: Throwable -> L11
        goto L31
    L27:
        Iterator r19 = r14.iterator();     // Catch: Throwable -> L11
        if (r19.hasNext() == false) goto L25;
        r16 = r19.next();     // Catch: Throwable -> L11
    L38:
        monitor-exit(r02);
        return;
    L41:
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L11
    L7:
        if (this.map.f15423a.isEmpty() == true) goto L9;
    L13:
        r12 = true;
        goto L15
    L9:
        if (this.size != 0) goto L14;
        goto L14
    }
}
