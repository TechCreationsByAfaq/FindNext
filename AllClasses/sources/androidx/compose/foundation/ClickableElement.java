package androidx.compose.foundation;

import D0.V;
import K0.g;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.C1790A;
import v.a0;
import z.j;

/* loaded from: classes.dex */
final class ClickableElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final j f8930a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f8931b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8932c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8933d;

    /* renamed from: e, reason: collision with root package name */
    public final g f8934e;

    /* renamed from: f, reason: collision with root package name */
    public final B5.a f8935f;

    public ClickableElement(j r12, a0 r22, boolean r32, String r42, g r52, B5.a r6) {
        this.f8930a = r12;
        this.f8931b = r22;
        this.f8932c = r32;
        this.f8933d = r42;
        this.f8934e = r52;
        this.f8935f = r6;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if (ClickableElement.class == r52.getClass()) goto L11;
        return false;
    L11:
        ClickableElement r53 = (ClickableElement) r52;
        if (l.c(this.f8930a, r53.f8930a) == true) goto L15;
        return false;
    L15:
        if (l.c(this.f8931b, r53.f8931b) == true) goto L18;
        return false;
    L18:
        if (this.f8932c == r53.f8932c) goto L21;
        return false;
    L21:
        if (l.c(this.f8933d, r53.f8933d) == true) goto L24;
        return false;
    L24:
        if (l.c(this.f8934e, r53.f8934e) == true) goto L27;
        return false;
    L27:
        if (this.f8935f == r53.f8935f) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        j r12 = this.f8930a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        int r14 = r13 * 31;
        a0 r22 = this.f8931b;
        if (r22 == null) goto L9;
        int r23 = r22.hashCode();
    L10:
        int r15 = (r14 + r23) * 31;
        if (this.f8932c == false) goto L13;
        int r24 = 1231;
    L14:
        int r16 = (r15 + r24) * 31;
        String r25 = this.f8933d;
        if (r25 == null) goto L17;
        int r26 = r25.hashCode();
    L18:
        int r17 = (r16 + r26) * 31;
        g r27 = this.f8934e;
        if (r27 == null) goto L22;
        r02 = r27.f3338a;
    L22:
        return this.f8935f.hashCode() + ((r17 + r02) * 31);
    L17:
        r26 = 0;
        goto L18
    L13:
        r24 = 1237;
        goto L14
    L9:
        r23 = 0;
        goto L10
    L5:
        r13 = 0;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        boolean r32 = this.f8932c;
        String r42 = this.f8933d;
        return new C1790A(this.f8930a, this.f8931b, r32, r42, this.f8934e, this.f8935f);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r8) {
        g r52 = this.f8934e;
        B5.a r6 = this.f8935f;
        ((C1790A) r8).A0(this.f8930a, this.f8931b, this.f8932c, this.f8933d, r52, r6);
    }
}
