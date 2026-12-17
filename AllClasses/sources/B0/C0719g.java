package b0;

import A.e0;
import B.H;
import I.v;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import java.util.LinkedHashMap;
import java.util.Map;
import o5.C1514n;

/* renamed from: b0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0719g implements InterfaceC0715c {

    /* renamed from: d, reason: collision with root package name */
    public static final v f9451d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Map f9452a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9453b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0722j f9454c;

    static {
        C0716d r02 = C0716d.f9442b;
        C0717e r12 = C0717e.f9445b;
        v r22 = AbstractC0726n.f9462a;
        f9451d = new v(27, r02, r12);
    }

    public C0719g(Map r12) {
        this.f9452a = r12;
        this.f9453b = new LinkedHashMap();
    }

    @Override // b0.InterfaceC0715c
    public final void a(Object r8, a0.a r9, C0488p r10, int r11) {
        r10.U(-1198538093);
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
        r10.V(r8);
        Object r14 = r10.I();
        Object r22 = C0480l.f6456a;
        if (r14 != r22) goto L40;
        InterfaceC0722j r15 = this.f9454c;
        if (r15 == null) goto L35;
        boolean r16 = r15.b(r8);
    L36:
        if (r16 == false) goto L39;
        r14 = new C0718f(this, r8);
        r10.c0(r14);
        goto L40
    L39:
        throw new IllegalArgumentException(("Type of the key " + r8 + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
    L35:
        r16 = true;
    L40:
        C0718f r17 = (C0718f) r14;
        C0464d.a(AbstractC0724l.f9461a.a(r17.f9450c), r9, r10, (r02 & 112) | 8);
        C1514n r03 = C1514n.f14137a;
        boolean r32 = (r10.h(this) | r10.h(r8)) | r10.h(r17);
        Object r42 = r10.I();
        if (r32 == true) goto L43;
        if (r42 == r22) goto L43;
    L44:
        C0464d.c(r03, (B5.c) r42, r10);
        if (r10.f6518x == true) goto L47;
    L49:
        r10.p(false);
    L50:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L54;
        r102.f6460d = new H(this, r8, r9, r11, 5);
        return;
    L54:
        return;
    L47:
        if (r10.f6489F.f6605i != r10.f6519y) goto L49;
        r10.f6519y = -1;
        r10.f6518x = false;
    L43:
        r42 = new e0(this, r8, r17, 7);
        r10.c0(r42);
        goto L44
    L27:
        if (r10.z() == false) goto L30;
        r10.N();
        goto L50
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

    @Override // b0.InterfaceC0715c
    public final void e(Object r22) {
        C0718f r02 = (C0718f) this.f9453b.get(r22);
        if (r02 == null) goto L5;
        r02.f9449b = false;
        return;
    L5:
        this.f9452a.remove(r22);
    }
}
