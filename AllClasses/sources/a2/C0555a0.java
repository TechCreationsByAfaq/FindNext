package a2;

import t3.C1717e;

/* renamed from: a2.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0555a0 implements S.E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1717e f8166b;

    public /* synthetic */ C0555a0(C1717e r12, int r22) {
        this.f8165a = r22;
        this.f8166b = r12;
    }

    @Override // S.E
    public final void a() {
        switch(this.f8165a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        C1717e r02 = this.f8166b;
        if (r02 == null) goto L12;
        r02.a();
        return;
    L12:
        return;
    L8:
        C1717e r03 = this.f8166b;
        if (r03 == null) goto L13;
        r03.a();
        return;
    }
}
