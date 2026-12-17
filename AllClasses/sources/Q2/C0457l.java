package Q2;

import B3.C0092q;
import java.lang.reflect.Array;
import java.util.ArrayList;
import u.C1746E;
import u.InterfaceC1772z;
import u.p0;

/* renamed from: Q2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0457l implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5798a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5799b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5800c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5801d;

    public C0457l(int r22, int r32, ArrayList r42) {
        this.f5798a = 0;
        this.f5799b = r22;
        this.f5800c = r32;
        this.f5801d = r42;
    }

    public byte a(int r22, int r32) {
        return ((byte[][]) this.f5801d)[r32][r22];
    }

    @Override // u.o0
    public /* synthetic */ boolean b() {
        return false;
    }

    public void c(int r22, int r32, int r42) {
        ((byte[][]) this.f5801d)[r32][r22] = (byte) r42;
    }

    @Override // u.o0
    public u.r g(long r8, u.r r10, u.r r11, u.r r12) {
        return ((C0092q) this.f5801d).g(r8, r10, r11, r12);
    }

    @Override // u.p0
    public int h() {
        return this.f5800c;
    }

    @Override // u.o0
    public long m(u.r r32, u.r r42, u.r r52) {
        int r33 = h();
        return (o() + r33) * 1000000;
    }

    @Override // u.p0
    public int o() {
        return this.f5799b;
    }

    @Override // u.o0
    public u.r p(long r8, u.r r10, u.r r11, u.r r12) {
        return ((C0092q) this.f5801d).p(r8, r10, r11, r12);
    }

    @Override // u.o0
    public u.r r(u.r r7, u.r r8, u.r r9) {
        long r12 = m(r7, r8, r9);
        return ((C0092q) this.f5801d).p(r12, r7, r8, r9);
    }

    public String toString() {
        switch(this.f5798a) {
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        int r12 = this.f5799b;
        int r32 = this.f5800c;
        StringBuilder r02 = new StringBuilder(((r12 * 2) * r32) + 2);
        int r42 = 0;
    L7:
        if (r42 >= r32) goto L20;
        byte[] r52 = ((byte[][]) this.f5801d)[r42];
        int r6 = 0;
    L9:
        if (r6 >= r12) goto L18;
        byte r7 = r52[r6];
        if (r7 != 0) goto L13;
        r02.append(" 0");
    L17:
        r6 = r6 + 1;
        goto L9
    L13:
        if (r7 == 1) goto L15;
        r02.append("  ");
        goto L17
    L15:
        r02.append(" 1");
        goto L17
    L18:
        r02.append('\n');
        r42 = r42 + 1;
        goto L7
    L20:
        return r02.toString();
    L5:
        return super.toString();
    }

    public C0457l() {
        this.f5798a = 1;
        this.f5801d = new C0457l[256];
        this.f5799b = 0;
        this.f5800c = 0;
    }

    public C0457l(int r22, int r32, int r42) {
        this.f5798a = r42;
        switch(r42) {
            case 2: goto L9;
            default: goto L4;
        };
    L4:
        this.f5801d = null;
        this.f5799b = r22;
        int r23 = r32 & 7;
        if (r23 != 0) goto L7;
        r23 = 8;
    L7:
        this.f5800c = r23;
        return;
    L9:
        this.f5801d = (byte[][]) Array.newInstance(Byte.TYPE, new int[]{r32, r22});
        this.f5799b = r22;
        this.f5800c = r32;
    }

    public C0457l(int r32, int r42, InterfaceC1772z r52) {
        this.f5798a = 3;
        this.f5799b = r32;
        this.f5800c = r42;
        this.f5801d = new C0092q(new C1746E(r32, r42, r52));
    }
}
