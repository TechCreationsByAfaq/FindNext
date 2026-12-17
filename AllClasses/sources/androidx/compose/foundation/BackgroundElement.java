package androidx.compose.foundation;

import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import l0.AbstractC1288p;
import l0.C1292u;
import l0.F;
import l0.S;
import v.C1809o;

/* loaded from: classes.dex */
final class BackgroundElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final long f8923a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1288p f8924b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8925c;

    /* renamed from: d, reason: collision with root package name */
    public final S f8926d;

    public BackgroundElement(long r22, F r42, S r52, int r6) {
        if ((r6 & 1) == 0) goto L6;
        r22 = C1292u.g;
    L6:
        if ((r6 & 2) == 0) goto L8;
        r42 = null;
    L8:
        this.f8923a = r22;
        this.f8924b = r42;
        this.f8925c = 1.0f;
        this.f8926d = r52;
    }

    public final boolean equals(Object r6) {
        if ((r6 instanceof BackgroundElement) == false) goto L5;
        BackgroundElement r62 = (BackgroundElement) r6;
    L7:
        if (r62 != null) goto L10;
        return false;
    L10:
        if (C1292u.c(this.f8923a, r62.f8923a) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f8924b, r62.f8924b) == true) goto L14;
        return false;
    L14:
        if (this.f8925c == r62.f8925c) goto L16;
        return false;
    L16:
        if (l.c(this.f8926d, r62.f8926d) == false) goto L22;
        return true;
    L22:
        return false;
    L5:
        r62 = null;
        goto L7
    }

    public final int hashCode() {
        int r02 = C1292u.i(this.f8923a) * 31;
        AbstractC1288p r22 = this.f8924b;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r03 = (r02 + r23) * 31;
        int r04 = f5.f.o(this.f8925c, r03, 31);
        return this.f8926d.hashCode() + r04;
    L5:
        r23 = 0;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C1809o r02 = new C1809o();
        r02.f16048s = this.f8923a;
        r02.f16049t = this.f8924b;
        r02.f16050u = this.f8925c;
        r02.f16051v = this.f8926d;
        r02.f16052w = 9205357640488583168L;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        C1809o r33 = (C1809o) r32;
        r33.f16048s = this.f8923a;
        r33.f16049t = this.f8924b;
        r33.f16050u = this.f8925c;
        r33.f16051v = this.f8926d;
    }
}
