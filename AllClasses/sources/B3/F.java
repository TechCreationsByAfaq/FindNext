package B3;

import c5.p0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public int f530a;

    /* renamed from: b, reason: collision with root package name */
    public int f531b;

    /* renamed from: c, reason: collision with root package name */
    public B.O f532c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f533d;

    /* renamed from: e, reason: collision with root package name */
    public final C3.g f534e;

    /* renamed from: f, reason: collision with root package name */
    public final C0091p f535f;

    public F(C3.g r12, C0091p r22) {
        this.f534e = r12;
        this.f535f = r22;
        this.f530a = 1;
        this.f533d = true;
    }

    public final void a(String r6) {
        String r62 = f5.f.s("Could not reach Cloud Firestore backend. ", r6, "\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.");
        if (this.f533d == false) goto L5;
        I2.b.z(2, "OnlineStateTracker", "%s", new Object[]{r62});
        this.f533d = false;
        return;
    L5:
        I2.b.z(1, "OnlineStateTracker", "%s", new Object[]{r62});
    }

    public final void b(int r11) {
        if (r11 == this.f530a) goto L47;
        this.f530a = r11;
        v3.z r02 = ((v3.x) ((x2.i) this.f535f.f646b).f16851b).b();
        r02.a("handleOnlineStateChange");
        ArrayList r12 = new ArrayList();
        Iterator r22 = r02.f16266c.entrySet().iterator();
    L5:
        boolean r42 = false;
        if (r22.hasNext() == false) goto L16;
        v3.E r32 = ((v3.w) ((Map.Entry) r22.next()).getValue()).f16253c;
        Object r6 = null;
        if (r32.f16164c == true) goto L10;
    L12:
        int r7 = 23;
        p0 r33 = new p0(r7, r6, Collections.emptyList());
    L13:
        D5.b.B(((List) r33.f10033c).isEmpty(), "OnlineState should not affect limbo documents.", new Object[0]);
        v3.F r34 = (v3.F) r33.f10032b;
        if (r34 == null) goto L5;
        r12.add(r34);
        goto L5
    L10:
        if (r11 != 3) goto L12;
        r32.f16164c = false;
        r33 = r32.a(new S.N(r32.f16165d, new C2.f(26), r32.g, false), null, false);
        goto L13
    L16:
        r02.f16274m.d(r12);
        O5.K r03 = r02.f16274m;
        r03.f4657a = r11;
        Iterator r13 = ((HashMap) r03.f4659c).values().iterator();
    L18:
        if (r13.hasNext() == false) goto L29;
        Iterator r23 = ((v3.h) r13.next()).f16195a.iterator();
    L21:
        if (r23.hasNext() == false) goto L18;
        v3.v r35 = (v3.v) r23.next();
        r35.f16249e = r11;
        v3.F r52 = r35.f16250f;
        if (r52 == null) goto L21;
        if (r35.f16248d == true) goto L21;
        if (r35.d(r52, r11) == false) goto L21;
        r35.c(r35.f16250f);
        r42 = true;
        goto L21
    L29:
        if (r42 == false) goto L48;
        r03.e();
        return;
    L48:
        return;
    }

    public final void c(int r32) {
        B.O r02 = this.f532c;
        if (r02 == null) goto L5;
        r02.k();
        this.f532c = null;
    L5:
        this.f531b = 0;
        if (r32 != 2) goto L8;
        this.f533d = false;
    L8:
        b(r32);
    }
}
