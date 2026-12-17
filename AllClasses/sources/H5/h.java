package h5;

import D0.C0139v;
import O5.K;
import Y5.t;
import c5.C0814b;
import c5.Z;
import c5.i0;
import c5.j0;
import c5.p0;
import e5.C1048i0;
import e5.C1077s0;
import e5.EnumC1030c0;
import e5.EnumC1082u;
import e5.RunnableC1072q0;
import f5.C1117d;
import f5.m;
import f5.n;
import f5.w;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.AbstractC1379b;
import m5.C1380c;

/* loaded from: classes.dex */
public final class h implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final t f12286a;

    /* renamed from: b, reason: collision with root package name */
    public final C1149f f12287b;

    /* renamed from: c, reason: collision with root package name */
    public final C1146c f12288c;

    public h(t r22) {
        this.f12286a = r22;
        C1149f r02 = new C1149f(r22);
        this.f12287b = r02;
        this.f12288c = new C1146c(r02);
    }

    public final boolean b(m r18) {
        boolean r22 = false;
        this.f12286a.q(9);     // Catch: IOException -> L103
        int r42 = j.a(this.f12286a);
        if (r42 >= 0) goto L7;
    L101:
        j.c("FRAME_SIZE_ERROR: %s", new Object[]{Integer.valueOf(r42)});
        throw null;
    L7:
        if (r42 > 16384) goto L101;
        byte r6 = (byte) (this.f12286a.d() & 255);
        byte r7 = (byte) (this.f12286a.d() & 255);
        int r11 = this.f12286a.k() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        Logger r8 = j.f12294a;
        if (r8.isLoggable(Level.FINE) == false) goto L12;
        r8.fine(AbstractC1150g.a(true, r11, r42, r6, r7));
    L12:
        switch(r6) {
            case 0: goto L99;
            case 1: goto L98;
            case 2: goto L91;
            case 3: goto L89;
            case 4: goto L88;
            case 5: goto L87;
            case 6: goto L86;
            case 7: goto L48;
            case 8: goto L15;
            default: goto L13;
        };
    L13:
        this.f12286a.r(r42);
    L100:
        return true;
    L86:
        f(r18, r42, r7, r11);
        goto L100
    L87:
        h(r18, r42, r7, r11);
        goto L100
    L88:
        m(r18, r42, r7, r11);
        goto L100
    L89:
        k(r18, r42, r11);
        goto L100
    L98:
        e(r18, r42, r7, r11);
        goto L100
    L99:
        c(r18, r42, r7, r11);
        goto L100
    L15:
        if (r42 != 4) goto L45;
        long r62 = this.f12286a.k() & 2147483647L;
        if (r62 == 0) goto L43;
        r18.f12041a.q(1, r62, r11);
        if (r62 == 0) goto L21;
        Object r43 = r18.f12044d.f12067k;
        monitor-enter(r43);
        if (r11 != 0) goto L32;
        r18.f12044d.j.p(null, (int) r62);     // Catch: Throwable -> L30
        monitor-exit(r43);     // Catch: Throwable -> L30
        goto L100
    L32:
        f5.k r52 = (f5.k) r18.f12044d.f12070n.get(Integer.valueOf(r11));     // Catch: Throwable -> L30
        if (r52 == null) goto L36;
        r18.f12044d.j.p(r52.f12037n.o(), (int) r62);     // Catch: Throwable -> L30
    L38:
        monitor-exit(r43);     // Catch: Throwable -> L30
        if (r22 == false) goto L100;
        n.g(r18.f12044d, "Received window_update for unknown stream: " + r11);
        goto L100
    L36:
        if (r18.f12044d.o(r11) == true) goto L38;
        r22 = true;
    L30:
        th = move-exception;
        throw th;
    L21:
        if (r11 != 0) goto L23;
        n.g(r18.f12044d, "Received 0 flow control window increment.");
        goto L100
    L23:
        r18.f12044d.j(r11, j0.f9991m.g("Received 0 flow control window increment."), EnumC1082u.f11816a, false, EnumC1144a.f12242c, null);
        goto L100
    L43:
        j.c("windowSizeIncrement was 0", new Object[0]);
        throw null;
    L45:
        j.c("TYPE_WINDOW_UPDATE length !=4: %s", new Object[]{Integer.valueOf(r42)});
        throw null;
    L48:
        if (r42 < 8) goto L84;
        if (r11 != 0) goto L82;
        t r72 = this.f12286a;
        int r10 = r72.k();
        int r112 = r72.k();
        int r44 = r42 - 8;
        EnumC1144a[] r63 = EnumC1144a.values();
        int r12 = r63.length;
        int r13 = 0;
    L51:
        if (r13 >= r12) goto L56;
        EnumC1144a r14 = r63[r13];
        if (r14.f12254a == r112) goto L57;
        r13 = r13 + 1;
    L57:
        if (r14 == null) goto L80;
        Y5.j r23 = Y5.j.f7556d;
        if (r44 <= 0) goto L61;
        r23 = r72.e(r44);
    L61:
        r18.f12041a.m(1, r10, r14, r23);
        EnumC1144a r45 = EnumC1144a.f12251q;
        n r64 = r18.f12044d;
        if (r14 != r45) goto L66;
        String r46 = r23.l();
        n.f12046Q.log(Level.WARNING, r18 + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + r46);
        if ("too_many_pings".equals(r46) == false) goto L66;
        r64.f12056J.run();
    L66:
        long r113 = r14.f12254a;
        EnumC1030c0[] r02 = EnumC1030c0.f11618d;
        if (r113 < r02.length) goto L69;
    L72:
        EnumC1030c0 r03 = null;
    L73:
        if (r03 != null) goto L75;
        j0 r04 = j0.c(EnumC1030c0.f11617c.f11621b.f9995a.f9980a).g("Unrecognized HTTP/2 error code: " + r113);
    L76:
        j0 r05 = r04.a("Received Goaway");
        if (r23.c() <= 0) goto L79;
        r05 = r05.a(r23.l());
    L79:
        Map r24 = n.f12045P;
        r64.u(r10, null, r05);
        goto L100
    L75:
        r04 = r03.f11621b;
        goto L76
    L69:
        if (r113 < 0) goto L72;
        r03 = r02[(int) r113];
        goto L73
    L80:
        j.c("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(r112)});
        throw null;
    L56:
        r14 = null;
        goto L57
    L82:
        j.c("TYPE_GOAWAY streamId != 0", new Object[0]);
        throw null;
    L84:
        j.c("TYPE_GOAWAY length < 8: %s", new Object[]{Integer.valueOf(r42)});
        throw null;
    L91:
        if (r42 != 5) goto L96;
        if (r11 == 0) goto L94;
        t r06 = this.f12286a;
        r06.k();
        r06.d();
        goto L100
    L94:
        j.c("TYPE_PRIORITY streamId == 0", new Object[0]);
        throw null;
    L96:
        j.c("TYPE_PRIORITY length: %d != 5", new Object[]{Integer.valueOf(r42)});
        throw null;
    L103:
        return false;
    }

    public final void c(m r11, int r12, byte r13, int r14) {
        if ((r13 & 1) == 0) goto L5;
        boolean r02 = true;
    L7:
        if ((r13 & 32) == 0) goto L9;
        j.c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        throw null;
    L9:
        if ((r13 & 8) == 0) goto L11;
        short r8 = (short) (this.f12286a.d() & 255);
    L12:
        int r132 = j.b(r12, r13, r8);
        t r9 = this.f12286a;
        r11.f12041a.l(1, r14, r9.f7581b, r132, r02);
        f5.k r22 = r11.f12044d.n(r14);
        if (r22 == null) goto L15;
        long r32 = r132;
        r9.q(r32);
        Y5.g r142 = new Y5.g();
        r142.i(r32, r9.f7581b);
        C1380c r33 = r22.f12037n.f12025I;
        AbstractC1379b.f13436a.getClass();
        Object r34 = r11.f12044d.f12067k;
        monitor-enter(r34);
        r22.f12037n.p(r12 - r132, r142, r02);     // Catch: Throwable -> L41
        monitor-exit(r34);     // Catch: Throwable -> L41
    L29:
        n r133 = r11.f12044d;
        int r143 = r133.f12075s + r12;
        r133.f12075s = r143;
        if (r143 < (r133.f12064f * 0.5f)) goto L39;
        Object r122 = r133.f12067k;
        monitor-enter(r122);
        r11.f12044d.f12066i.h(0, r13.f12075s);     // Catch: Throwable -> L36
        monitor-exit(r122);     // Catch: Throwable -> L36
        r11.f12044d.f12075s = 0;
    L36:
        th = move-exception;
        throw th;
    L39:
        this.f12286a.r(r8);
        return;
    L41:
        th = move-exception;
        throw th;
    L15:
        if (r11.f12044d.o(r14) == false) goto L24;
        Object r03 = r11.f12044d.f12067k;
        monitor-enter(r03);
        r11.f12044d.f12066i.e(r14, EnumC1144a.f12245f);     // Catch: Throwable -> L21
        monitor-exit(r03);     // Catch: Throwable -> L21
        r9.r(r132);
    L21:
        th = move-exception;
        throw th;
    L24:
        n.g(r11.f12044d, "Received data for unknown stream: " + r14);
        goto L39
    L11:
        r8 = 0;
        goto L12
    L5:
        r02 = false;
        goto L7
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12286a.close();
    }

    public final ArrayList d(int r32, short r42, byte r52, int r6) {
        C1149f r02 = this.f12287b;
        r02.f12281e = r32;
        r02.f12278b = r32;
        r02.f12282f = r42;
        r02.f12279c = r52;
        r02.f12280d = r6;
    L3:
        C1146c r33 = this.f12288c;
        t r43 = r33.f12263b;
        boolean r53 = r43.b();
        ArrayList r62 = r33.f12262a;
        if (r53 == true) goto L48;
        byte r44 = r43.d();
        int r54 = r44 & 255;
        if (r54 == 128) goto L47;
        if ((r44 & 128) == 128) goto L9;
        if (r54 == 64) goto L23;
        if ((r44 & 64) == 64) goto L26;
        if ((r44 & 32) == 32) goto L29;
        if (r54 == 16) goto L45;
        if (r54 == 0) goto L45;
        r62.add(new C1145b(r33.b(r33.e(r54, 15) - 1), r33.d()));
    L45:
        Y5.j r45 = r33.d();
        AbstractC1148e.a(r45);
        r62.add(new C1145b(r45, r33.d()));
        goto L3
    L29:
        int r46 = r33.e(r54, 31);
        r33.f12265d = r46;
        if (r46 < 0) goto L39;
        if (r46 > r33.f12264c) goto L39;
        int r55 = r33.f12268h;
        if (r46 >= r55) goto L3;
        if (r46 == 0) goto L36;
        r33.a(r55 - r46);
        goto L3
    L36:
        Arrays.fill(r33.f12266e, null);
        r33.f12267f = r33.f12266e.length - 1;
        r33.g = 0;
        r33.f12268h = 0;
    L39:
        throw new IOException("Invalid dynamic table size update " + r33.f12265d);
    L26:
        r33.c(new C1145b(r33.b(r33.e(r54, 63) - 1), r33.d()));
        goto L3
    L23:
        Y5.j r47 = r33.d();
        AbstractC1148e.a(r47);
        r33.c(new C1145b(r47, r33.d()));
        goto L3
    L9:
        int r48 = r33.e(r54, 127);
        int r56 = r48 - 1;
        if (r56 < 0) goto L14;
        C1145b[] r03 = AbstractC1148e.f12275b;
        if (r56 > (r03.length - 1)) goto L14;
        r62.add(r03[r56]);
    L14:
        int r04 = (r33.f12267f + 1) + (r56 - AbstractC1148e.f12275b.length);
        if (r04 < 0) goto L20;
        C1145b[] r34 = r33.f12266e;
        if (r04 > (r34.length - 1)) goto L20;
        r62.add(r34[r04]);
    L20:
        throw new IOException(f5.f.q(r48, "Header index too large "));
    L47:
        throw new IOException("index == 0");
    L48:
        ArrayList r35 = new ArrayList(r62);
        r62.clear();
        return r35;
    }

    public final void e(m r9, int r10, byte r11, int r12) {
        j0 r02 = null;
        boolean r13 = false;
        if (r12 != 0) goto L5;
        j.c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    L5:
        if ((r11 & 1) == 0) goto L7;
        boolean r22 = true;
    L9:
        if ((r11 & 8) == 0) goto L11;
        short r42 = (short) (this.f12286a.d() & 255);
    L13:
        if ((r11 & 32) == 0) goto L15;
        t r52 = this.f12286a;
        r52.k();
        r52.d();
        r10 = r10 - 5;
    L15:
        ArrayList r102 = d(j.b(r10, r11, r42), r42, r11, r12);
        p0 r112 = r9.f12041a;
        if (r112.k() == false) goto L19;
        ((Logger) r112.f10032b).log((Level) r112.f10033c, "INBOUND HEADERS: streamId=" + r12 + " headers=" + r102 + " endStream=" + r22);
    L19:
        if (r9.f12044d.f12057K == Integer.MAX_VALUE) goto L31;
        long r43 = 0;
        int r113 = 0;
    L22:
        if (r113 >= r102.size()) goto L24;
        int r7 = ((C1145b) r102.get(r113)).f12259a.c() + 32;
        r43 = r43 + (r6.f12260b.c() + r7);
        r113 = r113 + 1;
        goto L22
    L24:
        int r114 = (int) Math.min(r43, 2147483647L);
        int r44 = r9.f12044d.f12057K;
        if (r114 <= r44) goto L31;
        j0 r03 = j0.f9989k;
        Locale r53 = Locale.US;
        if (r22 == false) goto L29;
        String r54 = "trailer";
    L30:
        r02 = r03.g("Response " + r54 + " metadata larger than " + r44 + ": " + r114);
        goto L31
    L29:
        r54 = "header";
    L31:
        Object r115 = r9.f12044d.f12067k;
        monitor-enter(r115);
        f5.k r45 = (f5.k) r9.f12044d.f12070n.get(Integer.valueOf(r12));     // Catch: Throwable -> L38
        if (r45 == null) goto L36;
        if (r02 != null) goto L43;
        C1380c r04 = r45.f12037n.f12025I;     // Catch: Throwable -> L38
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L38
        r45.f12037n.q(r102, r22);     // Catch: Throwable -> L38
    L46:
        monitor-exit(r115);     // Catch: Throwable -> L38
        if (r13 == false) goto L57;
        n.g(r9.f12044d, "Received header for unknown stream: " + r12);
        return;
    L57:
        return;
    L43:
        if (r22 == true) goto L45;
        r9.f12044d.f12066i.e(r12, EnumC1144a.f12248n);     // Catch: Throwable -> L38
    L45:
        r45.f12037n.h(r02, false, new Z());     // Catch: Throwable -> L38
        goto L46
    L36:
        if (r9.f12044d.o(r12) == false) goto L40;
        r9.f12044d.f12066i.e(r12, EnumC1144a.f12245f);     // Catch: Throwable -> L38
        goto L46
    L40:
        r13 = true;
    L38:
        th = move-exception;
        throw th;
    L11:
        r42 = 0;
        goto L13
    L7:
        r22 = false;
        goto L9
    }

    public final void f(m r11, int r12, byte r13, int r14) {
        boolean r15 = false;
        C1048i0 r32 = null;
        if (r12 != 8) goto L37;
        if (r14 != 0) goto L35;
        int r122 = this.f12286a.k();
        int r142 = this.f12286a.k();
        if ((r13 & 1) == 0) goto L8;
        r15 = true;
    L8:
        long r42 = (r122 << 32) | (r142 & 4294967295L);
        r11.f12041a.n(1, r42);
        if (r15 == true) goto L18;
        Object r16 = r11.f12044d.f12067k;
        monitor-enter(r16);
        r11.f12044d.f12066i.d(r122, r142, true);     // Catch: Throwable -> L15
        monitor-exit(r16);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        Object r123 = r11.f12044d.f12067k;
        monitor-enter(r123);
        n r112 = r11.f12044d;     // Catch: Throwable -> L26
        C1048i0 r143 = r112.f12080x;     // Catch: Throwable -> L26
        if (r143 == null) goto L28;
        long r02 = r143.f11691a;     // Catch: Throwable -> L26
        if (r02 != r42) goto L25;
        r112.f12080x = null;     // Catch: Throwable -> L26
        r32 = r143;
    L29:
        monitor-exit(r123);     // Catch: Throwable -> L26
        if (r32 == null) goto L44;
        r32.b();
        return;
    L44:
        return;
    L25:
        Logger r113 = n.f12046Q;     // Catch: Throwable -> L26
        Level r144 = Level.WARNING;     // Catch: Throwable -> L26
        Locale r22 = Locale.US;     // Catch: Throwable -> L26
        r113.log(r144, "Received unexpected ping ack. Expecting " + r02 + ", got " + r42);     // Catch: Throwable -> L26
        goto L29
    L28:
        n.f12046Q.warning("Received unexpected ping ack. No ping outstanding");     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    L35:
        j.c("TYPE_PING streamId != 0", new Object[0]);
        throw null;
    L37:
        j.c("TYPE_PING length != 8: %s", new Object[]{Integer.valueOf(r12)});
        throw null;
    }

    public final void h(m r42, int r52, byte r6, int r7) {
        short r02 = 0;
        if (r7 != 0) goto L5;
        j.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    L5:
        if ((r6 & 8) == 0) goto L7;
        r02 = (short) (this.f12286a.d() & 255);
    L7:
        int r12 = this.f12286a.k() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        ArrayList r53 = d(j.b(r52 - 4, r6, r02), r02, r6, r7);
        p0 r62 = r42.f12041a;
        if (r62.k() == false) goto L10;
        ((Logger) r62.f10032b).log((Level) r62.f10033c, "INBOUND PUSH_PROMISE: streamId=" + r7 + " promisedStreamId=" + r12 + " headers=" + r53);
    L10:
        Object r54 = r42.f12044d.f12067k;
        monitor-enter(r54);
        r42.f12044d.f12066i.e(r7, EnumC1144a.f12242c);     // Catch: Throwable -> L15
        monitor-exit(r54);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public final void k(m r12, int r13, int r14) {
        if (r13 != 4) goto L40;
        if (r14 == 0) goto L38;
        int r42 = this.f12286a.k();
        EnumC1144a[] r6 = EnumC1144a.values();
        int r7 = r6.length;
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L11;
        EnumC1144a r9 = r6[r8];
        if (r9.f12254a == r42) goto L12;
        r8 = r8 + 1;
    L12:
        if (r9 == null) goto L36;
        r12.f12041a.o(1, r14, r9);
        j0 r43 = n.y(r9).a("Rst Stream");
        i0 r52 = r43.f9995a;
        if (r52 != i0.f9963d) goto L16;
    L19:
        boolean r53 = true;
    L20:
        Object r72 = r12.f12044d.f12067k;
        monitor-enter(r72);
        f5.k r22 = (f5.k) r12.f12044d.f12070n.get(Integer.valueOf(r14));     // Catch: Throwable -> L28
        if (r22 == null) goto L32;
        C1380c r23 = r22.f12037n.f12025I;     // Catch: Throwable -> L28
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L28
        n r02 = r12.f12044d;     // Catch: Throwable -> L28
        if (r9 != EnumC1144a.f12247m) goto L30;
        EnumC1082u r24 = EnumC1082u.f11817b;     // Catch: Throwable -> L28
    L31:
        r02.j(r14, r43, r24, r53, null, null);     // Catch: Throwable -> L28
        goto L32
    L30:
        r24 = EnumC1082u.f11816a;     // Catch: Throwable -> L28
    L32:
        monitor-exit(r72);     // Catch: Throwable -> L28
        return;
    L28:
        th = move-exception;
        throw th;
    L16:
        if (r52 == i0.f9966l) goto L19;
        r53 = false;
        goto L20
    L36:
        j.c("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(r42)});
        throw null;
    L11:
        r9 = null;
        goto L12
    L38:
        j.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
        throw null;
    L40:
        j.c("TYPE_RST_STREAM length: %d != 4", new Object[]{Integer.valueOf(r13)});
        throw null;
    }

    public final void m(m r9, int r10, byte r11, int r12) {
        int r32 = 0;
        if (r12 == 0) goto L5;
        j.c("TYPE_SETTINGS streamId != 0", new Object[0]);
        throw null;
    L5:
        if ((r11 & 1) == 0) goto L11;
        if (r10 != 0) goto L8;
        return;
    L8:
        j.c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        throw null;
    L11:
        if ((r10 % 6) != 0) goto L90;
        C0139v r112 = new C0139v(2, false);
        int r122 = 0;
    L13:
        short r42 = 4;
        if (r122 >= r10) goto L37;
        short r6 = this.f12286a.n();
        int r7 = this.f12286a.k();
        switch(r6) {
            case 1: goto L34;
            case 2: goto L29;
            case 3: goto L35;
            case 4: goto L25;
            case 5: goto L19;
            case 6: goto L34;
            default: goto L36;
        };
    L25:
        if (r7 < 0) goto L27;
        r42 = 7;
        goto L35
    L27:
        j.c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
        throw null;
    L29:
        if (r7 == 0) goto L34;
        if (r7 == 1) goto L34;
        j.c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
        throw null;
    L34:
        r42 = r6;
    L35:
        r112.g(r42, r7);
        goto L36
    L19:
        if (r7 < 16384) goto L23;
        if (r7 <= 16777215) goto L34;
    L23:
        j.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", new Object[]{Integer.valueOf(r7)});
        throw null;
    L36:
        r122 = r122 + 6;
        goto L13
    L37:
        r9.f12041a.p(1, r112);
        Object r123 = r9.f12044d.f12067k;
        monitor-enter(r123);
    L42:
        th = move-exception;
        throw th;
    L40:
        if (r112.a(4) == false) goto L45;
        r9.f12044d.f12049C = r112.f1320a[4];     // Catch: Throwable -> L42
    L45:
        if (r112.a(7) == false) goto L55;
        int r102 = r112.f1320a[7];     // Catch: Throwable -> L42
        K r43 = r9.f12044d.j;     // Catch: Throwable -> L42
        if (r102 < 0) goto L53;
        int r52 = r102 - r43.f4657a;     // Catch: Throwable -> L42
        r43.f4657a = r102;     // Catch: Throwable -> L42
        w[] r103 = ((n) r43.f4658b).k();     // Catch: Throwable -> L42
        int r44 = r103.length;     // Catch: Throwable -> L42
        int r62 = 0;
    L49:
        if (r62 >= r44) goto L51;
        r103[r62].a(r52);     // Catch: Throwable -> L42
        r62 = r62 + 1;     // Catch: Throwable -> L42
        goto L49
    L51:
        if (r52 <= 0) goto L55;
        boolean r104 = true;
    L57:
        if (r9.f12043c == false) goto L63;
        n r45 = r9.f12044d;     // Catch: Throwable -> L42
        K.K r53 = r45.f12065h;     // Catch: Throwable -> L42
        C0814b r63 = r45.f12077u;     // Catch: Throwable -> L42
        Iterator r54 = ((C1077s0) r53.f3188d).j.iterator();     // Catch: Throwable -> L42
        if (r54.hasNext() == true) goto L61;
        r45.f12077u = r63;     // Catch: Throwable -> L42
        K.K r46 = r9.f12044d.f12065h;     // Catch: Throwable -> L42
        C1077s0 r55 = (C1077s0) r46.f3188d;     // Catch: Throwable -> L42
        r55.f11796i.m(2, "READY");     // Catch: Throwable -> L42
        r55.f11797k.execute(new RunnableC1072q0(r46, r32));     // Catch: Throwable -> L42
        r9.f12043c = false;     // Catch: Throwable -> L42
        goto L63
    L61:
        r54.next().getClass();     // Catch: Throwable -> L42
        throw new ClassCastException();     // Catch: Throwable -> L42
    L63:
        C1117d r47 = r9.f12044d.f12066i;     // Catch: Throwable -> L42
        p0 r56 = r47.f11982c;     // Catch: Throwable -> L42
        if (r56.k() == false) goto L95;
        ((Logger) r56.f10032b).log((Level) r56.f10033c, "OUTBOUND".concat(" SETTINGS: ack=true"));     // Catch: Throwable -> L42
    L95:
        r47.f11981b.b(r112);     // Catch: Throwable -> L42 IOException -> L68
    L70:
        if (r104 == false) goto L72;
        r9.f12044d.j.q();     // Catch: Throwable -> L42
    L72:
        r9.f12044d.v();     // Catch: Throwable -> L42
        monitor-exit(r123);     // Catch: Throwable -> L42
        int r92 = r112.f1321b;
        int r124 = -1;
        if ((r92 & 2) == 0) goto L77;
        int r105 = r112.f1320a[1];
    L78:
        if (r105 < 0) goto L105;
        C1146c r106 = this.f12288c;
        if ((r92 & 2) == 0) goto L82;
        r124 = r112.f1320a[1];
    L82:
        r106.f12264c = r124;
        r106.f12265d = r124;
        int r93 = r106.f12268h;
        if (r124 >= r93) goto L106;
        if (r124 != 0) goto L86;
        Arrays.fill(r106.f12266e, null);
        r106.f12267f = r106.f12266e.length - 1;
        r106.g = 0;
        r106.f12268h = 0;
        return;
    L86:
        r106.a(r93 - r124);
        return;
    L106:
        return;
    L105:
        return;
    L77:
        r105 = -1;
        goto L78
    L68:
        e = move-exception;
        r47.f11980a.q(e);     // Catch: Throwable -> L42
        goto L70
    L53:
        r43.getClass();     // Catch: Throwable -> L42
        throw new IllegalArgumentException(f5.f.q(r102, "Invalid initial window size: "));     // Catch: Throwable -> L42
    L55:
        r104 = false;
        goto L57
    L90:
        j.c("TYPE_SETTINGS length %% 6 != 0: %s", new Object[]{Integer.valueOf(r10)});
        throw null;
    }
}
