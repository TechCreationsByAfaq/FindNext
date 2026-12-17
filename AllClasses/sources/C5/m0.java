package c5;

import L5.C0;
import Y5.AbstractC0551b;
import a.AbstractC0552a;
import a2.C0620q1;
import android.os.Bundle;
import android.os.Handler;
import c2.C0788c;
import com.google.android.gms.common.api.internal.AbstractC0853m;
import e.C0988a;
import e2.C1010a;
import e2.C1011b;
import e5.AbstractC1033d0;
import e5.C1021B;
import e5.J0;
import e5.N0;
import e5.R0;
import e5.Y1;
import f5.C1116c;
import h5.EnumC1144a;
import i2.C1198a;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import k2.C1262h;
import l5.C1319k;
import l5.C1320l;
import l5.C1321m;
import l5.C1322n;
import l5.C1323o;
import l5.C1328t;
import o1.CallableC1491c;

/* loaded from: classes.dex */
public final class m0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10011a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10012b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10013c;

    /* renamed from: d, reason: collision with root package name */
    public Object f10014d;

    public /* synthetic */ m0() {
        this.f10011a = 9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle r52 = null;
        Object r53 = null;
        SSLSession r54 = null;
        switch(this.f10011a) {
            case 0: goto L191;
            case 1: goto L172;
            case 2: goto L170;
            case 3: goto L168;
            case 4: goto L163;
            case 5: goto L156;
            case 6: goto L202;
            case 7: goto L90;
            case 8: goto L7;
            default: goto L200;
        };
    L7:
        C1328t r55 = (C1328t) this.f10014d;
        r55.f13247l = Long.valueOf(r55.f13245i.e());
        Iterator r56 = ((C1328t) this.f10014d).f13243f.f13217a.values().iterator();
    L9:
        if (r56.hasNext() == false) goto L11;
        C1319k r9 = (C1319k) r56.next();
        p0 r10 = r9.f13213c;
        ((AtomicLong) r10.f10032b).set(0);
        ((AtomicLong) r10.f10033c).set(0);
        p0 r102 = r9.f13212b;
        r9.f13212b = r9.f13213c;
        r9.f13213c = r102;
        goto L9
    L11:
        C1323o r57 = (C1323o) this.f10012b;
        AbstractC0816d r92 = (AbstractC0816d) this.f10013c;
        Y2.c r103 = Y2.e.f7457b;
        Y2.b r104 = new Y2.b();
        AbstractC0552a.y(4, "initialCapacity");
        r104.f7450d = new Object[4];
        r104.f7448b = 0;
        if (r57.f13229e == null) goto L15;
        r104.d(new C1321m(r57, r92, 1));
    L15:
        if (r57.f13230f == null) goto L17;
        r104.d(new C1321m(r57, r92, 0));
    L17:
        r104.f7449c = true;
        Y2.c r58 = Y2.e.l(r104.f7448b, (Object[]) r104.f7450d).m(0);
    L19:
        if (r58.hasNext() == false) goto L74;
        C1321m r93 = (C1321m) r58.next();
        C1328t r105 = (C1328t) this.f10014d;
        C1320l r11 = r105.f13243f;
        long r12 = r105.f13247l.longValue();
        switch(r93.f13218a) {
            case 0: goto L53;
            default: goto L22;
        };
    L22:
        C1323o r106 = r93.f13219b;
        ArrayList r14 = C1328t.h(r11, r106.f13229e.f13224d.intValue());
        int r15 = r14.size();
        C1322n r02 = r106.f13229e;
        if (r15 >= r02.f13223c.intValue()) goto L25;
    L44:
        Y2.c r152 = r58;
    L73:
        r58 = r152;
        goto L19
    L25:
        if (r14.size() == 0) goto L44;
        ArrayList r42 = new ArrayList();
        Iterator r153 = r14.iterator();
    L29:
        if (r153.hasNext() == false) goto L31;
        C1319k r22 = (C1319k) r153.next();
        ArrayList r18 = r42;
        r18.add(Double.valueOf(((AtomicLong) r22.f13213c.f10032b).get() / r22.c()));
        r42 = r18;
        r93 = r93;
        goto L29
    L31:
        ArrayList r32 = r42;
        C1321m r17 = r93;
        Iterator r23 = r32.iterator();
        double r182 = 0.0d;
    L33:
        if (r23.hasNext() == false) goto L35;
        r182 = ((Double) r23.next()).doubleValue() + r182;
        goto L33
    L35:
        double r183 = r182 / r32.size();
        Iterator r24 = r32.iterator();
        double r8 = 0.0d;
    L37:
        if (r24.hasNext() == false) goto L39;
        double r20 = ((Double) r24.next()).doubleValue() - r183;
        r8 = (r20 * r20) + r8;
        goto L37
    L39:
        double r25 = Math.sqrt(r8 / r32.size());
        double r82 = r183 - ((r02.f13221a.intValue() / 1000.0f) * r25);
        Iterator r43 = r14.iterator();
    L41:
        if (r43.hasNext() == false) goto L44;
        C1319k r142 = (C1319k) r43.next();
        if (r11.b() >= r106.f13228d.intValue()) goto L44;
        Iterator r202 = r43;
        Y2.c r154 = r58;
        if ((((AtomicLong) r142.f13213c.f10032b).get() / r142.c()) >= r82) goto L50;
        double r222 = r25;
        C1321m r44 = r17;
        r44.f13220c.n(1, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", new Object[]{r142, Double.valueOf(((AtomicLong) r142.f13213c.f10032b).get() / r142.c()), Double.valueOf(r183), Double.valueOf(r25), Double.valueOf(r82)});
        if (new Random().nextInt(100) >= r02.f13222b.intValue()) goto L51;
        r142.b(r12);
    L51:
        r17 = r44;
        r58 = r154;
        r43 = r202;
        r25 = r222;
        goto L41
    L50:
        r222 = r25;
        r44 = r17;
        goto L51
    L53:
        r152 = r58;
        C1323o r03 = r93.f13219b;
        ArrayList r26 = C1328t.h(r11, r03.f13230f.f13224d.intValue());
        int r33 = r26.size();
        C1322n r59 = r03.f13230f;
        if (r33 < r59.f13223c.intValue()) goto L73;
        if (r26.size() == 0) goto L73;
        Iterator r27 = r26.iterator();
    L60:
        if (r27.hasNext() == false) goto L73;
        C1319k r34 = (C1319k) r27.next();
        if (r11.b() >= r03.f13228d.intValue()) goto L73;
        if (r34.c() < r59.f13224d.intValue()) goto L60;
        if ((((AtomicLong) r34.f13213c.f10033c).get() / r34.c()) <= (r59.f13221a.intValue() / 100.0d)) goto L60;
        r93.f13220c.n(1, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", new Object[]{r34, Double.valueOf(((AtomicLong) r34.f13213c.f10033c).get() / r34.c())});
        if (new Random().nextInt(100) >= r59.f13222b.intValue()) goto L60;
        r34.b(r12);
        goto L60
    L74:
        C1328t r04 = (C1328t) this.f10014d;
        C1320l r28 = r04.f13243f;
        Long r05 = r04.f13247l;
        Iterator r29 = r28.f13217a.values().iterator();
    L76:
        if (r29.hasNext() == false) goto L89;
        C1319k r35 = (C1319k) r29.next();
        if (r35.d() == true) goto L85;
        int r45 = r35.f13215e;
        if (r45 != 0) goto L82;
        int r46 = 0;
    L83:
        r35.f13215e = r46;
        goto L85
    L82:
        r46 = r45 - 1;
    L85:
        if (r35.d() == false) goto L76;
        if (r05.longValue() <= (Math.min(r35.f13211a.f13226b.longValue() * r35.f13215e, Math.max(r35.f13211a.f13226b.longValue(), r35.f13211a.f13227c.longValue())) + r35.f13214d.longValue())) goto L76;
        r35.e();
        goto L76
    L89:
        return;
    L90:
        C1198a r06 = (C1198a) this.f10012b;
        C1011b r210 = (C1011b) this.f10013c;
        String r36 = r210.f11199a;
        C1010a r47 = (C1010a) this.f10014d;
        Logger r510 = C1198a.f12530f;
        f2.g r7 = r06.f12533c.a(r36);     // Catch: Exception -> L94
        if (r7 != null) goto L96;
        String r07 = "Transport backend '" + r36 + "' is not registered";     // Catch: Exception -> L94
        r510.warning(r07);     // Catch: Exception -> L94
        new IllegalArgumentException(r07);     // Catch: Exception -> L94
    L194:
        return;
    L96:
        ((C1262h) r06.f12535e).e(new B.O(r06, r210, ((C0788c) r7).a(r47), 26));     // Catch: Exception -> L94
    L94:
        e = move-exception;
        r510.warning("Error scheduling event " + e.getMessage());
        return;
    L156:
        J0 r08 = (J0) this.f10014d;
        R0 r211 = r08.f11311e;
        if (r08 != r211.f11406A) goto L237;
        K r37 = (K) this.f10012b;
        r211.f11407B = r37;
        r211.f11413H.i(r37);
        EnumC0823k r212 = EnumC0823k.f10002e;
        EnumC0823k r48 = (EnumC0823k) this.f10013c;
        if (r48 == r212) goto L236;
        r08.f11311e.f11420R.n(2, "Entering {0} state with picker: {1}", new Object[]{r48, r37});
        r08.f11311e.f11450u.b(r48);
        return;
    L236:
        return;
    L237:
        return;
    L163:
        R0 r09 = (R0) this.f10014d;
        C0988a r213 = r09.f11450u;
        B3.C r38 = (B3.C) this.f10012b;
        Executor r010 = r09.f11440k;
        EnumC0823k r49 = (EnumC0823k) this.f10013c;
        r213.getClass();
        v0.c.t(r010, "executor");
        v0.c.t(r49, "source");
        C1021B r511 = new C1021B(r38, r010);
        if (((EnumC0823k) r213.f11134b) == r49) goto L166;
        r010.execute(r38);
        return;
    L166:
        ((ArrayList) r213.f11133a).add(r511);
        return;
    L168:
        ((e5.H) this.f10014d).f11286a.g((j0) this.f10012b, (Z) this.f10013c);
        return;
    L170:
        ((N0) this.f10014d).f11355f.e((AbstractC0834w) this.f10012b, (Z) this.f10013c);
        return;
    L172:
        B.K r011 = (B.K) this.f10014d;
        int r214 = r011.f294b;
        AbstractC0853m r39 = (AbstractC0853m) this.f10012b;
        if (r214 <= 0) goto L179;
        Bundle r215 = (Bundle) r011.f296d;
        if (r215 == null) goto L177;
        r52 = r215.getBundle((String) this.f10013c);
    L177:
        r39.onCreate(r52);
    L179:
        if (r011.f294b < 2) goto L182;
        r39.onStart();
    L182:
        if (r011.f294b < 3) goto L185;
        r39.onResume();
    L185:
        if (r011.f294b < 4) goto L188;
        r39.onStop();
    L188:
        if (r011.f294b < 5) goto L239;
        r39.onDestroy();
        return;
    L239:
        return;
    L191:
        ((q0) this.f10014d).execute((o0) this.f10012b);
        return;
    L200:
        r53 = ((CallableC1491c) this.f10012b).call();     // Catch: Exception -> L193
    L5:
        ((Handler) this.f10014d).post(new C0(15, (C0620q1) this.f10013c, r53));
        return;
    L202:
        ((CountDownLatch) this.f10012b).await();     // Catch: InterruptedException -> L103
    L104:
        Y5.t r310 = new Y5.t(new f5.l());
        f5.n r216 = (f5.n) this.f10014d;     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        C0835x r410 = r216.N;     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        if (r410 != null) goto L114;
        Socket r012 = r216.f12047A.createSocket(r216.f12059a.getAddress(), ((f5.n) this.f10014d).f12059a.getPort());     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
    L117:
        f5.n r217 = (f5.n) this.f10014d;     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        SSLSocketFactory r411 = r217.f12048B;     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        Socket r013 = r012;
        if (r411 == null) goto L123;
        String r218 = r217.f12060b;     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        URI r512 = AbstractC1033d0.a(r218);     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        if (r512.getHost() == null) goto L122;
        r218 = r512.getHost();     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
    L122:
        SSLSocket r014 = f5.t.a(r411, r012, r218, ((f5.n) this.f10014d).l(), ((f5.n) this.f10014d).f12051E);     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        r54 = r014.getSession();     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        r013 = r014;
    L123:
        r013.setTcpNoDelay(true);     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        Y5.t r412 = new Y5.t(AbstractC0551b.i(r013));     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        ((C1116c) this.f10013c).b(AbstractC0551b.h(r013), r013);     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        f5.n r219 = (f5.n) this.f10014d;     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        C0814b r311 = r219.f12077u;     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        r311.getClass();     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        I.v r6 = new I.v(r311);     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        r6.W(AbstractC0816d.f9944a, r013.getRemoteSocketAddress());     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        r6.W(AbstractC0816d.f9945b, r013.getLocalSocketAddress());     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        r6.W(AbstractC0816d.f9946c, r54);     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        C0813a r015 = Y1.f11559a;     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        if (r54 != null) goto L133;
        g0 r312 = g0.f9956a;     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
    L134:
        r6.W(r015, r312);     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        r219.f12077u = r6.r();     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
        f5.n r016 = (f5.n) this.f10014d;
        r016.g.getClass();
        r016.f12076t = new f5.m(r016, new h5.h(r412));
        Object r220 = ((f5.n) this.f10014d).f12067k;
        monitor-enter(r220);
        ((f5.n) this.f10014d).getClass();     // Catch: Throwable -> L140
        if (r54 == null) goto L142;
        f5.n r017 = (f5.n) this.f10014d;     // Catch: Throwable -> L140
        new C0820h(r54);     // Catch: Throwable -> L140
        r017.getClass();     // Catch: Throwable -> L140
    L142:
        monitor-exit(r220);     // Catch: Throwable -> L140
        return;
    L140:
        th = move-exception;
        throw th;
    L133:
        r312 = g0.f9957b;     // Catch: Throwable -> L127 Exception -> L129 k0 -> L131
    L131:
        e = e;
        r310 = r412;
    L151:
        ((f5.n) this.f10014d).u(0, EnumC1144a.f12243d, e.f10004a);     // Catch: Throwable -> L108
        f5.n r018 = (f5.n) this.f10014d;
        r018.g.getClass();
        f5.m r221 = new f5.m(r018, new h5.h(r310));
    L150:
        r018.f12076t = r221;
        return;
    L129:
        e = e;
        r310 = r412;
    L148:
        ((f5.n) this.f10014d).q(e);     // Catch: Throwable -> L108
        r018 = (f5.n) this.f10014d;
        r018.g.getClass();
        r221 = new f5.m(r018, new h5.h(r310));
    L127:
        th = th;
        r310 = r412;
    L154:
        f5.n r223 = (f5.n) this.f10014d;
        r223.g.getClass();
        r223.f12076t = new f5.m(r223, new h5.h(r310));
        throw th;
    L114:
        InetSocketAddress r62 = r410.f10053a;     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        if ((r62 instanceof InetSocketAddress) == false) goto L147;
        r012 = f5.n.h(r216, r410.f10054b, r62, r410.f10055c, r410.f10056d);     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
        goto L117
    L147:
        throw new k0(j0.f9991m.g("Unsupported SocketAddress implementation " + ((f5.n) this.f10014d).N.f10053a.getClass()));     // Catch: Throwable -> L108 Exception -> L110 k0 -> L112
    L108:
        th = th;
    L112:
        e = e;
    L110:
        e = e;
    L103:
        Thread.currentThread().interrupt();
        goto L104
    }

    public String toString() {
        switch(this.f10011a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return ((Runnable) this.f10013c).toString() + "(scheduled in SynchronizationContext)";
    }

    public m0(C1198a r22, C1011b r32, C1010a r42) {
        this.f10011a = 7;
        this.f10012b = r22;
        this.f10013c = r32;
        this.f10014d = r42;
    }

    public /* synthetic */ m0(Object r12, Object r22, Object r32, int r42) {
        this.f10011a = r42;
        this.f10014d = r12;
        this.f10012b = r22;
        this.f10013c = r32;
    }

    public m0(B.K r22, AbstractC0853m r32, String r42) {
        this.f10011a = 1;
        this.f10012b = r32;
        this.f10013c = r42;
        Objects.requireNonNull(r22);
        this.f10014d = r22;
    }
}
