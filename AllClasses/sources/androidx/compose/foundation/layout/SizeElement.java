package androidx.compose.foundation.layout;

import A.q0;
import D0.V;
import Y0.e;
import e0.AbstractC1005p;
import f5.f;

/* loaded from: classes.dex */
final class SizeElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f8979a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8980b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8981c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8982d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8983e;

    public SizeElement(float r12, float r22, float r32, float r42, boolean r52) {
        this.f8979a = r12;
        this.f8980b = r22;
        this.f8981c = r32;
        this.f8982d = r42;
        this.f8983e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof SizeElement) == true) goto L8;
        return false;
    L8:
        SizeElement r53 = (SizeElement) r52;
        float r12 = r53.f8979a;
        if (e.a(this.f8979a, r12) == true) goto L12;
        return false;
    L12:
        if (e.a(this.f8980b, r53.f8980b) == true) goto L15;
        return false;
    L15:
        if (e.a(this.f8981c, r53.f8981c) == true) goto L18;
        return false;
    L18:
        if (e.a(this.f8982d, r53.f8982d) == true) goto L21;
        return false;
    L21:
        if (this.f8983e == r53.f8983e) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f8979a) * 31;
        int r03 = f.o(this.f8980b, r02, 31);
        int r04 = f.o(this.f8981c, r03, 31);
        int r05 = f.o(this.f8982d, r04, 31);
        if (this.f8983e == false) goto L5;
        int r12 = 1231;
    L7:
        return r05 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        q0 r02 = new q0();
        r02.f186s = this.f8979a;
        r02.f187t = this.f8980b;
        r02.f188u = this.f8981c;
        r02.f189v = this.f8982d;
        r02.f190w = this.f8983e;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        q0 r23 = (q0) r22;
        r23.f186s = this.f8979a;
        r23.f187t = this.f8980b;
        r23.f188u = this.f8981c;
        r23.f189v = this.f8982d;
        r23.f190w = this.f8983e;
    }

    public /* synthetic */ SizeElement(float r9, float r10, float r11, float r12, int r13) {
        if ((r13 & 1) == 0) goto L5;
        float r32 = Float.NaN;
    L7:
        if ((r13 & 2) == 0) goto L9;
        float r42 = Float.NaN;
    L11:
        if ((r13 & 4) == 0) goto L13;
        float r52 = Float.NaN;
    L15:
        if ((r13 & 8) == 0) goto L17;
        float r6 = Float.NaN;
    L18:
        this(r32, r42, r52, r6, true);
        return;
    L17:
        r6 = r12;
        goto L18
    L13:
        r52 = r11;
        goto L15
    L9:
        r42 = r10;
        goto L11
    L5:
        r32 = r9;
        goto L7
    }
}
