package e2;

import B3.E;
import b2.AbstractC0730c;
import b2.C0728a;
import b2.C0729b;
import b2.EnumC0731d;
import c5.m0;
import i2.C1198a;
import java.util.HashMap;

/* renamed from: e2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1017h {

    /* renamed from: a, reason: collision with root package name */
    public final C1011b f11212a;

    /* renamed from: b, reason: collision with root package name */
    public final C0729b f11213b;

    /* renamed from: c, reason: collision with root package name */
    public final b2.e f11214c;

    /* renamed from: d, reason: collision with root package name */
    public final i f11215d;

    public C1017h(C1011b r12, C0729b r22, b2.e r32, i r42) {
        this.f11212a = r12;
        this.f11213b = r22;
        this.f11214c = r32;
        this.f11215d = r42;
    }

    public final void a(AbstractC0730c r8) {
        C1011b r02 = this.f11212a;
        if (r8 == null) goto L15;
        b2.e r12 = this.f11214c;
        if (r12 == null) goto L13;
        C0729b r22 = this.f11213b;
        i r32 = this.f11215d;
        C0728a r82 = (C0728a) r8;
        String r42 = r02.f11199a;
        if (r42 == null) goto L11;
        EnumC0731d r52 = EnumC0731d.f9536b;
        C1011b r6 = new C1011b(r42, r02.f11200b, r52);
        E r03 = new E();
        r03.f529f = new HashMap();
        r03.f527d = Long.valueOf(r32.f11217a.b());
        r03.f528e = Long.valueOf(r32.f11218b.b());
        r03.f524a = "FIREBASE_ML_SDK";
        r03.f526c = new C1014e(r22, (byte[]) r12.apply(r82.f9533a));
        r03.f525b = null;
        C1010a r83 = r03.e();
        C1198a r04 = (C1198a) r32.f11219c;
        r04.getClass();
        m0 r13 = new m0(r04, r6, r83);
        r04.f12532b.execute(r13);
        return;
    L11:
        throw new NullPointerException("Null backendName");
    L13:
        throw new NullPointerException("Null transformer");
    L15:
        throw new NullPointerException("Null event");
    }
}
