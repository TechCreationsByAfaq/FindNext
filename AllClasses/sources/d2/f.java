package d2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements p3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final f f11069a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final p3.c f11070b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final p3.c f11071c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final p3.c f11072d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final p3.c f11073e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final p3.c f11074f = null;
    public static final p3.c g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final p3.c f11075h = null;

    static {
        f11069a = new f();
        f11070b = p3.c.b("requestTimeMs");
        f11071c = p3.c.b("requestUptimeMs");
        f11072d = p3.c.b("clientInfo");
        f11073e = p3.c.b("logSource");
        f11074f = p3.c.b("logSourceName");
        g = p3.c.b("logEvent");
        f11075h = p3.c.b("qosTier");
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r42, Object r52) {
        p3.e r53 = (p3.e) r52;
        m r43 = (m) ((t) r42);
        long r02 = r43.f11098a;
        r53.add(f11070b, r02);
        long r03 = r43.f11099b;
        r53.add(f11071c, r03);
        k r04 = r43.f11100c;
        r53.add(f11072d, r04);
        r53.add(f11073e, r43.f11101d);
        r53.add(f11074f, r43.f11102e);
        ArrayList r44 = r43.f11103f;
        r53.add(g, r44);
        x r45 = x.f11113a;
        r53.add(f11075h, r45);
    }
}
