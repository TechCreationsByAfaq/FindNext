package S;

import java.util.ArrayList;
import java.util.Arrays;
import m3.C1370e;
import x3.C1944e;
import x3.RunnableC1947h;
import y3.C1970i;

/* loaded from: classes.dex */
public final class N implements x3.G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6370a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6371b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6372c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6373d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6374e;

    public N() {
        this.f6370a = 0;
        this.f6372c = new Object();
        this.f6373d = new ArrayList();
        this.f6374e = new ArrayList();
        this.f6371b = true;
    }

    public void a(Object r42, String r52) {
        B.O r02 = new B.O(16, false);
        ((B.O) this.f6374e).f320d = r02;
        this.f6374e = r02;
        r02.f319c = r42;
        r02.f318b = r52;
    }

    public void b(String r12, long r22) {
        d(r12, String.valueOf(r22));
    }

    public void c(String r12, boolean r22) {
        d(r12, String.valueOf(r22));
    }

    public void d(String r42, String r52) {
        X2.c r02 = new X2.c(16, false);
        ((B.O) this.f6374e).f320d = r02;
        this.f6374e = r02;
        r02.f319c = r52;
        r02.f318b = r42;
    }

    public boolean e() {
        Object r02 = this.f6372c;
        monitor-enter(r02);
        boolean r12 = this.f6371b;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // x3.G
    public void start() {
        W3.a r02 = ((x3.k) this.f6374e).f16920b;
        if (this.f6371b == false) goto L5;
        long r03 = x3.k.f16918d;
    L6:
        C3.f r22 = C3.f.f921l;
        RunnableC1947h r32 = new RunnableC1947h(this, 0);
        ((C3.g) this.f6372c).a(r22, r03, r32);
        return;
    L5:
        r03 = x3.k.f16917c;
        goto L6
    }

    public String toString() {
        switch(this.f6370a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        boolean r12 = this.f6371b;
        StringBuilder r22 = new StringBuilder(32);
        r22.append((String) this.f6372c);
        r22.append('{');
        B.O r32 = (B.O) ((B.O) this.f6373d).f320d;
        String r42 = "";
    L7:
        if (r32 == null) goto L22;
        Object r52 = r32.f319c;
        if ((r32 instanceof X2.c) == true) goto L12;
        if (r52 != null) goto L12;
        if (r12 == false) goto L12;
    L21:
        r32 = (B.O) r32.f320d;
    L12:
        r22.append(r42);
        String r43 = (String) r32.f318b;
        if (r43 == null) goto L15;
        r22.append(r43);
        r22.append('=');
    L15:
        if (r52 != null) goto L17;
    L19:
        r22.append(r52);
    L20:
        r42 = ", ";
        goto L21
    L17:
        if (r52.getClass().isArray() == false) goto L19;
        String r44 = Arrays.deepToString(new Object[]{r52});
        r22.append(r44, 1, r44.length() - 1);
        goto L20
    L22:
        r22.append('}');
        return r22.toString();
    L5:
        return super.toString();
    }

    public N(C1970i r22, C2.f r32, C1370e r42, boolean r52) {
        this.f6370a = 2;
        this.f6372c = r22;
        this.f6373d = r32;
        this.f6374e = r42;
        this.f6371b = r52;
    }

    public N(x3.k r22, C3.g r32, C1944e r42) {
        this.f6370a = 3;
        this.f6374e = r22;
        this.f6371b = false;
        this.f6372c = r32;
        this.f6373d = r42;
    }

    public N(String r42) {
        this.f6370a = 1;
        B.O r02 = new B.O(16, false);
        this.f6373d = r02;
        this.f6374e = r02;
        this.f6371b = false;
        this.f6372c = r42;
    }
}
