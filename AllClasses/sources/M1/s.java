package M1;

import c.AbstractC0770z;
import c1.C0783a;

/* loaded from: classes.dex */
public final class s extends AbstractC0770z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4002e;

    public s(C0783a r22) {
        this.f4001d = 1;
        this.f4002e = r22;
        super(true);
    }

    @Override // c.AbstractC0770z
    public final void a() {
        switch(this.f4001d) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((C0783a) this.f4002e).invoke(this);
        return;
    L6:
        z r02 = (z) this.f4002e;
        r02.s(true);
        if (r02.f4024h.f9631a == false) goto L9;
        r02.F();
        return;
    L9:
        r02.g.c();
    }

    public s(z r22) {
        this.f4001d = 0;
        this.f4002e = r22;
        super(false);
    }
}
