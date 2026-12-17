package A;

/* renamed from: A.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0011e implements InterfaceC0009d, InterfaceC0012f {

    /* renamed from: a, reason: collision with root package name */
    public final float f114a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f115b;

    /* renamed from: c, reason: collision with root package name */
    public final C0013g f116c;

    /* renamed from: d, reason: collision with root package name */
    public final float f117d;

    public C0011e(float r12, boolean r22, C0013g r32) {
        this.f114a = r12;
        this.f115b = r22;
        this.f116c = r32;
        this.f117d = r12;
    }

    @Override // A.InterfaceC0009d, A.InterfaceC0012f
    public final float a() {
        return this.f117d;
    }

    @Override // A.InterfaceC0009d
    public final void b(Y0.b r11, int r12, int[] r13, Y0.k r14, int[] r15) {
        if (r13.length != 0) goto L5;
        return;
    L5:
        int r112 = r11.G(this.f114a);
        int r32 = 0;
        if (this.f115b == true) goto L8;
    L10:
        boolean r22 = false;
    L11:
        T r42 = AbstractC0014h.f131a;
        if (r22 == true) goto L16;
        int r02 = r13.length;
        int r23 = 0;
        int r43 = 0;
        int r52 = 0;
        int r6 = 0;
    L14:
        if (r23 >= r02) goto L19;
        int r53 = r13[r23];
        int r44 = Math.min(r43, r12 - r53);
        r15[r6] = r44;
        int r45 = Math.min(r112, (r12 - r44) - r53);
        int r54 = (r15[r6] + r53) + r45;
        r23 = r23 + 1;
        r6 = r6 + 1;
        r52 = r45;
        r43 = r54;
    L19:
        int r46 = r43 - r52;
        C0013g r113 = this.f116c;
        if (r113 == null) goto L25;
        if (r46 >= r12) goto L29;
        int r114 = ((Number) r113.invoke(Integer.valueOf(r12 - r46), r14)).intValue();
        int r122 = r15.length;
    L23:
        if (r32 >= r122) goto L30;
        r15[r32] = r15[r32] + r114;
        r32 = r32 + 1;
        goto L23
    L30:
        return;
    L29:
        return;
    L25:
        return;
    L16:
        int r24 = r13.length - 1;
        r43 = 0;
        r52 = 0;
    L17:
        if ((-1) >= r24) goto L19;
        int r55 = r13[r24];
        int r47 = Math.min(r43, r12 - r55);
        r15[r24] = r47;
        int r48 = Math.min(r112, (r12 - r47) - r55);
        int r56 = (r15[r24] + r55) + r48;
        r24 = r24 - 1;
        r52 = r48;
        r43 = r56;
        goto L17
    L8:
        if (r14 != Y0.k.f7361b) goto L10;
        r22 = true;
        goto L11
    }

    @Override // A.InterfaceC0012f
    public final void c(int r7, B0.H r8, int[] r9, int[] r10) {
        b(r8, r7, r9, Y0.k.f7360a, r10);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0011e) == true) goto L8;
        return false;
    L8:
        C0011e r53 = (C0011e) r52;
        float r12 = r53.f114a;
        if (Y0.e.a(this.f114a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f115b == r53.f115b) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f116c, r53.f116c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f114a) * 31;
        if (this.f115b == false) goto L5;
        int r12 = 1231;
    L6:
        int r03 = (r02 + r12) * 31;
        C0013g r13 = this.f116c;
        if (r13 != null) goto L9;
        int r14 = 0;
    L11:
        return r03 + r14;
    L9:
        r14 = r13.hashCode();
        goto L11
    L5:
        r12 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        if (this.f115b == false) goto L5;
        String r12 = "";
    L6:
        r02.append(r12);
        r02.append("Arrangement#spacedAligned(");
        r02.append(Y0.e.b(this.f114a));
        r02.append(", ");
        r02.append(this.f116c);
        r02.append(')');
        return r02.toString();
    L5:
        r12 = "Absolute";
        goto L6
    }
}
