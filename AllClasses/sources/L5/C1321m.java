package l5;

import c5.AbstractC0816d;

/* renamed from: l5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1321m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13218a;

    /* renamed from: b, reason: collision with root package name */
    public final C1323o f13219b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0816d f13220c;

    public C1321m(C1323o r22, AbstractC0816d r32, int r42) {
        this.f13218a = r42;
        switch(r42) {
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        this.f13219b = r22;
        this.f13220c = r32;
        return;
    L7:
        if (r22.f13229e == null) goto L9;
        boolean r43 = true;
    L10:
        v0.c.p("success rate ejection config is null", r43);
        this.f13219b = r22;
        this.f13220c = r32;
        return;
    L9:
        r43 = false;
        goto L10
    }
}
