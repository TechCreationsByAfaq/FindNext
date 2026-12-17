package S0;

import B3.C0089n;

/* renamed from: S0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0511h implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final int f6684a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6685b;

    public C0511h(int r32, int r42) {
        this.f6684a = r32;
        this.f6685b = r42;
        if (r32 < 0) goto L7;
        if (r42 < 0) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + r32 + " and " + r42 + " respectively.").toString());
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r8) {
        int r02 = 0;
        int r12 = 0;
        int r22 = 0;
    L4:
        if (r12 >= this.f6684a) goto L15;
        int r32 = r22 + 1;
        int r42 = r8.f6687b;
        if (r42 <= r32) goto L14;
        char r43 = r8.b((r42 - r32) - 1);
        char r52 = r8.b(r8.f6687b - r32);
        if (Character.isHighSurrogate(r43) == true) goto L10;
    L12:
        r22 = r32;
    L13:
        r12 = r12 + 1;
        goto L4
    L10:
        if (Character.isLowSurrogate(r52) == false) goto L12;
        r22 = r22 + 2;
        goto L13
    L14:
        r22 = r42;
    L15:
        int r13 = 0;
    L17:
        if (r02 >= this.f6685b) goto L28;
        int r33 = r13 + 1;
        int r44 = r8.f6688c + r33;
        C0089n r53 = r8.f6686a;
        if (r44 >= r53.d()) goto L27;
        char r45 = r8.b((r8.f6688c + r33) - 1);
        char r54 = r8.b(r8.f6688c + r33);
        if (Character.isHighSurrogate(r45) == true) goto L23;
    L25:
        r13 = r33;
    L26:
        r02 = r02 + 1;
        goto L17
    L23:
        if (Character.isLowSurrogate(r54) == false) goto L25;
        r13 = r13 + 2;
        goto L26
    L27:
        r13 = r53.d() - r8.f6688c;
    L28:
        int r03 = r8.f6688c;
        r8.a(r03, r13 + r03);
        int r04 = r8.f6687b;
        r8.a(r04 - r22, r04);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0511h) == true) goto L8;
        return false;
    L8:
        C0511h r53 = (C0511h) r52;
        int r12 = r53.f6684a;
        if (this.f6684a == r12) goto L12;
        return false;
    L12:
        if (this.f6685b == r53.f6685b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f6684a * 31) + this.f6685b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        r02.append(this.f6684a);
        r02.append(", lengthAfterCursor=");
        return r.t(r02, this.f6685b, ')');
    }
}
