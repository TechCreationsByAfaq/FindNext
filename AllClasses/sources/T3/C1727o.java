package t3;

import c3.C0796h;

/* renamed from: t3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1727o extends C0796h {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1726n f15570a;

    public C1727o(String r32, EnumC1726n r42) {
        super(r32);
        if (r42 == EnumC1726n.f15556b) goto L5;
        boolean r33 = true;
    L6:
        D5.b.B(r33, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.f15570a = r42;
        return;
    L5:
        r33 = false;
        goto L6
    }

    public C1727o(String r22, EnumC1726n r32, Exception r42) {
        super(r22, r42);
        T3.A.p(r22, "Provided message must not be null.");
        if (r32 == EnumC1726n.f15556b) goto L5;
        boolean r23 = true;
    L6:
        D5.b.B(r23, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        T3.A.p(r32, "Provided code must not be null.");
        this.f15570a = r32;
        return;
    L5:
        r23 = false;
        goto L6
    }
}
