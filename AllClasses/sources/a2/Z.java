package a2;

import t3.C1717e;

/* loaded from: classes.dex */
public final class Z implements S.E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8138a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1717e f8139b;

    public /* synthetic */ Z(C1717e r12, int r22) {
        this.f8138a = r22;
        this.f8139b = r12;
    }

    @Override // S.E
    public final void a() {
        switch(this.f8138a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        C1717e r02 = this.f8139b;
        if (r02 == null) goto L12;
        r02.a();
        return;
    L12:
        return;
    L8:
        C1717e r03 = this.f8139b;
        if (r03 == null) goto L13;
        r03.a();
        return;
    }
}
