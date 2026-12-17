package androidx.compose.foundation.selection;

import D0.AbstractC0124f;
import D0.V;
import K0.g;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.a0;
import z.j;

/* loaded from: classes.dex */
final class SelectableElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9005a;

    /* renamed from: b, reason: collision with root package name */
    public final j f9006b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f9007c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9008d;

    /* renamed from: e, reason: collision with root package name */
    public final g f9009e;

    /* renamed from: f, reason: collision with root package name */
    public final B5.a f9010f;

    public SelectableElement(boolean r12, j r22, a0 r32, boolean r42, g r52, B5.a r6) {
        this.f9005a = r12;
        this.f9006b = r22;
        this.f9007c = r32;
        this.f9008d = r42;
        this.f9009e = r52;
        this.f9010f = r6;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if (SelectableElement.class == r52.getClass()) goto L11;
        return false;
    L11:
        SelectableElement r53 = (SelectableElement) r52;
        if (this.f9005a == r53.f9005a) goto L15;
        return false;
    L15:
        if (l.c(this.f9006b, r53.f9006b) == true) goto L18;
        return false;
    L18:
        if (l.c(this.f9007c, r53.f9007c) == true) goto L21;
        return false;
    L21:
        if (this.f9008d == r53.f9008d) goto L24;
        return false;
    L24:
        if (l.c(this.f9009e, r53.f9009e) == true) goto L27;
        return false;
    L27:
        if (this.f9010f == r53.f9010f) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r12 = 1237;
        if (this.f9005a == false) goto L5;
        int r02 = 1231;
    L6:
        int r03 = r02 * 31;
        int r32 = 0;
        j r42 = this.f9006b;
        if (r42 == null) goto L9;
        int r43 = r42.hashCode();
    L10:
        int r04 = (r03 + r43) * 31;
        a0 r44 = this.f9007c;
        if (r44 == null) goto L13;
        int r45 = r44.hashCode();
    L14:
        int r05 = (r04 + r45) * 31;
        if (this.f9008d == false) goto L17;
        r12 = 1231;
    L17:
        int r06 = (r05 + r12) * 31;
        g r13 = this.f9009e;
        if (r13 == null) goto L21;
        r32 = r13.f3338a;
    L21:
        return this.f9010f.hashCode() + ((r06 + r32) * 31);
    L13:
        r45 = 0;
        goto L14
    L9:
        r43 = 0;
        goto L10
    L5:
        r02 = 1237;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        boolean r32 = this.f9008d;
        E.b r7 = new E.b(this.f9006b, this.f9007c, r32, null, this.f9009e, this.f9010f);
        r7.M = this.f9005a;
        return r7;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r8) {
        E.b r02 = (E.b) r8;
        boolean r82 = r02.M;
        boolean r12 = this.f9005a;
        if (r82 == r12) goto L5;
        r02.M = r12;
        AbstractC0124f.p(r02);
    L5:
        boolean r32 = this.f9008d;
        r02.A0(this.f9006b, this.f9007c, r32, null, this.f9009e, this.f9010f);
    }
}
