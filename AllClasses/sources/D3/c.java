package D3;

import B3.G;
import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements E3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1569a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1570b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1571c;

    public /* synthetic */ c(int r12, Object r22, Object r32) {
        this.f1569a = r12;
        this.f1570b = r22;
        this.f1571c = r32;
    }

    @Override // E3.b
    public final Object get() {
        switch(this.f1569a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        k3.f r02 = (k3.f) this.f1570b;
        r02.getClass();
        k3.b r12 = (k3.b) this.f1571c;
        return r12.f12926f.e(new G(r12, r02));
    L7:
        return new n((Context) this.f1570b, (String) this.f1571c);
    }
}
