package w3;

import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final e f16360a;

    /* renamed from: b, reason: collision with root package name */
    public final b f16361b;

    /* renamed from: c, reason: collision with root package name */
    public final b f16362c;

    public c() {
        e r02 = new e();
        r02.f16366b = 0;
        r02.f16365a = new byte[1024];
        this.f16360a = r02;
        this.f16361b = new b(this, 0);
        this.f16362c = new b(this, 1);
    }

    public final b a(int r22) {
        if (AbstractC1756i.c(r22, 2) == false) goto L7;
        return this.f16362c;
    L7:
        return this.f16361b;
    }
}
