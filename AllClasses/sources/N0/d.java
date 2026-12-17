package N0;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class d {
    public static final BoringLayout a(CharSequence r12, TextPaint r13, int r14, Layout.Alignment r15, float r16, float r17, BoringLayout.Metrics r18, boolean r19, TextUtils.TruncateAt r20, int r21) {
        return new BoringLayout(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public static final BoringLayout.Metrics b(CharSequence r22, TextPaint r32, TextDirectionHeuristic r42) {
        if (r42.isRtl(r22, 0, r22.length()) == false) goto L5;
        return null;
    L5:
        return BoringLayout.isBoring(r22, r32, null);
    }
}
