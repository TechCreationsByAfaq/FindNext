package u;

import java.util.Arrays;
import p5.AbstractC1544j;
import r.C1608q;
import r.C1609r;

/* loaded from: classes.dex */
public final class M implements InterfaceC1771y {

    /* renamed from: a, reason: collision with root package name */
    public final L f15632a;

    public M(L r12) {
        this.f15632a = r12;
    }

    @Override // u.InterfaceC1759l
    public final /* bridge */ /* synthetic */ o0 a(m0 r12) {
        return f(r12);
    }

    public final s0 f(m0 r21) {
        L r22 = this.f15632a;
        C1609r r32 = r22.f15631b;
        C1608q r02 = new C1608q(r32.f15053e + 2);
        C1609r r42 = new C1609r(r32.f15053e);
        int[] r52 = r32.f15050b;
        Object[] r6 = r32.f15051c;
        long[] r7 = r32.f15049a;
        int r8 = r7.length - 2;
        if (r8 < 0) goto L22;
        int r10 = 0;
    L5:
        long r11 = r7[r10];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r14 = 8;
        int r13 = 8 - ((~(r10 - r8)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L14;
        if ((r11 & 255) >= 128) goto L12;
        int r16 = (r10 << 3) + r15;
        int r9 = r52[r16];
        K r142 = (K) r6[r16];
        r02.a(r9);
        int[] r162 = r52;
        Object[] r19 = r6;
        r42.i(r9, new r0((r) r21.f15795a.invoke(r142.f15628a), r142.f15629b));
        int r12 = 8;
    L13:
        r11 = r11 >> r12;
        r15 = r15 + 1;
        r14 = r12;
        r52 = r162;
        r6 = r19;
        goto L8
    L12:
        r162 = r52;
        r19 = r6;
        r12 = r14;
        goto L13
    L14:
        int[] r163 = r52;
        Object[] r192 = r6;
        if (r13 != r14) goto L22;
    L19:
        if (r10 == r8) goto L22;
        r10 = r10 + 1;
        r52 = r163;
        r6 = r192;
        goto L5
    L18:
        r163 = r52;
        r192 = r6;
    L22:
        if (r32.b(0) == true) goto L32;
        int r53 = r02.f15048b;
        if (r53 < 0) goto L30;
        r02.b(r53 + 1);
        int[] r54 = r02.f15047a;
        int r72 = r02.f15048b;
        if (r72 == 0) goto L28;
        AbstractC1544j.V(1, 0, r72, r54, r54);
    L28:
        r54[0] = 0;
        r02.f15048b++;
        goto L32
    L30:
        throw new IndexOutOfBoundsException("Index 0 must be in 0.." + r02.f15048b);
    L32:
        if (r32.b(r22.f15630a) == true) goto L34;
        r02.a(r22.f15630a);
    L34:
        int r17 = r02.f15048b;
        if (r17 == 0) goto L39;
        int[] r33 = r02.f15047a;
        kotlin.jvm.internal.l.g(r33, "<this>");
        Arrays.sort(r33, 0, r17);
    L39:
        return new s0(r02, r42, r22.f15630a, AbstractC1742A.f15599c);
    }

    @Override // u.InterfaceC1771y, u.InterfaceC1759l
    public final /* bridge */ /* synthetic */ p0 a(m0 r12) {
        return f(r12);
    }
}
