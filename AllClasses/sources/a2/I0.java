package a2;

import S.C0464d;

/* loaded from: classes.dex */
public final /* synthetic */ class I0 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7797a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7798b;

    public /* synthetic */ I0(String r12, int r22) {
        this.f7797a = r22;
        this.f7798b = r12;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f7797a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        S.Q r02 = S.Q.f6396f;
        return C0464d.M(this.f7798b, r02);
    L6:
        String r03 = this.f7798b;
        if (r03 != null) goto L10;
        r03 = "";
    L10:
        return C0464d.M(r03, S.Q.f6396f);
    }
}
