package B;

import A.x0;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.R0;
import b0.AbstractC0724l;
import b0.C0723k;
import b0.InterfaceC0715c;
import b0.InterfaceC0721i;
import b0.InterfaceC0722j;
import java.util.LinkedHashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class I implements InterfaceC0722j, InterfaceC0715c {

    /* renamed from: a, reason: collision with root package name */
    public final C0723k f288a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f289b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f290c;

    public I(InterfaceC0722j r32, Map r42) {
        F r02 = new F(r32, 0);
        R0 r33 = AbstractC0724l.f9461a;
        this.f288a = new C0723k(r42, r02);
        this.f289b = C0464d.M(null, S.Q.f6396f);
        this.f290c = new LinkedHashSet();
    }

    @Override // b0.InterfaceC0715c
    public final void a(Object r8, a0.a r9, C0488p r10, int r11) {
        r10.U(-697180401);
        if ((r11 & 6) == 0) goto L5;
        int r02 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r10.h(r9) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r11 & 384) != 0) goto L25;
        if (r10.h(this) == false) goto L22;
        int r13 = 256;
    L23:
        r02 = r02 | r13;
        goto L25
    L22:
        r13 = 128;
    L25:
        if ((r02 & 147) == 146) goto L27;
    L30:
        InterfaceC0715c r14 = (InterfaceC0715c) this.f289b.getValue();
        if (r14 == null) goto L43;
        r14.a(r8, r9, r10, r02 & 126);
        boolean r03 = r10.h(this) | r10.h(r8);
        Object r15 = r10.I();
        if (r03 == false) goto L35;
    L36:
        r15 = new x0(1, this, r8);
        r10.c0(r15);
    L37:
        C0464d.c(r8, (B5.c) r15, r10);
    L38:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L44;
        r102.f6460d = new H(this, r8, r9, r11, 0);
        return;
    L44:
        return;
    L35:
        if (r15 != C0480l.f6456a) goto L37;
    L43:
        throw new IllegalArgumentException("null wrappedHolder");
    L27:
        if (r10.z() == false) goto L30;
        r10.N();
        goto L38
    L5:
        if (r10.h(r8) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r04 | r11;
        goto L11
    L7:
        r04 = 2;
        goto L8
    }

    @Override // b0.InterfaceC0722j
    public final boolean b(Object r22) {
        return this.f288a.b(r22);
    }

    @Override // b0.InterfaceC0722j
    public final Object c(String r22) {
        return this.f288a.c(r22);
    }

    @Override // b0.InterfaceC0722j
    public final InterfaceC0721i d(String r22, B5.a r32) {
        return this.f288a.d(r22, r32);
    }

    @Override // b0.InterfaceC0715c
    public final void e(Object r22) {
        InterfaceC0715c r02 = (InterfaceC0715c) this.f289b.getValue();
        if (r02 == null) goto L7;
        r02.e(r22);
        return;
    L7:
        throw new IllegalArgumentException("null wrappedHolder");
    }
}
