package o;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;

/* renamed from: o.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1447h0 extends AbstractC1451j0 {
    public C1447h0() {
    }

    @Override // o.AbstractC1451j0
    public void a(StaticLayout.Builder r32, TextView r42) {
        r32.setTextDirection((TextDirectionHeuristic) C1453k0.e(r42, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
    }
}
