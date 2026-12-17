package O5;

import o5.C1514n;
import s5.InterfaceC1690d;

/* renamed from: O5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0381g implements InterfaceC0382h {

    /* renamed from: b, reason: collision with root package name */
    public static final C0381g f4699b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4700a;

    static {
        f4699b = new C0381g(0);
    }

    public /* synthetic */ C0381g(int r12) {
        this.f4700a = r12;
    }

    @Override // O5.InterfaceC0382h
    public Object k(InterfaceC0383i r12, InterfaceC1690d r22) {
        return C1514n.f14137a;
    }

    public String toString() {
        switch(this.f4700a) {
            case 1: goto L8;
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        return "SharingStarted.Lazily";
    L8:
        return "SharingStarted.Eagerly";
    L5:
        return super.toString();
    }
}
