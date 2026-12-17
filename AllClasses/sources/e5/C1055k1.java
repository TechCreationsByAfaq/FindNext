package e5;

import B3.RunnableC0078c;
import a.AbstractC0552a;
import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0824l;
import c5.C0830s;
import c5.EnumC0823k;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: e5.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1055k1 extends c5.M {

    /* renamed from: o, reason: collision with root package name */
    public static final Logger f11717o = null;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0816d f11718f;
    public final HashMap g;

    /* renamed from: h, reason: collision with root package name */
    public C1069p0 f11719h;

    /* renamed from: i, reason: collision with root package name */
    public int f11720i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public c5.p0 f11721k;

    /* renamed from: l, reason: collision with root package name */
    public EnumC0823k f11722l;

    /* renamed from: m, reason: collision with root package name */
    public EnumC0823k f11723m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f11724n;

    static {
        f11717o = Logger.getLogger(C1055k1.class.getName());
    }

    public C1055k1(AbstractC0816d r52) {
        this.g = new HashMap();
        boolean r02 = false;
        this.f11720i = 0;
        this.j = true;
        EnumC0823k r22 = EnumC0823k.f10001d;
        this.f11722l = r22;
        this.f11723m = r22;
        Logger r23 = AbstractC1033d0.f11627a;
        String r32 = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        if (r32 != null) goto L6;
        r32 = System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
    L6:
        if (D5.b.E(r32) == false) goto L8;
    L10:
        this.f11724n = r02;
        this.f11718f = r52;
        return;
    L8:
        if (Boolean.parseBoolean(r32) == false) goto L10;
        r02 = true;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c5.M
    public final c5.j0 a(c5.J r7) {
        if (this.f11722l == EnumC0823k.f10002e) goto L5;
        List r02 = r7.f9893a;
        boolean r12 = r02.isEmpty();
        Object r72 = r7.f9894b;
        if (r12 == false) goto L10;
        c5.j0 r73 = c5.j0.f9992n.g("NameResolver returned no usable address. addrs=" + r02 + ", attrs=" + r72);
        c(r73);
        return r73;
    L10:
        Iterator r13 = r02.iterator();
    L12:
        if (r13.hasNext() == false) goto L17;
        if (((C0830s) r13.next()) != null) goto L12;
        c5.j0 r74 = c5.j0.f9992n.g("NameResolver returned address list with null endpoint. addrs=" + r02 + ", attrs=" + r72);
        c(r74);
        return r74;
    L17:
        this.j = true;
        Y2.c r14 = Y2.e.f7457b;
        Y2.b r15 = new Y2.b();
        AbstractC0552a.y(4, "initialCapacity");
        r15.f7450d = new Object[4];
        r15.f7448b = 0;
        r15.f(r02.size());
        if ((r02 instanceof Y2.a) == false) goto L20;
        r15.f7448b = ((Y2.a) r02).c(r15.f7448b, (Object[]) r15.f7450d);
    L24:
        r15.f7449c = true;
        Y2.i r75 = Y2.e.l(r15.f7448b, (Object[]) r15.f7450d);
        C1069p0 r03 = this.f11719h;
        EnumC0823k r16 = EnumC0823k.f9999b;
        if (r03 != null) goto L32;
        C1069p0 r04 = new C1069p0();
        if (r75 == null) goto L29;
        List r32 = r75;
    L30:
        r04.f11753a = r32;
        this.f11719h = r04;
    L46:
        HashMap r33 = this.g;
        HashSet r05 = new HashSet(r33.keySet());
        HashSet r42 = new HashSet();
        Y2.c r76 = r75.m(0);
    L48:
        if (r76.hasNext() == false) goto L50;
        r42.addAll(((C0830s) r76.next()).f10046a);
        goto L48
    L50:
        Iterator r77 = r05.iterator();
    L52:
        if (r77.hasNext() == false) goto L56;
        SocketAddress r22 = (SocketAddress) r77.next();
        if (r42.contains(r22) == true) goto L52;
        ((C1052j1) r33.remove(r22)).f11709a.n();
        goto L52
    L56:
        int r78 = r05.size();
        EnumC0823k r06 = EnumC0823k.f9998a;
        if (r78 == 0) goto L68;
        EnumC0823k r79 = this.f11722l;
        if (r79 == r06) goto L68;
        if (r79 == r16) goto L68;
        EnumC0823k r07 = EnumC0823k.f10001d;
        if (r79 != r07) goto L66;
        i(r07, new C1049i1(this, this));
    L70:
        return c5.j0.f9985e;
    L66:
        if (r79 != EnumC0823k.f10000c) goto L70;
        g();
        e();
    L68:
        this.f11722l = r06;
        i(r06, new C1046h1(c5.I.f9888e));
        g();
        e();
        goto L70
    L29:
        r32 = Collections.emptyList();
        goto L30
    L32:
        if (this.f11722l != r16) goto L42;
        SocketAddress r08 = r03.a();
        C1069p0 r34 = this.f11719h;
        if (r75 == null) goto L36;
        List r43 = r75;
    L37:
        r34.f11753a = r43;
        r34.f11754b = 0;
        r34.f11755c = 0;
        if (this.f11719h.e(r08) == true) goto L40;
        C1069p0 r09 = this.f11719h;
        r09.f11754b = 0;
        r09.f11755c = 0;
        goto L46
    L40:
        return c5.j0.f9985e;
    L36:
        r34.getClass();
        r43 = Collections.emptyList();
        goto L37
    L42:
        if (r75 == null) goto L44;
        List r35 = r75;
    L45:
        r03.f11753a = r35;
        r03.f11754b = 0;
        r03.f11755c = 0;
        goto L46
    L44:
        r35 = Collections.emptyList();
        goto L45
    L20:
        Iterator r010 = r02.iterator();
    L22:
        if (r010.hasNext() == false) goto L24;
        r15.d(r010.next());
        goto L22
    L5:
        return c5.j0.f9990l.g("Already shut down");
    }

    @Override // c5.M
    public final void c(c5.j0 r42) {
        HashMap r02 = this.g;
        Iterator r12 = r02.values().iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        ((C1052j1) r12.next()).f11709a.n();
        goto L4
    L6:
        r02.clear();
        i(EnumC0823k.f10000c, new C1046h1(c5.I.a(r42)));
    }

    @Override // c5.M
    public final void e() {
        C1069p0 r22 = this.f11719h;
        if (r22 != null) goto L5;
        return;
    L5:
        if (r22.c() == true) goto L7;
        return;
    L7:
        if (this.f11722l == EnumC0823k.f10002e) goto L50;
        SocketAddress r23 = this.f11719h.a();
        HashMap r32 = this.g;
        boolean r42 = r32.containsKey(r23);
        Logger r52 = f11717o;
        if (r42 == false) goto L12;
        final AbstractC0834w r02 = ((C1052j1) r32.get(r23)).f11709a;
    L25:
        int r43 = ((C1052j1) r32.get(r23)).f11710b.ordinal();
        if (r43 == 0) goto L37;
        if (r43 != 1) goto L29;
        r52.warning("Requesting a connection even though we have a READY subchannel");
        return;
    L29:
        if (r43 != 2) goto L31;
        this.f11719h.b();
        e();
        return;
    L31:
        if (r43 != 3) goto L48;
        r02.m();
        C1052j1.a((C1052j1) r32.get(r23), EnumC0823k.f9998a);
        h();
        return;
    L48:
        return;
    L37:
        if (this.f11724n == false) goto L39;
        h();
        return;
    L39:
        r02.m();
        return;
    L12:
        C1043g1 r44 = new C1043g1(this);
        c5.H r6 = c5.H.d();
        C0830s[] r8 = {new C0830s(r23)};
        AbstractC0552a.y(1, "arraySize");
        long r11 = (1 + 5) + 0;
        if (r11 <= 2147483647L) goto L16;
        int r03 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L19:
        ArrayList r7 = new ArrayList(r03);
        Collections.addAll(r7, r8);
        r6.e(r7);
        r6.a(r44);
        r02 = this.f11718f.h(r6.b());
        if (r02 == null) goto L41;
        C1052j1 r62 = new C1052j1(r02, r44);
        r44.f11676b = r62;
        r32.put(r23, r62);
        if (r02.c().f9927a.get(c5.M.f9898d) != null) goto L24;
        r44.f11675a = C0824l.a(EnumC0823k.f9999b);
    L24:
        r02.o(new C1040f1(this, r02));
        goto L25
    L41:
        r52.warning("Was not able to create subchannel for " + r23);
        throw new IllegalStateException("Can't create subchannel");
    L16:
        if (r11 >= (-2147483648L)) goto L18;
        r03 = Integer.MIN_VALUE;
        goto L19
    L18:
        r03 = (int) r11;
        goto L19
    }

    @Override // c5.M
    public final void f() {
        Level r02 = Level.FINE;
        HashMap r12 = this.g;
        Integer r22 = Integer.valueOf(r12.size());
        f11717o.log(r02, "Shutting down, currently have {} subchannels created", r22);
        EnumC0823k r03 = EnumC0823k.f10002e;
        this.f11722l = r03;
        this.f11723m = r03;
        g();
        Iterator r04 = r12.values().iterator();
    L4:
        if (r04.hasNext() == false) goto L6;
        ((C1052j1) r04.next()).f11709a.n();
        goto L4
    L6:
        r12.clear();
    }

    public final void g() {
        c5.p0 r02 = this.f11721k;
        if (r02 == null) goto L6;
        r02.c();
        this.f11721k = null;
        return;
    }

    public final void h() {
        if (this.f11724n == false) goto L13;
        c5.p0 r02 = this.f11721k;
        if (r02 == null) goto L11;
        c5.o0 r03 = (c5.o0) r02.f10032b;
        if (r03.f10023c == true) goto L11;
        if (r03.f10022b == true) goto L11;
        return;
    L11:
        AbstractC0816d r04 = this.f11718f;
        this.f11721k = r04.l().c(new RunnableC0078c(this, 15), 250, TimeUnit.MILLISECONDS, r04.j());
        return;
    }

    public final void i(EnumC0823k r22, c5.K r32) {
        if (r22 == this.f11723m) goto L5;
    L9:
        this.f11723m = r22;
        this.f11718f.t(r22, r32);
        return;
    L5:
        if (r22 != EnumC0823k.f10001d) goto L7;
        return;
    L7:
        if (r22 != EnumC0823k.f9998a) goto L9;
    }

    public final void j(C1052j1 r42) {
        EnumC0823k r02 = r42.f11710b;
        EnumC0823k r12 = EnumC0823k.f9999b;
        if (r02 == r12) goto L5;
        return;
    L5:
        C0824l r03 = r42.f11711c.f11675a;
        EnumC0823k r22 = r03.f10006a;
        if (r22 != r12) goto L8;
        i(r12, new E0(c5.I.b(r42.f11709a, null)));
        return;
    L8:
        EnumC0823k r43 = EnumC0823k.f10000c;
        if (r22 != r43) goto L12;
        i(r43, new C1046h1(c5.I.a(r03.f10007b)));
        return;
    L12:
        if (this.f11723m == r43) goto L17;
        i(r22, new C1046h1(c5.I.f9888e));
        return;
    }
}
