package S0;

import M0.C0327f;
import d4.AbstractC0984a;

/* renamed from: S0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0504a implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f6657a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6658b;

    public C0504a(C0327f r12, int r22) {
        this.f6657a = r12;
        this.f6658b = r22;
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r8) {
        int r02 = r8.f6689d;
        int r32 = -1;
        if (r02 == (-1)) goto L5;
        boolean r42 = true;
    L6:
        C0327f r52 = this.f6657a;
        if (r42 == false) goto L9;
        r8.d(r02, r8.f6690e, r52.f3739a);
    L10:
        int r03 = r8.f6687b;
        int r43 = r8.f6688c;
        if (r03 != r43) goto L13;
        r32 = r43;
    L13:
        int r04 = this.f6658b;
        if (r04 <= 0) goto L16;
        int r33 = (r32 + r04) - 1;
    L17:
        int r05 = AbstractC0984a.w(r33, 0, r8.f6686a.d());
        r8.f(r05, r05);
        return;
    L16:
        r33 = (r32 + r04) - r52.f3739a.length();
        goto L17
    L9:
        r8.d(r8.f6687b, r8.f6688c, r52.f3739a);
        goto L10
    L5:
        r42 = false;
        goto L6
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0504a) == true) goto L8;
        return false;
    L8:
        C0504a r53 = (C0504a) r52;
        if (kotlin.jvm.internal.l.c(this.f6657a.f3739a, r53.f6657a.f3739a) == true) goto L12;
        return false;
    L12:
        if (this.f6658b == r53.f6658b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f6657a.f3739a.hashCode() * 31) + this.f6658b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("CommitTextCommand(text='");
        r02.append(this.f6657a.f3739a);
        r02.append("', newCursorPosition=");
        return r.t(r02, this.f6658b, ')');
    }

    public C0504a(String r42, int r52) {
        this(new C0327f(6, r42, null), r52);
    }
}
