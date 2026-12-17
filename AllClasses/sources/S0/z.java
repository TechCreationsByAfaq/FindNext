package S0;

import M0.C0327f;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class z implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f6711a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6712b;

    public z(String r42, int r52) {
        this.f6711a = new C0327f(6, r42, null);
        this.f6712b = r52;
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r8) {
        int r02 = r8.f6689d;
        int r32 = -1;
        if (r02 == (-1)) goto L5;
        boolean r42 = true;
    L6:
        C0327f r52 = this.f6711a;
        if (r42 == false) goto L11;
        r8.d(r02, r8.f6690e, r52.f3739a);
        String r43 = r52.f3739a;
        if (r43.length() <= 0) goto L14;
        r8.e(r02, r43.length() + r02);
    L14:
        int r03 = r8.f6687b;
        int r44 = r8.f6688c;
        if (r03 != r44) goto L17;
        r32 = r44;
    L17:
        int r04 = this.f6712b;
        if (r04 <= 0) goto L20;
        int r33 = (r32 + r04) - 1;
    L21:
        int r05 = AbstractC0984a.w(r33, 0, r8.f6686a.d());
        r8.f(r05, r05);
        return;
    L20:
        r33 = (r32 + r04) - r52.f3739a.length();
        goto L21
    L11:
        int r06 = r8.f6687b;
        r8.d(r06, r8.f6688c, r52.f3739a);
        String r45 = r52.f3739a;
        if (r45.length() <= 0) goto L14;
        r8.e(r06, r45.length() + r06);
        goto L14
    L5:
        r42 = false;
        goto L6
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof z) == true) goto L8;
        return false;
    L8:
        z r53 = (z) r52;
        if (kotlin.jvm.internal.l.c(this.f6711a.f3739a, r53.f6711a.f3739a) == true) goto L12;
        return false;
    L12:
        if (this.f6712b == r53.f6712b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f6711a.f3739a.hashCode() * 31) + this.f6712b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SetComposingTextCommand(text='");
        r02.append(this.f6711a.f3739a);
        r02.append("', newCursorPosition=");
        return r.t(r02, this.f6712b, ')');
    }
}
