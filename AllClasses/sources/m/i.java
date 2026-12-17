package m;

import o.r1;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class i extends AbstractC1693g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13311f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public int f13312h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f13313i;

    public i(j r22) {
        this.f13311f = 0;
        this.f13313i = r22;
        this.g = false;
        this.f13312h = 0;
    }

    @Override // r1.W
    public final void a() {
        switch(this.f13311f) {
            case 0: goto L8;
            default: goto L5;
        };
    L8:
        int r02 = this.f13312h + 1;
        this.f13312h = r02;
        j r12 = (j) this.f13313i;
        if (r02 != r12.f13314a.size()) goto L16;
        AbstractC1693g r03 = r12.f13317d;
        if (r03 == null) goto L13;
        r03.a();
    L13:
        this.f13312h = 0;
        this.g = false;
        r12.f13318e = false;
        return;
    L16:
        return;
    L5:
        if (this.g == true) goto L15;
        ((r1) this.f13313i).f13903a.setVisibility(this.f13312h);
        return;
    }

    @Override // s5.AbstractC1693g, r1.W
    public void b() {
        switch(this.f13311f) {
            case 1: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        this.g = true;
    }

    @Override // s5.AbstractC1693g, r1.W
    public final void c() {
        switch(this.f13311f) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        ((r1) this.f13313i).f13903a.setVisibility(0);
        return;
    L7:
        if (this.g == true) goto L14;
        this.g = true;
        AbstractC1693g r02 = ((j) this.f13313i).f13317d;
        if (r02 == null) goto L13;
        r02.c();
        return;
    L13:
        return;
    }

    public i(r1 r22, int r32) {
        this.f13311f = 1;
        this.f13313i = r22;
        this.f13312h = r32;
        this.g = false;
    }
}
