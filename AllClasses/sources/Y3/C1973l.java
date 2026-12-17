package y3;

import T3.F;
import T3.H;
import T3.s0;
import T3.t0;
import com.google.protobuf.B;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import v.AbstractC1817x;

/* renamed from: y3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1973l implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17083a;

    /* renamed from: b, reason: collision with root package name */
    public volatile t0 f17084b;

    /* renamed from: c, reason: collision with root package name */
    public t0 f17085c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f17086d;

    public C1973l(t0 r6) {
        this.f17083a = new Object();
        this.f17086d = new HashMap();
        if (r6.R() != 11) goto L5;
        boolean r02 = true;
    L6:
        D5.b.B(r02, "ObjectValues should be backed by a MapValue", new Object[0]);
        D5.b.B(!AbstractC1817x.g(r6), "ServerTimestamps should not be used as an ObjectValue", new Object[0]);
        this.f17084b = r6;
        return;
    L5:
        r02 = false;
        goto L6
    }

    public static H a(t0 r7, C1971j r8, Map r9) {
        t0 r02 = f(r7, r8);
        t0 r12 = AbstractC1976o.f17090a;
        if (r02 != null) goto L5;
    L11:
        F r13 = H.B();
    L12:
        Iterator r92 = r9.entrySet().iterator();
        boolean r22 = false;
    L14:
        if (r92.hasNext() == false) goto L30;
        Map.Entry r32 = (Map.Entry) r92.next();
        String r42 = (String) r32.getKey();
        Object r33 = r32.getValue();
        if ((r33 instanceof Map) == true) goto L17;
        if ((r33 instanceof t0) == true) goto L23;
        r13.getClass();
        r42.getClass();
        if (((H) r13.f10708b).y().containsKey(r42) == false) goto L14;
        if (r33 != null) goto L28;
        boolean r23 = true;
    L29:
        D5.b.B(r23, "Expected entry to be a Map, a Value or null", new Object[0]);
        r13.f();
        H.v((H) r13.f10708b).remove(r42);
    L20:
        r22 = true;
        goto L14
    L28:
        r23 = false;
        goto L29
    L23:
        r13.h((t0) r33, r42);
        goto L20
    L17:
        H r34 = a(r7, (C1971j) r8.a(r42), (Map) r33);
        if (r34 == null) goto L14;
        s0 r24 = t0.T();
        r24.l(r34);
        r13.h((t0) r24.b(), r42);
        goto L20
    L30:
        if (r22 == true) goto L44;
        return null;
    L44:
        return (H) r13.b();
    L5:
        if (r02.R() != 11) goto L11;
        H r03 = r02.N();
        B r14 = (B) r03.j(5);
        if (r14.f10707a.equals(r03) == true) goto L10;
        r14.f();
        B.g(r14.f10708b, r03);
    L10:
        r13 = (F) r14;
        goto L12
    }

    public static z3.f d(H r52) {
        HashSet r02 = new HashSet();
        Iterator r53 = r52.y().entrySet().iterator();
    L4:
        if (r53.hasNext() == false) goto L18;
        Map.Entry r12 = (Map.Entry) r53.next();
        C1971j r32 = new C1971j(Collections.singletonList((String) r12.getKey()));
        t0 r22 = (t0) r12.getValue();
        t0 r42 = AbstractC1976o.f17090a;
        if (r22 == null) goto L16;
        if (r22.R() != 11) goto L16;
        HashSet r13 = d(((t0) r12.getValue()).N()).f17140a;
        if (r13.isEmpty() == true) goto L11;
        Iterator r14 = r13.iterator();
    L14:
        if (r14.hasNext() == false) goto L4;
        r02.add((C1971j) r32.b((C1971j) r14.next()));
        goto L14
    L11:
        r02.add(r32);
    L16:
        r02.add(r32);
        goto L4
    L18:
        return new z3.f(r02);
    }

    public static t0 f(t0 r32, C1971j r42) {
        if (r42.h() == false) goto L5;
        return r32;
    L5:
        int r02 = 0;
    L7:
        if (r02 >= (r42.f17066a.size() - 1)) goto L16;
        r32 = r32.N().z(r42.g(r02));
        t0 r12 = AbstractC1976o.f17090a;
        if (r32 == null) goto L13;
        if (r32.R() != 11) goto L20;
        r02 = r02 + 1;
        goto L7
    L20:
        return null;
    L13:
        return null;
    L16:
        return r32.N().z(r42.f());
    }

    public static C1973l g(Map r42) {
        s0 r12 = t0.T();
        F r22 = H.B();
        r22.f();
        H.v((H) r22.f10708b).putAll(r42);
        r12.j(r22);
        return new C1973l((t0) r12.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.Map] */
    public static void m(HashMap r52, C1971j r6, t0 r7) {
        int r02 = 0;
    L4:
        if (r02 >= (r6.f17066a.size() - 1)) goto L16;
        String r12 = r6.g(r02);
        Object r22 = r52.get(r12);
        if ((r22 instanceof Map) == false) goto L10;
        HashMap r23 = (Map) r22;
    L8:
        r52 = r23;
    L15:
        r02 = r02 + 1;
        goto L4
    L10:
        if ((r22 instanceof t0) == false) goto L14;
        t0 r24 = (t0) r22;
        if (r24.R() != 11) goto L14;
        HashMap r32 = new HashMap(r24.N().y());
        r52.put(r12, r32);
        r52 = r32;
    L14:
        HashMap r25 = new HashMap();
        r52.put(r12, r25);
        r23 = r25;
        goto L8
    L16:
        r52.put(r6.f(), r7);
    }

    public final t0 b() {
        t0 r02 = this.f17084b;
        if (r02 != null) goto L22;
        Object r12 = this.f17083a;
        monitor-enter(r12);
        r02 = this.f17084b;     // Catch: Throwable -> L11
        if (r02 == null) goto L9;
    L18:
        monitor-exit(r12);     // Catch: Throwable -> L11
        goto L22
    L9:
        if (this.f17086d.isEmpty() == false) goto L13;
        r02 = this.f17085c;     // Catch: Throwable -> L11
    L17:
        this.f17084b = r02;     // Catch: Throwable -> L11
        this.f17085c = null;     // Catch: Throwable -> L11
        this.f17086d.clear();     // Catch: Throwable -> L11
        goto L18
    L13:
        H r03 = a(this.f17085c, C1971j.f17076c, this.f17086d);     // Catch: Throwable -> L11
        if (r03 != null) goto L16;
        r02 = this.f17085c;     // Catch: Throwable -> L11
        goto L17
    L16:
        s0 r22 = t0.T();     // Catch: Throwable -> L11
        r22.l(r03);     // Catch: Throwable -> L11
        r02 = (t0) r22.b();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L22:
        return r02;
    }

    public final Object clone() {
        return new C1973l(b());
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof C1973l) == true) goto L8;
        return false;
    L8:
        return AbstractC1976o.e(b(), ((C1973l) r22).b());
    }

    public final t0 h(C1971j r22) {
        return f(b(), r22);
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final void i(t0 r42, C1971j r52) {
        D5.b.B(!r52.h(), "Cannot set field for empty path on ObjectValue", new Object[0]);
        l(r42, r52);
    }

    public final void j(HashMap r52) {
        Iterator r53 = r52.entrySet().iterator();
    L4:
        if (r53.hasNext() == false) goto L9;
        Map.Entry r02 = (Map.Entry) r53.next();
        C1971j r12 = (C1971j) r02.getKey();
        if (r02.getValue() == null) goto L7;
        i((t0) r02.getValue(), r12);
        goto L4
    L7:
        D5.b.B(!r12.h(), "Cannot delete field for empty path on ObjectValue", new Object[0]);
        l(null, r12);
        goto L4
    }

    public final void l(t0 r32, C1971j r42) {
        Object r02 = this.f17083a;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f17084b == null) goto L9;
        this.f17085c = this.f17084b;     // Catch: Throwable -> L7
        this.f17084b = null;     // Catch: Throwable -> L7
    L9:
        m(this.f17086d, r42, r32);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ObjectValue{internalValue=");
        t0 r12 = b();
        t0 r22 = AbstractC1976o.f17090a;
        StringBuilder r23 = new StringBuilder();
        AbstractC1976o.a(r23, r12);
        r02.append(r23.toString());
        r02.append('}');
        return r02.toString();
    }

    public C1973l() {
        s0 r02 = t0.T();
        r02.l(H.w());
        this((t0) r02.b());
    }
}
