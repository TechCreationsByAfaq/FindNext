package e5;

import c5.C0813a;
import c5.InterfaceC0821i;
import j5.C1233a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.AbstractC1379b;

/* loaded from: classes.dex */
public abstract class Y1 implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0813a f11559a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C0813a f11560b = null;

    static {
        f11559a = new C0813a("io.grpc.internal.GrpcAttributes.securityLevel");
        f11560b = new C0813a("io.grpc.internal.GrpcAttributes.clientEagAttrs");
    }

    public static B0 n() {
        if (C1087v1.f11827e != null) goto L7;
        return new C1087v1();
    L7:
        return new x2.i(14);
    }

    public static Set o(Map r7, String r8) {
        List r72 = AbstractC1089w0.c(r7, r8);
        if (r72 != null) goto L6;
        return null;
    L6:
        EnumSet r82 = EnumSet.noneOf(c5.i0.class);
        Iterator r73 = r72.iterator();
    L8:
        if (r73.hasNext() == false) goto L29;
        Object r02 = r73.next();
        if ((r02 instanceof Double) == false) goto L20;
        Double r12 = (Double) r02;
        int r22 = r12.intValue();
        boolean r42 = false;
        if (r22 != r12.doubleValue()) goto L14;
        boolean r32 = true;
    L15:
        I2.b.W(r02, "Status code %s is not integral", r32);
        c5.i0 r23 = c5.j0.c(r22).f9995a;
        if (r23.f9980a != r12.intValue()) goto L18;
        r42 = true;
    L18:
        I2.b.W(r02, "Status code %s is not valid", r42);
    L22:
        r82.add(r23);
        goto L8
    L14:
        r32 = false;
        goto L15
    L20:
        if ((r02 instanceof String) == false) goto L27;
        r23 = c5.i0.valueOf((String) r02);     // Catch: IllegalArgumentException -> L23
    L23:
        e = move-exception;
        throw new I0.f("Status code " + r02 + " is not valid", e);
    L27:
        throw new I0.f("Can not convert status code " + r02 + " to Status.Code, because its type is " + r02.getClass());
    L29:
        return Collections.unmodifiableSet(r82);
    }

    public static List p(Map r32) {
        ArrayList r02 = new ArrayList();
        if (r32.containsKey("loadBalancingConfig") == false) goto L10;
        List r12 = AbstractC1089w0.c(r32, "loadBalancingConfig");
        if (r12 != null) goto L7;
        r12 = null;
    L8:
        r02.addAll(r12);
        goto L10
    L7:
        AbstractC1089w0.a(r12);
    L10:
        if (r02.isEmpty() == false) goto L15;
        String r33 = AbstractC1089w0.h(r32, "loadBalancingPolicy");
        if (r33 == null) goto L15;
        r02.add(Collections.singletonMap(r33.toLowerCase(Locale.ROOT), Collections.emptyMap()));
    L15:
        return Collections.unmodifiableList(r02);
    }

    public static c5.c0 t(List r42, c5.O r52) {
        ArrayList r02 = new ArrayList();
        Iterator r43 = r42.iterator();
    L4:
        if (r43.hasNext() == false) goto L17;
        W1 r12 = (W1) r43.next();
        String r22 = r12.f11546a;
        c5.N r32 = r52.c(r22);
        if (r32 != null) goto L9;
        r02.add(r22);
        goto L4
    L9:
        if (r02.isEmpty() == true) goto L11;
        Logger.getLogger(Y1.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", r02);
    L11:
        c5.c0 r44 = r32.c(r12.f11547b);
        if (r44.f9942a == null) goto L15;
        return r44;
    L15:
        return new c5.c0(new X1(r32, r44.f9943b));
    L17:
        return new c5.c0(c5.j0.g.g("None of " + r02 + " specified by Service Config are available."));
    }

    public static List u(List r42) {
        if (r42 != null) goto L5;
        return null;
    L5:
        ArrayList r02 = new ArrayList();
        Iterator r43 = r42.iterator();
    L7:
        if (r43.hasNext() == false) goto L14;
        Map r12 = (Map) r43.next();
        if (r12.size() != 1) goto L12;
        String r22 = (String) ((Map.Entry) r12.entrySet().iterator().next()).getKey();
        r02.add(new W1(AbstractC1089w0.g(r12, r22), r22));
        goto L7
    L12:
        throw new RuntimeException("There are " + r12.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + r12);
    L14:
        return Collections.unmodifiableList(r02);
    }

    @Override // e5.d2
    public void a(InterfaceC0821i r22) {
        ((AbstractC1029c) this).f11613d.a(r22);
    }

    @Override // e5.d2
    public void c(int r42) {
        f5.j r02 = ((f5.k) this).f12037n;
        r02.getClass();
        AbstractC1379b.b();
        I1.h r12 = new I1.h(r02, r42, 2);
        Object r43 = r02.f12029w;
        monitor-enter(r43);
        r12.run();     // Catch: Throwable -> L7
        monitor-exit(r43);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // e5.d2
    public void flush() {
        InterfaceC1024a0 r02 = ((AbstractC1029c) this).f11613d;
        if (r02.c() == true) goto L6;
        r02.flush();
        return;
    }

    @Override // e5.d2
    public void k() {
        f5.j r02 = ((f5.k) this).f12037n;
        C1028b1 r12 = r02.f11578d;
        r12.f11589a = r02;
        r02.f11575a = r12;
    }

    @Override // e5.d2
    public void l(C1233a r22) {
    L7:
        th = move-exception;
        AbstractC1033d0.b(r22);
        throw th;
    L3:
        if (((AbstractC1029c) this).f11613d.c() == true) goto L5;
        ((AbstractC1029c) this).f11613d.d(r22);     // Catch: Throwable -> L7
    L5:
        AbstractC1033d0.b(r22);
    }

    public abstract int q();

    public abstract boolean r(V1 r12);

    public abstract void s(V1 r12);
}
