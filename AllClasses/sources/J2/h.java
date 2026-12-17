package j2;

import B.O;
import S0.r;
import android.content.Context;
import android.util.Log;
import b2.C0729b;
import c2.C0786a;
import c2.C0787b;
import c2.C0788c;
import c5.p0;
import d2.j;
import d2.k;
import d2.l;
import d2.m;
import d2.o;
import d2.u;
import d2.v;
import d2.x;
import e2.C1010a;
import e2.C1011b;
import e2.C1014e;
import f2.C1110a;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import k2.C1256b;
import k2.C1262h;
import k2.InterfaceC1257c;
import m2.InterfaceC1365a;
import o.v1;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12713a;

    /* renamed from: b, reason: collision with root package name */
    public final f2.f f12714b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1257c f12715c;

    /* renamed from: d, reason: collision with root package name */
    public final d f12716d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f12717e;

    /* renamed from: f, reason: collision with root package name */
    public final l2.c f12718f;
    public final InterfaceC1365a g;

    public h(Context r12, f2.f r22, InterfaceC1257c r32, d r42, Executor r52, l2.c r6, InterfaceC1365a r7) {
        this.f12713a = r12;
        this.f12714b = r22;
        this.f12715c = r32;
        this.f12716d = r42;
        this.f12717e = r52;
        this.f12718f = r6;
        this.g = r7;
    }

    public final void a(final C1011b r43, final int r44) {
        f2.g r12 = this.f12714b.a(r43.f11199a);
        p0 r22 = new p0(11, this, r43);
        C1262h r8 = (C1262h) this.f12718f;
        final Iterable r42 = (Iterable) r8.e(r22);
        if (r42.iterator().hasNext() == true) goto L6;
        return;
    L6:
        if (r12 != null) goto L9;
        I2.b.y(r43, "Uploader", "Unknown backend for %s, deleting event batch for it...");
        C1110a r02 = new C1110a(3, -1);
    L8:
        final C1110a r32 = r02;
        r8.e(new g(this, r32, r42, r43, r44));
        return;
    L9:
        ArrayList r33 = new ArrayList();
        Iterator r6 = r42.iterator();
    L11:
        if (r6.hasNext() == false) goto L13;
        r33.add(((C1256b) r6.next()).f12895c);
        goto L11
    L13:
        C0788c r13 = (C0788c) r12;
        HashMap r62 = new HashMap();
        Iterator r34 = r33.iterator();
    L15:
        if (r34.hasNext() == false) goto L20;
        C1010a r11 = (C1010a) r34.next();
        String r122 = r11.f11193a;
        if (r62.containsKey(r122) == false) goto L18;
        ((List) r62.get(r122)).add(r11);
        goto L15
    L18:
        ArrayList r132 = new ArrayList();
        r132.add(r11);
        r62.put(r122, r132);
        goto L15
    L20:
        ArrayList r35 = new ArrayList();
        Iterator r63 = r62.entrySet().iterator();
    L22:
        if (r63.hasNext() == false) goto L61;
        Map.Entry r112 = (Map.Entry) r63.next();
        C1010a r133 = (C1010a) ((List) r112.getValue()).get(0);
        x r15 = x.f11113a;
        long r18 = r13.f9828f.b();
        long r20 = r13.f9827e.b();
        k r152 = new k(new d2.i(Integer.valueOf(r133.b("sdk-version")), r133.a("model"), r133.a("hardware"), r133.a("device"), r133.a("product"), r133.a("os-uild"), r133.a("manufacturer"), r133.a("fingerprint"), r133.a("locale"), r133.a("country"), r133.a("mcc_mnc"), r133.a("application_build")));
        Integer r23 = Integer.valueOf(Integer.parseInt((String) r112.getKey()));     // Catch: NumberFormatException -> L26
        String r24 = null;
    L27:
        ArrayList r134 = new ArrayList();
        Iterator r113 = ((List) r112.getValue()).iterator();
    L29:
        if (r113.hasNext() == false) goto L60;
        C1010a r03 = (C1010a) r113.next();
        C1014e r25 = r03.f11195c;
        C0729b r9 = r25.f11207a;
        Iterator r30 = r63;
        boolean r64 = r9.equals(new C0729b("proto"));
        byte[] r26 = r25.f11208b;
        if (r64 == false) goto L34;
        v1 r65 = new v1();
        r65.f13960d = r26;
    L36:
        r65.f13957a = Long.valueOf(r03.f11196d);
        r65.f13959c = Long.valueOf(r03.f11197e);
        String r27 = (String) r03.f11198f.get("tz-offset");
        if (r27 != null) goto L39;
        long r92 = 0;
    L40:
        r65.f13962f = Long.valueOf(r92);
        r65.g = new o((v) v.f11111a.get(r03.b("net-type")), (u) u.f11109a.get(r03.b("mobile-subtype")));
        Integer r04 = r03.f11194b;
        if (r04 == null) goto L44;
        r65.f13958b = r04;
    L44:
        if (((Long) r65.f13957a) != null) goto L46;
        String r05 = " eventTimeMs";
    L48:
        if (((Long) r65.f13959c) != null) goto L51;
        r05 = r05.concat(" eventUptimeMs");
    L51:
        if (((Long) r65.f13962f) != null) goto L54;
        r05 = r.q(r05, " timezoneOffsetSeconds");
    L54:
        if (r05.isEmpty() == false) goto L58;
        r134.add(new l(((Long) r65.f13957a).longValue(), (Integer) r65.f13958b, ((Long) r65.f13959c).longValue(), (byte[]) r65.f13960d, (String) r65.f13961e, ((Long) r65.f13962f).longValue(), (o) r65.g));
    L56:
        r63 = r30;
        goto L29
    L58:
        throw new IllegalStateException("Missing required properties:".concat(r05));
    L46:
        r05 = "";
        goto L48
    L39:
        r92 = Long.valueOf(r27).longValue();
        goto L40
    L34:
        if (r9.equals(new C0729b("json")) == false) goto L59;
        String r66 = new String(r26, Charset.forName("UTF-8"));
        v1 r28 = new v1();
        r28.f13961e = r66;
        r65 = r28;
        goto L36
    L59:
        Log.w("TransportRuntime.".concat("CctTransportBackend"), "Received event of unsupported encoding " + r9 + ". Skipping...");
        goto L56
    L60:
        r35.add(new m(r18, r20, r152, r23, r24, r134));
        r63 = r63;
    L26:
        r24 = (String) r112.getKey();
        r23 = null;
        goto L27
    L61:
        j r06 = new j(r35);
        byte[] r29 = r43.f11200b;
        URL r36 = r13.f9826d;
        if (r29 != null) goto L102;
        String r67 = null;
    L101:
        O r93 = new O(r36, r06, r67, 18);     // Catch: IOException -> L86
        L3.c r07 = new L3.c(r13, 13);     // Catch: IOException -> L86
        int r14 = 5;
    L75:
        C0787b r37 = r07.m(r93);     // Catch: IOException -> L86
        URL r68 = r37.f9821b;     // Catch: IOException -> L86
        if (r68 == null) goto L78;
        I2.b.y(r68, "CctTransportBackend", "Following redirect to: %s");     // Catch: IOException -> L86
        r93 = new O(r68, (j) r93.f319c, (String) r93.f320d, 18);     // Catch: IOException -> L86
    L80:
        if (r93 == null) goto L83;
        r14 = r14 - 1;
        if (r14 >= 1) goto L75;
    L83:
        int r08 = r37.f9820a;     // Catch: IOException -> L86
        if (r08 != 200) goto L89;
        r02 = new C1110a(1, r37.f9822c);     // Catch: IOException -> L86
        goto L8
    L89:
        if (r08 < 500) goto L91;
    L94:
        r02 = new C1110a(2, -1);     // Catch: IOException -> L86
        goto L8
    L91:
        if (r08 == 404) goto L94;
        r02 = new C1110a(3, -1);     // Catch: IOException -> L86
        goto L8
    L78:
        r93 = null;
    L86:
        e = move-exception;
        Log.e("TransportRuntime.".concat("CctTransportBackend"), "Could not make request to the backend", e);
        r02 = new C1110a(2, -1);
        goto L8
    L102:
        C0786a r210 = C0786a.a(r29);     // Catch: IllegalArgumentException -> L71
        r67 = r210.f9819b;     // Catch: IllegalArgumentException -> L71
        if (r67 != null) goto L67;
        r67 = null;
    L67:
        String r211 = r210.f9818a;     // Catch: IllegalArgumentException -> L71
        if (r211 == null) goto L101;
        r36 = C0788c.b(r211);     // Catch: IllegalArgumentException -> L71
    L71:
        r02 = new C1110a(3, -1);
        goto L8
    }
}
