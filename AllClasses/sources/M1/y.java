package M1;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y implements x {

    /* renamed from: a, reason: collision with root package name */
    public final int f4009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f4010b;

    public y(z r12, int r22) {
        this.f4010b = r12;
        this.f4009a = r22;
    }

    @Override // M1.x
    public final boolean a(ArrayList r42, ArrayList r52) {
        z r02 = this.f4010b;
        l r12 = r02.f4032q;
        int r22 = this.f4009a;
        if (r12 == null) goto L10;
        if (r22 >= 0) goto L10;
        if (r12.l().F() == false) goto L10;
        return false;
    L10:
        return r02.G(r42, r52, r22, 1);
    }
}
