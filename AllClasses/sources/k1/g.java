package K1;

import android.text.InputFilter;
import android.widget.TextView;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class g extends AbstractC0984a {
    public final f j;

    public g(TextView r22) {
        this.j = new f(r22);
    }

    @Override // d4.AbstractC0984a
    public final InputFilter[] E(InputFilter[] r22) {
        if (I1.j.c() == true) goto L6;
        return r22;
    L6:
        return this.j.E(r22);
    }

    @Override // d4.AbstractC0984a
    public final boolean H() {
        return this.j.f3444l;
    }

    @Override // d4.AbstractC0984a
    public final void Q(boolean r22) {
        if (I1.j.c() == true) goto L5;
        return;
    L5:
        this.j.Q(r22);
    }

    @Override // d4.AbstractC0984a
    public final void R(boolean r32) {
        boolean r02 = I1.j.c();
        f r12 = this.j;
        if (r02 == true) goto L5;
        r12.f3444l = r32;
        return;
    L5:
        r12.R(r32);
    }
}
