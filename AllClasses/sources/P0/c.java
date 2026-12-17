package P0;

import N0.x;
import N0.z;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas r12, Paint r22, int r32, int r42, int r52, int r6, int r7, CharSequence r8, int r9, int r10, boolean r11, Layout r122) {
        if (r122 == null) goto L13;
        if (r22 == null) goto L14;
        int r33 = r122.getLineForOffset(r9);
        if (r33 != (r122.getLineCount() - 1)) goto L15;
        x r43 = z.f4121a;
        if (r122.getEllipsisCount(r33) <= 0) goto L16;
        float r23 = v0.c.N(r122, r33, r22) + v0.c.M(r122, r33, r22);
        if (r23 == 0.0f) goto L17;
        l.d(r12);
        r12.translate(r23, 0.0f);
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean r12) {
        return 0;
    }
}
