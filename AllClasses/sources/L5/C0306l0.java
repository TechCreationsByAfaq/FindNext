package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: L5.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0306l0 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3612c;

    public C0306l0(InterfaceC0302j0 r6) {
        boolean r02 = true;
        super(true);
        F(r6);
        AtomicReferenceFieldUpdater r62 = v0.f3648b;
        InterfaceC0313q r12 = (InterfaceC0313q) r62.get(this);
        if ((r12 instanceof r) == false) goto L5;
        r r13 = (r) r12;
    L7:
        if (r13 == null) goto L18;
        v0 r14 = r13.i();
    L10:
        if (r14.A() == true) goto L19;
        InterfaceC0313q r15 = (InterfaceC0313q) r62.get(r14);
        if ((r15 instanceof r) == false) goto L15;
        r r16 = (r) r15;
    L16:
        if (r16 == null) goto L18;
        r14 = r16.i();
        goto L10
    L15:
        r16 = null;
    L19:
        this.f3612c = r02;
        return;
    L18:
        r02 = false;
        goto L19
    L5:
        r13 = null;
        goto L7
    }

    @Override // L5.v0
    public final boolean A() {
        return this.f3612c;
    }

    @Override // L5.v0
    public final boolean B() {
        return true;
    }
}
