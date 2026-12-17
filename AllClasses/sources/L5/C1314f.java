package l5;

import c5.C0824l;
import c5.L;

/* renamed from: l5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1314f implements L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13196a;

    /* renamed from: b, reason: collision with root package name */
    public final L f13197b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1310b f13198c;

    public /* synthetic */ C1314f(AbstractC1310b r12, L r22, int r32) {
        this.f13196a = r32;
        this.f13198c = r12;
        this.f13197b = r22;
    }

    @Override // c5.L
    public final void a(C0824l r22) {
        switch(this.f13196a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        C1327s r02 = (C1327s) this.f13198c;
        r02.f13239d = r22;
        if (r02.f13238c == true) goto L10;
        this.f13197b.a(r22);
        return;
    L10:
        return;
    L8:
        this.f13197b.a(r22);
        ((C1315g) this.f13198c).f13200b.a(r22);
    }
}
