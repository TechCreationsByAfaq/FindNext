package k3;

import java.util.HashSet;

/* renamed from: k3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1266a {

    /* renamed from: a, reason: collision with root package name */
    public String f12915a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f12916b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f12917c;

    /* renamed from: d, reason: collision with root package name */
    public int f12918d;

    /* renamed from: e, reason: collision with root package name */
    public int f12919e;

    /* renamed from: f, reason: collision with root package name */
    public d f12920f;
    public final HashSet g;

    public C1266a(Class r42, Class[] r52) {
        this.f12915a = null;
        HashSet r02 = new HashSet();
        this.f12916b = r02;
        this.f12917c = new HashSet();
        int r12 = 0;
        this.f12918d = 0;
        this.f12919e = 0;
        this.g = new HashSet();
        r02.add(r.a(r42));
        int r43 = r52.length;
    L3:
        if (r12 >= r43) goto L5;
        Class r03 = r52[r12];
        v0.c.u(r03, "Null interface");
        this.f12916b.add(r.a(r03));
        r12 = r12 + 1;
        goto L3
    }

    public final void a(i r32) {
        if (this.f12916b.contains(r32.f12941a) == true) goto L7;
        this.f12917c.add(r32);
        return;
    L7:
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public final b b() {
        if (this.f12920f == null) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L10;
        return new b(this.f12915a, new HashSet(this.f12916b), new HashSet(this.f12917c), this.f12918d, this.f12919e, this.f12920f, this.g);
    L10:
        throw new IllegalStateException("Missing required property: factory.");
    L5:
        r02 = false;
        goto L6
    }
}
