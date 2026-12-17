package D0;

import B.C0045n;
import B0.AbstractC0053c;
import B0.C0062l;
import java.util.HashMap;
import java.util.Map;
import k0.C1243c;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final B0.O f1083a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1084b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1085c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1086d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1087e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1088f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0119a f1089h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f1090i;
    public final /* synthetic */ int j;

    /* JADX WARN: Multi-variable type inference failed */
    public G(InterfaceC0119a r12, int r22) {
        this.j = r22;
        this.f1083a = (B0.O) r12;
        this.f1084b = true;
        this.f1090i = new HashMap();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [B5.e, kotlin.jvm.internal.j] */
    /* JADX WARN: Type inference failed for: r8v4, types: [B0.O, D0.a] */
    public static final void a(G r6, C0062l r7, int r8, d0 r9) {
        r6.getClass();
        float r82 = r8;
        long r02 = I2.b.j(r82, r82);
    L4:
        switch(r6.j) {
            case 0: goto L6;
            default: goto L5;
        };
    L5:
        S r83 = r9.B0();
        kotlin.jvm.internal.l.d(r83);
        long r22 = r83.f1178r;
        r02 = C1243c.i(I2.b.j((int) (r22 >> 32), (int) (r22 & 4294967295L)), r02);
    L7:
        r9 = r9.f1244s;
        kotlin.jvm.internal.l.d(r9);
        if (r9.equals(r6.f1083a.l()) == true) goto L13;
        if (r6.b(r9).containsKey(r7) == false) goto L4;
        float r84 = r6.c(r9, r7);
        r02 = I2.b.j(r84, r84);
        goto L4
    L13:
        if ((r7 instanceof C0062l) == false) goto L15;
        float r85 = C1243c.e(r02);
    L16:
        int r86 = Math.round(r85);
        HashMap r62 = r6.f1090i;
        if (r62.containsKey(r7) == false) goto L19;
        int r92 = ((Number) AbstractC1557w.V(r7, r62)).intValue();
        C0062l r03 = AbstractC0053c.f453a;
        r86 = ((Number) r7.f468a.invoke(Integer.valueOf(r92), Integer.valueOf(r86))).intValue();
    L19:
        r62.put(r7, Integer.valueOf(r86));
        return;
    L15:
        r85 = C1243c.d(r02);
        goto L16
    L6:
        l0.O r87 = d0.f1231J;
        r02 = r9.V0(r02);
        goto L7
    }

    public final Map b(d0 r22) {
        switch(this.j) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        S r23 = r22.B0();
        kotlin.jvm.internal.l.d(r23);
        return r23.m0().p();
    L7:
        return r22.m0().p();
    }

    public final int c(d0 r22, C0062l r32) {
        switch(this.j) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        S r23 = r22.B0();
        kotlin.jvm.internal.l.d(r23);
        return r23.V(r32);
    L7:
        return r22.V(r32);
    }

    public final boolean d() {
        if (this.f1085c == false) goto L5;
    L12:
        return true;
    L5:
        if (this.f1087e == true) goto L12;
        if (this.f1088f == true) goto L12;
        if (this.g == true) goto L12;
        return false;
    }

    public final boolean e() {
        h();
        if (this.f1089h == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [B0.O, D0.a] */
    public final void f() {
        this.f1084b = true;
        ?? r02 = this.f1083a;
        InterfaceC0119a r12 = r02.o();
        if (r12 != null) goto L6;
        return;
    L6:
        if (this.f1085c == false) goto L9;
        r12.S();
    L14:
        if (this.f1088f == false) goto L17;
        r02.S();
    L17:
        if (this.g == false) goto L19;
        r02.requestLayout();
    L19:
        r12.p().f();
        return;
    L9:
        if (this.f1087e == false) goto L11;
    L12:
        r12.requestLayout();
        goto L14
    L11:
        if (this.f1086d == false) goto L14;
        goto L12
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [B0.O, D0.a] */
    public final void g() {
        HashMap r02 = this.f1090i;
        r02.clear();
        C0045n r12 = new C0045n(this, 5);
        ?? r22 = this.f1083a;
        r22.C(r12);
        r02.putAll(b(r22.l()));
        this.f1084b = false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B0.O, D0.a] */
    public final void h() {
        boolean r02 = d();
        ?? r12 = this.f1083a;
        InterfaceC0119a r13 = r12;
        if (r02 == true) goto L29;
        InterfaceC0119a r03 = r12.o();
        if (r03 != null) goto L8;
        return;
    L8:
        InterfaceC0119a r14 = r03.p().f1089h;
        if (r14 == null) goto L13;
        boolean r04 = r14.p().d();
        r13 = r14;
        if (r04 == true) goto L29;
    L13:
        InterfaceC0119a r05 = this.f1089h;
        if (r05 != null) goto L16;
        return;
    L16:
        if (r05.p().d() == true) goto L32;
        InterfaceC0119a r15 = r05.o();
        if (r15 == null) goto L23;
        G r16 = r15.p();
        if (r16 == null) goto L23;
        r16.h();
    L23:
        InterfaceC0119a r06 = r05.o();
        if (r06 == null) goto L28;
        G r07 = r06.p();
        if (r07 == null) goto L28;
        r13 = r07.f1089h;
    L28:
        r13 = null;
        goto L29
    L32:
        return;
    L29:
        this.f1089h = r13;
    }
}
