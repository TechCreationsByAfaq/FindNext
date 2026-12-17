package K0;

import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f3330a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1503c f3331b;

    public a(String r12, InterfaceC1503c r22) {
        this.f3330a = r12;
        this.f3331b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == true) goto L8;
        return false;
    L8:
        a r53 = (a) r52;
        String r12 = r53.f3330a;
        if (kotlin.jvm.internal.l.c(this.f3330a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3331b, r53.f3331b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        String r12 = this.f3330a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        int r14 = r13 * 31;
        InterfaceC1503c r22 = this.f3331b;
        if (r22 == null) goto L10;
        r02 = r22.hashCode();
    L10:
        return r14 + r02;
    L5:
        r13 = 0;
        goto L6
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f3330a + ", action=" + this.f3331b + ')';
    }
}
