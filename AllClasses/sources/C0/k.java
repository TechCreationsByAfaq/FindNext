package c0;

import java.util.ArrayList;
import java.util.Iterator;
import p5.AbstractC1544j;
import p5.AbstractC1545k;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class k implements Iterable, C5.a {

    /* renamed from: e, reason: collision with root package name */
    public static final k f9680e = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f9681a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9682b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9683c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f9684d;

    static {
        f9680e = new k(0, 0, 0, null);
    }

    public k(long r12, long r32, int r52, int[] r6) {
        this.f9681a = r12;
        this.f9682b = r32;
        this.f9683c = r52;
        this.f9684d = r6;
    }

    public final k c(k r15) {
        k r02 = f9680e;
        if (r15 != r02) goto L5;
        return this;
    L5:
        if (this != r02) goto L7;
        return r02;
    L7:
        int r03 = r15.f9683c;
        int[] r12 = r15.f9684d;
        long r22 = r15.f9682b;
        long r42 = r15.f9681a;
        int r11 = this.f9683c;
        if (r03 != r11) goto L12;
        int[] r122 = this.f9684d;
        if (r12 != r122) goto L12;
        return new k(this.f9681a & (~r42), this.f9682b & (~r22), r11, r122);
    L12:
        int r04 = 0;
        if (r12 == null) goto L17;
        int r6 = r12.length;
        k r8 = this;
        int r7 = 0;
    L15:
        if (r7 >= r6) goto L18;
        r8 = r8.e(r12[r7]);
        r7 = r7 + 1;
    L18:
        int r152 = r15.f9683c;
        if (r22 == 0) goto L27;
        int r13 = 0;
    L21:
        if (r13 >= 64) goto L27;
        if (((1 << r13) & r22) == 0) goto L25;
        r8 = r8.e(r13 + r152);
    L25:
        r13 = r13 + 1;
    L27:
        if (r42 == 0) goto L34;
    L28:
        if (r04 >= 64) goto L34;
        if (((1 << r04) & r42) == 0) goto L32;
        r8 = r8.e((r04 + 64) + r152);
    L32:
        r04 = r04 + 1;
    L34:
        return r8;
    L17:
        r8 = this;
        goto L18
    }

    public final k e(int r20) {
        int r6 = this.f9683c;
        int r22 = r20 - r6;
        if (r22 < 0) goto L9;
        if (r22 >= 64) goto L9;
        long r12 = 1 << r22;
        long r7 = this.f9682b;
        if ((r7 & r12) != 0) goto L8;
    L32:
        return this;
    L8:
        return new k(this.f9681a, r7 & (~r12), r6, this.f9684d);
    L9:
        if (r22 >= 64) goto L11;
    L16:
        if (r22 >= 0) goto L32;
        int[] r23 = this.f9684d;
        if (r23 == null) goto L32;
        int r13 = r.b(r23, r20);
        if (r13 < 0) goto L32;
        int r32 = r23.length;
        int r42 = r32 - 1;
        if (r42 == 0) goto L24;
        int[] r52 = new int[r42];
        if (r13 <= 0) goto L28;
        AbstractC1544j.V(0, 0, r13, r23, r52);
    L28:
        if (r13 >= r42) goto L31;
        AbstractC1544j.V(r13, r13 + 1, r32, r23, r52);
    L31:
        return new k(this.f9681a, this.f9682b, this.f9683c, r52);
    L24:
        return new k(this.f9681a, this.f9682b, this.f9683c, null);
    L11:
        if (r22 >= 128) goto L16;
        long r14 = 1 << (r22 - 64);
        long r72 = this.f9681a;
        if ((r72 & r14) == 0) goto L32;
        return new k(r72 & (~r14), this.f9682b, r6, this.f9684d);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return K2.h.H(new j(this, null));
    }

    public final boolean k(int r11) {
        int r02 = r11 - this.f9683c;
        boolean r52 = true;
        if (r02 < 0) goto L10;
        if (r02 >= 64) goto L10;
        if (((1 << r02) & this.f9682b) == 0) goto L9;
        return true;
    L9:
        return false;
    L10:
        if (r02 >= 64) goto L12;
    L18:
        if (r02 <= 0) goto L20;
        return false;
    L20:
        int[] r03 = this.f9684d;
        if (r03 != null) goto L23;
        return false;
    L23:
        if (r.b(r03, r11) >= 0) goto L27;
        r52 = false;
    L27:
        return r52;
    L12:
        if (r02 >= 128) goto L18;
        if (((1 << (r02 - 64)) & this.f9681a) == 0) goto L17;
        return true;
    L17:
        return false;
    }

    public final k l(k r20) {
        k r12 = r20;
        k r22 = f9680e;
        if (r12 != r22) goto L5;
        return this;
    L5:
        if (this != r22) goto L7;
        return r12;
    L7:
        int r23 = r12.f9683c;
        long r32 = this.f9682b;
        long r52 = this.f9681a;
        int[] r7 = r12.f9684d;
        long r8 = r12.f9682b;
        long r10 = r12.f9681a;
        int r15 = this.f9683c;
        if (r23 != r15) goto L12;
        int[] r24 = this.f9684d;
        if (r7 != r24) goto L12;
        return new k(r52 | r10, r32 | r8, r15, r24);
    L12:
        int[] r14 = this.f9684d;
        if (r14 != null) goto L34;
        if (r14 == null) goto L18;
        int r72 = r14.length;
        int r82 = 0;
    L16:
        if (r82 >= r72) goto L18;
        r12 = r12.m(r14[r82]);
        r82 = r82 + 1;
    L18:
        int r83 = this.f9683c;
        if (r32 == 0) goto L27;
        int r73 = 0;
    L21:
        if (r73 >= 64) goto L27;
        if (((1 << r73) & r32) == 0) goto L25;
        r12 = r12.m(r73 + r83);
    L25:
        r73 = r73 + 1;
    L27:
        if (r52 == 0) goto L72;
        int r142 = 0;
    L29:
        if (r142 >= 64) goto L73;
        if (((1 << r142) & r52) == 0) goto L33;
        r12 = r12.m((r142 + 64) + r83);
    L33:
        r142 = r142 + 1;
        goto L29
    L73:
        return r12;
    L72:
        return r12;
    L34:
        if (r7 == null) goto L38;
        int r33 = r7.length;
        k r53 = this;
        int r42 = 0;
    L36:
        if (r42 >= r33) goto L39;
        r53 = r53.m(r7[r42]);
        r42 = r42 + 1;
    L39:
        int r13 = r12.f9683c;
        if (r8 == 0) goto L48;
        int r34 = 0;
    L42:
        if (r34 >= 64) goto L48;
        if (((1 << r34) & r8) == 0) goto L46;
        r53 = r53.m(r34 + r13);
    L46:
        r34 = r34 + 1;
    L48:
        if (r10 == 0) goto L56;
        int r143 = 0;
    L50:
        if (r143 >= 64) goto L56;
        if (((1 << r143) & r10) == 0) goto L54;
        r53 = r53.m((r143 + 64) + r13);
    L54:
        r143 = r143 + 1;
    L56:
        return r53;
    L38:
        r53 = this;
        goto L39
    }

    public final k m(int r24) {
        int r6 = this.f9683c;
        int r22 = r24 - r6;
        long r42 = this.f9682b;
        if (r22 < 0) goto L9;
        if (r22 >= 64) goto L9;
        long r12 = 1 << r22;
        if ((r42 & r12) != 0) goto L53;
        int[] r7 = this.f9684d;
        return new k(this.f9681a, r42 | r12, r6, r7);
    L53:
        return this;
    L9:
        long r11 = this.f9681a;
        if (r22 < 64) goto L16;
        if (r22 >= 128) goto L16;
        long r13 = 1 << (r22 - 64);
        if ((r11 & r13) != 0) goto L53;
        return new k(r11 | r13, r42, r6, this.f9684d);
    L16:
        int[] r14 = this.f9684d;
        if (r22 >= 128) goto L19;
        if (r14 == null) goto L48;
        int r23 = r.b(r14, r24);
        if (r23 >= 0) goto L53;
        int r25 = -(r23 + 1);
        int r32 = r14.length;
        int[] r112 = new int[r32 + 1];
        AbstractC1544j.V(0, 0, r25, r14, r112);
        AbstractC1544j.V(r25 + 1, r25, r32, r14, r112);
        r112[r25] = r24;
        return new k(this.f9681a, this.f9682b, this.f9683c, r112);
    L48:
        return new k(r11, r42, r6, new int[]{r24});
    L19:
        if (k(r24) == true) goto L53;
        int r26 = ((r24 + 1) / 64) * 64;
        int r62 = this.f9683c;
        ArrayList r132 = null;
        long r17 = r11;
    L21:
        if (r62 >= r26) goto L40;
        if (r42 == 0) goto L37;
        if (r132 != null) goto L30;
        r132 = new ArrayList();
        if (r14 == null) goto L30;
        int r113 = r14.length;
        int r122 = 0;
    L28:
        if (r122 >= r113) goto L30;
        r132.add(Integer.valueOf(r14[r122]));
        r122 = r122 + 1;
    L30:
        int r114 = 0;
    L31:
        if (r114 >= 64) goto L37;
        if (((1 << r114) & r42) == 0) goto L35;
        r132.add(Integer.valueOf(r114 + r62));
    L35:
        r114 = r114 + 1;
    L37:
        if (r17 == 0) goto L38;
        r62 = r62 + 64;
        r42 = r17;
        r17 = 0;
        goto L21
    L38:
        int r21 = r26;
        long r19 = 0;
    L42:
        if (r132 == null) goto L45;
        r14 = AbstractC1545k.I0(r132);
    L45:
        return new k(r17, r19, r21, r14).m(r24);
    L40:
        r19 = r42;
        r21 = r62;
        goto L42
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(super.toString());
        r02.append(" [");
        ArrayList r12 = new ArrayList(AbstractC1547m.i0(this));
        Iterator r22 = iterator();
    L3:
        J5.j r32 = (J5.j) r22;
        if (r32.hasNext() == false) goto L6;
        r12.add(String.valueOf(((Number) r32.next()).intValue()));
        goto L3
    L6:
        StringBuilder r23 = new StringBuilder();
        r23.append("");
        int r42 = r12.size();
        int r52 = 0;
        int r6 = 0;
    L7:
        if (r52 >= r42) goto L21;
        Object r7 = r12.get(r52);
        boolean r8 = true;
        r6 = r6 + 1;
        if (r6 <= 1) goto L11;
        r23.append(", ");
    L11:
        if (r7 == null) goto L14;
        r8 = r7 instanceof CharSequence;
    L14:
        if (r8 == false) goto L17;
        r23.append((CharSequence) r7);
    L20:
        r52 = r52 + 1;
        goto L7
    L17:
        if ((r7 instanceof Character) == false) goto L19;
        r23.append(((Character) r7).charValue());
        goto L20
    L19:
        r23.append(String.valueOf(r7));
        goto L20
    L21:
        r23.append("");
        r02.append(r23.toString());
        r02.append(']');
        return r02.toString();
    }
}
