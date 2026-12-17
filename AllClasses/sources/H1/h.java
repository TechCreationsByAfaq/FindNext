package H1;

import D1.C0146c;
import D1.m0;
import a.AbstractC0552a;
import androidx.datastore.preferences.protobuf.AbstractC0680v;
import androidx.datastore.preferences.protobuf.AbstractC0682x;
import androidx.datastore.preferences.protobuf.C0666g;
import androidx.datastore.preferences.protobuf.C0671l;
import androidx.datastore.preferences.protobuf.C0684z;
import androidx.datastore.preferences.protobuf.InterfaceC0681w;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;
import p5.AbstractC1557w;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f2773a = null;

    static {
        f2773a = new h();
    }

    public final b a(FileInputStream r7) {
        G1.d r72 = G1.d.q(r7);     // Catch: C0684z -> L35
        b r22 = new b(false);
        f[] r12 = (f[]) Arrays.copyOf(new f[0], 0);
        l.g(r12, "pairs");
        r22.b();
        if (r12.length > 0) goto L33;
        Map r73 = r72.o();
        l.f(r73, "preferencesProto.preferencesMap");
        Iterator r74 = r73.entrySet().iterator();
    L7:
        if (r74.hasNext() == false) goto L32;
        Map.Entry r02 = (Map.Entry) r74.next();
        String r13 = (String) r02.getKey();
        G1.h r03 = (G1.h) r02.getValue();
        l.f(r13, "name");
        l.f(r03, "value");
        int r32 = r03.E();
        if (r32 != 0) goto L11;
        int r33 = -1;
    L12:
        switch(r33) {
            case -1: goto L30;
            case 0: goto L14;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            case 4: goto L25;
            case 5: goto L24;
            case 6: goto L23;
            case 7: goto L22;
            case 8: goto L17;
            case 9: goto L16;
            default: goto L14;
        };
    L14:
        throw new I0.f();
    L16:
        throw new C0146c("Value not set.", null);
    L22:
        e r14 = AbstractC0552a.X(r13);
        InterfaceC0681w r04 = r03.D().p();
        l.f(r04, "value.stringSet.stringsList");
        r22.e(r14, AbstractC1545k.N0(r04));
        goto L7
    L23:
        e r34 = new e(r13);
        String r05 = r03.C();
        l.f(r05, "value.string");
        r22.e(r34, r05);
        goto L7
    L24:
        r22.e(new e(r13), Long.valueOf(r03.B()));
        goto L7
    L25:
        r22.e(new e(r13), Integer.valueOf(r03.A()));
        goto L7
    L26:
        r22.e(new e(r13), Double.valueOf(r03.y()));
        goto L7
    L27:
        r22.e(new e(r13), Float.valueOf(r03.z()));
        goto L7
    L28:
        r22.e(new e(r13), Boolean.valueOf(r03.v()));
        goto L7
    L30:
        throw new C0146c("Value case is null.", null);
    L17:
        e r35 = new e(r13);
        C0666g r06 = r03.w();
        int r15 = r06.size();
        if (r15 != 0) goto L20;
        byte[] r07 = AbstractC0682x.f9306b;
    L21:
        l.f(r07, "value.bytes.toByteArray()");
        r22.e(r35, r07);
        goto L7
    L20:
        byte[] r52 = new byte[r15];
        r06.e(r52, r15);
        r07 = r52;
        goto L21
    L11:
        r33 = g.f2772a[AbstractC1756i.e(r32)];
        goto L12
    L32:
        return new b(AbstractC1557w.d0(r22.a()), true);
    L33:
        f r75 = r12[0];
        throw null;
    L35:
        e = move-exception;
        throw new C0146c("Unable to parse preferences proto.", e);
    }

    public final void b(Object r7, m0 r8) {
        Map r72 = ((b) r7).a();
        G1.b r02 = G1.d.p();
        Iterator r73 = r72.entrySet().iterator();
    L4:
        if (r73.hasNext() == false) goto L32;
        Map.Entry r12 = (Map.Entry) r73.next();
        e r22 = (e) r12.getKey();
        Object r13 = r12.getValue();
        String r23 = r22.f2771a;
        if ((r13 instanceof Boolean) == false) goto L9;
        G1.g r32 = G1.h.F();
        boolean r14 = ((Boolean) r13).booleanValue();
        r32.d();
        G1.h.s((G1.h) r32.f9293b, r14);
        AbstractC0680v r15 = r32.a();
    L29:
        r02.getClass();
        r23.getClass();
        r02.d();
        G1.d.n((G1.d) r02.f9293b).put(r23, (G1.h) r15);
        goto L4
    L9:
        if ((r13 instanceof Float) == false) goto L12;
        G1.g r33 = G1.h.F();
        float r16 = ((Number) r13).floatValue();
        r33.d();
        G1.h.t((G1.h) r33.f9293b, r16);
        r15 = r33.a();
        goto L29
    L12:
        if ((r13 instanceof Double) == false) goto L15;
        G1.g r34 = G1.h.F();
        double r42 = ((Number) r13).doubleValue();
        r34.d();
        G1.h.q((G1.h) r34.f9293b, r42);
        r15 = r34.a();
        goto L29
    L15:
        if ((r13 instanceof Integer) == false) goto L18;
        G1.g r35 = G1.h.F();
        int r17 = ((Number) r13).intValue();
        r35.d();
        G1.h.u((G1.h) r35.f9293b, r17);
        r15 = r35.a();
        goto L29
    L18:
        if ((r13 instanceof Long) == false) goto L21;
        G1.g r36 = G1.h.F();
        long r43 = ((Number) r13).longValue();
        r36.d();
        G1.h.n((G1.h) r36.f9293b, r43);
        r15 = r36.a();
        goto L29
    L21:
        if ((r13 instanceof String) == false) goto L24;
        G1.g r37 = G1.h.F();
        r37.d();
        G1.h.o((G1.h) r37.f9293b, (String) r13);
        r15 = r37.a();
        goto L29
    L24:
        if ((r13 instanceof Set) == false) goto L27;
        G1.g r38 = G1.h.F();
        G1.e r44 = G1.f.q();
        l.e(r13, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        r44.d();
        G1.f.n((G1.f) r44.f9293b, (Set) r13);
        r38.d();
        G1.h.p((G1.h) r38.f9293b, (G1.f) r44.a());
        r15 = r38.a();
        goto L29
    L27:
        if ((r13 instanceof byte[]) == false) goto L31;
        G1.g r39 = G1.h.F();
        byte[] r18 = (byte[]) r13;
        C0666g r45 = C0666g.f9239c;
        C0666g r19 = C0666g.d(r18, 0, r18.length);
        r39.d();
        G1.h.r((G1.h) r39.f9293b, r19);
        r15 = r39.a();
        goto L29
    L31:
        throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(r13.getClass().getName()));
    L32:
        G1.d r74 = (G1.d) r02.a();
        int r03 = r74.a(null);
        Logger r110 = C0671l.j;
        if (r03 <= 4096) goto L35;
        r03 = 4096;
    L35:
        C0671l r111 = new C0671l(r8, r03);
        r74.b(r111);
        if (r111.f9268h <= 0) goto L49;
        r111.B0();
        return;
    }
}
