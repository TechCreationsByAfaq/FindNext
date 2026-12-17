package a2;

import o5.C1514n;

/* renamed from: a2.u1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0635u1 implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8625a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f8626b;

    public /* synthetic */ C0635u1(B5.c r12, int r22) {
        this.f8625a = r22;
        this.f8626b = r12;
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        String r62 = (String) r6;
        switch(this.f8625a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r62, "it");
        if (r62.length() > 40) goto L8;
        this.f8626b.invoke(r62);
    L8:
        return C1514n.f14137a;
    L9:
        kotlin.jvm.internal.l.g(r62, "input");
        StringBuilder r02 = new StringBuilder();
        int r12 = r62.length();
        int r22 = 0;
    L10:
        if (r22 >= r12) goto L17;
        char r32 = r62.charAt(r22);
        if ('0' > r32) goto L16;
        if (r32 >= ':') goto L16;
        r02.append(r32);
    L16:
        r22 = r22 + 1;
        goto L10
    L17:
        String r63 = K5.f.B0(15, r02.toString());
        this.f8626b.invoke(r63);
        return C1514n.f14137a;
    }
}
