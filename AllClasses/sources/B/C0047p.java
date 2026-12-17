package B;

import A.C0023q;
import b0.InterfaceC0715c;
import java.util.LinkedHashMap;

/* renamed from: B.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0047p {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0715c f361a;

    /* renamed from: b, reason: collision with root package name */
    public final C0049s f362b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f363c;

    public C0047p(InterfaceC0715c r12, C0049s r22) {
        this.f361a = r12;
        this.f362b = r22;
        this.f363c = new LinkedHashMap();
    }

    public final B5.e a(int r6, Object r7) {
        LinkedHashMap r02 = this.f363c;
        C0046o r12 = (C0046o) r02.get(r7);
        if (r12 != null) goto L5;
    L12:
        C0046o r13 = new C0046o(this, r6, r7);
        r02.put(r7, r13);
        a0.a r62 = r13.f359c;
        if (r62 != null) goto L17;
        a0.a r72 = new a0.a(1403994769, new C0023q(2, this, r13), true);
        r13.f359c = r72;
    L16:
        return r72;
    L17:
        return r62;
    L5:
        if (r12.f358b != r6) goto L12;
        if (kotlin.jvm.internal.l.c(null, null) == false) goto L12;
        a0.a r63 = r12.f359c;
        if (r63 != null) goto L15;
        int r03 = 2;
        r72 = new a0.a(1403994769, new C0023q(r03, r12.f360d, r12), true);
        r12.f359c = r72;
        goto L16
    L15:
        return r63;
    }

    public final Object b(Object r32) {
        if (r32 != null) goto L6;
        return null;
    L6:
        if (((C0046o) this.f363c.get(r32)) != null) goto L9;
        ((C.A) this.f362b.invoke()).b(r32);
    L9:
        return null;
    }
}
