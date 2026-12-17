package e5;

import B3.C0092q;
import d4.AbstractC0984a;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class g2 implements InterfaceC1085v {

    /* renamed from: d, reason: collision with root package name */
    public static final e2 f11678d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11679a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11680b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11681c;

    static {
        f11678d = new e2(18);
    }

    public /* synthetic */ g2(int r12, Object r22, Object r32) {
        this.f11679a = r12;
        this.f11681c = r22;
        this.f11680b = r32;
    }

    @Override // e5.InterfaceC1085v
    public void a() {
        switch(this.f11679a) {
            case 2: goto L9;
            default: goto L4;
        };
    L4:
        G0 r02 = (G0) this.f11681c;
        if (r02.g() == false) goto L11;
        K1 r12 = new K1(this, 1);
        r02.f11261c.execute(r12);
        return;
    L11:
        return;
    L9:
        ((InterfaceC1085v) this.f11680b).a();
    }

    @Override // e5.InterfaceC1085v
    public void b(c5.Z r6) {
        switch(this.f11679a) {
            case 2: goto L21;
            default: goto L5;
        };
    L21:
        ((InterfaceC1085v) this.f11680b).b(r6);
        return;
    L5:
        if (((L1) this.f11680b).f11337d <= 0) goto L7;
        c5.U r02 = G0.f11251E;
        r6.a(r02);
        r6.f(r02, String.valueOf(((L1) this.f11680b).f11337d));
    L7:
        G0 r03 = (G0) this.f11681c;
        L1 r12 = (L1) this.f11680b;
        c5.U r22 = G0.f11251E;
        RunnableC1099z1 r13 = r03.o(r12);
        if (r13 == null) goto L11;
        r03.f11260b.execute(r13);
    L11:
        if (((G0) this.f11681c).f11271o.f11305f != ((L1) this.f11680b)) goto L26;
        M1 r04 = ((G0) this.f11681c).f11269m;
        if (r04 == null) goto L19;
    L14:
        AtomicInteger r14 = r04.f11345d;
        int r23 = r14.get();
        int r32 = r04.f11342a;
        if (r23 == r32) goto L19;
        if (r14.compareAndSet(r23, Math.min(r04.f11344c + r23, r32)) == false) goto L14;
    L19:
        ((G0) this.f11681c).f11261c.execute(new D(22, this, r6));
        return;
    }

    @Override // e5.InterfaceC1085v
    public void c(L3.c r42) {
        switch(this.f11679a) {
            case 2: goto L16;
            default: goto L4;
        };
    L4:
        I1 r02 = ((G0) this.f11681c).f11271o;
        if (r02.f11305f == null) goto L7;
        boolean r12 = true;
    L8:
        v0.c.z("Headers should be received prior to messages.", r12);
        if (r02.f11305f == ((L1) this.f11680b)) goto L14;
        Logger r03 = AbstractC1033d0.f11627a;
    L11:
        InputStream r04 = r42.r();
        if (r04 == null) goto L19;
        AbstractC1033d0.b(r04);
        goto L11
    L19:
        return;
    L14:
        ((G0) this.f11681c).f11261c.execute(new D(23, this, r42));
        return;
    L7:
        r12 = false;
        goto L8
    L16:
        ((InterfaceC1085v) this.f11680b).c(r42);
    }

    @Override // e5.InterfaceC1085v
    public void e(c5.j0 r11, EnumC1082u r12, c5.Z r13) {
        switch(this.f11679a) {
            case 2: goto L154;
            default: goto L4;
        };
    L4:
        Object r02 = ((G0) this.f11681c).f11266i;
        monitor-enter(r02);
        G0 r14 = (G0) this.f11681c;     // Catch: Throwable -> L151
        r14.f11271o = r14.f11271o.d((L1) this.f11680b);     // Catch: Throwable -> L151
        ((G0) this.f11681c).f11270n.f6391b.add(String.valueOf(r11.f9995a));     // Catch: Throwable -> L151
        monitor-exit(r02);     // Catch: Throwable -> L151
        if (((G0) this.f11681c).f11274r.decrementAndGet() != Integer.MIN_VALUE) goto L11;
        ((G0) this.f11681c).f11261c.execute(new K1(this, 0));
        return;
    L11:
        L1 r03 = (L1) this.f11680b;
        if (r03.f11336c == false) goto L19;
        G0 r15 = (G0) this.f11681c;
        RunnableC1099z1 r04 = r15.o(r03);
        if (r04 == null) goto L17;
        r15.f11260b.execute(r04);
    L17:
        if (((G0) this.f11681c).f11271o.f11305f != ((L1) this.f11680b)) goto L172;
        ((G0) this.f11681c).v(r11, r12, r13);
        return;
    L172:
        return;
    L19:
        EnumC1082u r05 = EnumC1082u.f11819d;
        if (r12 != r05) goto L30;
        if (((G0) this.f11681c).f11273q.incrementAndGet() <= 1000) goto L30;
        G0 r06 = (G0) this.f11681c;
        RunnableC1099z1 r16 = r06.o((L1) this.f11680b);
        if (r16 == null) goto L27;
        r06.f11260b.execute(r16);
    L27:
        if (((G0) this.f11681c).f11271o.f11305f != ((L1) this.f11680b)) goto L174;
        ((G0) this.f11681c).v(c5.j0.f9991m.g("Too many transparent retries. Might be a bug in gRPC").f(new c5.l0(r11)), r12, r13);
        return;
    L174:
        return;
    L30:
        if (((G0) this.f11681c).f11271o.f11305f != null) goto L144;
        boolean r17 = true;
        if (r12 != r05) goto L34;
    L130:
        L1 r112 = ((G0) this.f11681c).p(((L1) this.f11680b).f11337d, true);
        if (r112 == null) goto L181;
        G0 r122 = (G0) this.f11681c;
        if (r122.f11265h == false) goto L143;
        Object r123 = r122.f11266i;
        monitor-enter(r123);
        G0 r132 = (G0) this.f11681c;     // Catch: Throwable -> L140
        r132.f11271o = r132.f11271o.c((L1) this.f11680b, r112);     // Catch: Throwable -> L140
        monitor-exit(r123);     // Catch: Throwable -> L140
    L140:
        th = move-exception;
        throw th;
    L143:
        ((G0) this.f11681c).f11260b.execute(new J1(this, r112, 1));
        return;
    L181:
        return;
    L34:
        if (r12 != EnumC1082u.f11817b) goto L39;
        if (((G0) this.f11681c).f11272p.compareAndSet(false, true) == true) goto L130;
    L39:
        if (r12 != EnumC1082u.f11818c) goto L43;
        G0 r07 = (G0) this.f11681c;
        if (r07.f11265h == false) goto L144;
        r07.s();
        goto L144
    L43:
        ((G0) this.f11681c).f11272p.set(true);
        G0 r08 = (G0) this.f11681c;
        Integer r42 = null;
        if (r08.f11265h == false) goto L89;
        String r09 = (String) r13.c(G0.f11252F);
        if (r09 != null) goto L169;
    L50:
        G0 r010 = (G0) this.f11681c;
        boolean r32 = r010.g.f11665c.contains(r11.f9995a);
        if (r010.f11269m == null) goto L57;
        if (r32 == true) goto L56;
        if (r42 == null) goto L57;
        if (r42.intValue() >= 0) goto L57;
    L56:
        boolean r011 = !r010.f11269m.a();
    L58:
        if (r32 == false) goto L66;
        if (r011 == true) goto L66;
        if (r11.e() == true) goto L66;
        if (r42 == null) goto L66;
        if (r42.intValue() <= 0) goto L66;
        r42 = 0;
    L66:
        if (r32 == false) goto L69;
        if (r011 == true) goto L69;
    L70:
        if (r17 == false) goto L72;
        G0.n((G0) this.f11681c, r42);
    L72:
        Object r33 = ((G0) this.f11681c).f11266i;
        monitor-enter(r33);
        G0 r012 = (G0) this.f11681c;     // Catch: Throwable -> L81
        r012.f11271o = r012.f11271o.b((L1) this.f11680b);     // Catch: Throwable -> L81
        if (r17 == false) goto L85;
        G0 r013 = (G0) this.f11681c;     // Catch: Throwable -> L81
        if (r013.t(r013.f11271o) == false) goto L79;
    L83:
        monitor-exit(r33);     // Catch: Throwable -> L81
        return;
    L79:
        if (((G0) this.f11681c).f11271o.f11303d.isEmpty() == false) goto L83;
    L85:
        monitor-exit(r33);     // Catch: Throwable -> L81
    L81:
        th = move-exception;
        throw th;
    L69:
        r17 = false;
    L57:
        r011 = false;
        goto L58
    L169:
        r42 = Integer.valueOf(r09);     // Catch: NumberFormatException -> L49
    L49:
        r42 = -1;
        goto L50
    L89:
        N1 r34 = r08.f11264f;
        long r6 = 0;
        if (r34 != null) goto L92;
        X2.f r014 = new X2.f(0, false);
    L118:
        if (r014.f7297b == false) goto L144;
        L1 r113 = ((G0) this.f11681c).p(((L1) this.f11680b).f11337d + 1, false);
        if (r113 == null) goto L180;
        Object r18 = ((G0) this.f11681c).f11266i;
        monitor-enter(r18);
        G0 r124 = (G0) this.f11681c;     // Catch: Throwable -> L127
        K.K r133 = new K.K(r124.f11266i);     // Catch: Throwable -> L127
        r124.f11278v = r133;     // Catch: Throwable -> L127
        monitor-exit(r18);     // Catch: Throwable -> L127
        r133.o(r124.f11262d.schedule(new J1(this, r113, 0), r014.f7298c, TimeUnit.NANOSECONDS));
        return;
    L127:
        th = move-exception;
        throw th;
    L180:
        return;
    L92:
        boolean r35 = r34.f11367f.contains(r11.f9995a);
        String r8 = (String) r13.c(G0.f11252F);
        if (r8 == null) goto L98;
        r42 = Integer.valueOf(r8);     // Catch: NumberFormatException -> L96
    L96:
        r42 = -1;
    L98:
        if (r08.f11269m == null) goto L104;
        if (r35 == true) goto L103;
        if (r42 == null) goto L104;
        if (r42.intValue() >= 0) goto L104;
    L103:
        boolean r52 = !r08.f11269m.a();
    L106:
        if (r08.f11264f.f11362a <= (((L1) this.f11680b).f11337d + 1)) goto L115;
        if (r52 == true) goto L115;
        if (r42 != null) goto L113;
        if (r35 == false) goto L115;
        r6 = (long) (G0.f11254H.nextDouble() * r08.f11280x);
        double r36 = r08.f11280x;
        N1 r53 = r08.f11264f;
        r08.f11280x = Math.min((long) (r36 * r53.f11365d), r53.f11364c);
    L111:
        boolean r015 = true;
    L116:
        r014 = new X2.f(r6, r015);
        goto L118
    L113:
        if (r42.intValue() < 0) goto L115;
        r6 = TimeUnit.MILLISECONDS.toNanos(r42.intValue());
        r08.f11280x = r08.f11264f.f11363b;
    L115:
        r015 = false;
    L104:
        r52 = false;
    L144:
        G0 r016 = (G0) this.f11681c;
        RunnableC1099z1 r19 = r016.o((L1) this.f11680b);
        if (r19 == null) goto L148;
        r016.f11260b.execute(r19);
    L148:
        if (((G0) this.f11681c).f11271o.f11305f != ((L1) this.f11680b)) goto L179;
        ((G0) this.f11681c).v(r11, r12, r13);
        return;
    L179:
        return;
    L151:
        th = move-exception;
        throw th;
    L154:
        C0092q r017 = ((C1063n0) this.f11681c).f11740b.f11747b;
        if (r11.e() == false) goto L157;
        ((B0) r017.f650d).m();
    L158:
        ((InterfaceC1085v) this.f11680b).e(r11, r12, r13);
        return;
    L157:
        ((B0) r017.f651e).m();
        goto L158
    }

    public String toString() {
        switch(this.f11679a) {
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        S.N r02 = AbstractC0984a.W(this);
        r02.a((InterfaceC1085v) this.f11680b, "delegate");
        return r02.toString();
    L5:
        return super.toString();
    }

    public g2() {
        this.f11679a = 0;
        e2 r02 = e2.f11660b;
        this.f11681c = Y1.n();
        this.f11680b = r02;
    }

    public g2(String r32) {
        this.f11679a = 1;
        c5.O r02 = c5.O.b();
        v0.c.t(r02, "registry");
        this.f11680b = r02;
        v0.c.t(r32, "defaultPolicy");
        this.f11681c = r32;
    }
}
