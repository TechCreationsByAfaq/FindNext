package o;

import android.text.StaticLayout;
import android.widget.TextView;
import l0.AbstractC1273a;

/* renamed from: o.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1449i0 extends C1447h0 {
    public C1449i0() {
    }

    @Override // o.C1447h0, o.AbstractC1451j0
    public void a(StaticLayout.Builder r12, TextView r22) {
        r12.setTextDirection(AbstractC1273a.g(r22));
    }

    @Override // o.AbstractC1451j0
    public boolean b(TextView r12) {
        return AbstractC1273a.o(r12);
    }
}
