package androidx.compose.foundation.layout;

import A.C0015i;
import D0.V;
import e0.AbstractC1005p;
import e0.C0998i;

/* loaded from: classes.dex */
final class BoxChildDataElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final C0998i f8965a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8966b;

    public BoxChildDataElement(C0998i r12, boolean r22) {
        this.f8965a = r12;
        this.f8966b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof BoxChildDataElement) == false) goto L8;
        BoxChildDataElement r53 = (BoxChildDataElement) r52;
    L10:
        if (r53 != null) goto L13;
        return false;
    L13:
        if (this.f8965a.equals(r53.f8965a) == false) goto L18;
        if (this.f8966b != r53.f8966b) goto L18;
        return true;
    L18:
        return false;
    L8:
        r53 = null;
        goto L10
    }

    public final int hashCode() {
        int r02 = this.f8965a.hashCode() * 31;
        if (this.f8966b == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C0015i r02 = new C0015i();
        r02.f140s = this.f8965a;
        r02.f141t = this.f8966b;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C0015i r23 = (C0015i) r22;
        r23.f140s = this.f8965a;
        r23.f141t = this.f8966b;
    }
}
