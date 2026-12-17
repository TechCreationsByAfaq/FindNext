package N0;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class c {
    public static final BoringLayout a(CharSequence r02, TextPaint r12, int r22, Layout.Alignment r32, float r42, float r52, BoringLayout.Metrics r6, boolean r7, boolean r8, TextUtils.TruncateAt r9, int r10) {
        return I.i.i(r02, r12, r22, r32, r42, r52, r6, r7, r8, r9, r10);
    }

    public static final BoringLayout.Metrics b(CharSequence r02, TextPaint r12, TextDirectionHeuristic r22) {
        return I.i.h(r02, r12, r22);
    }

    public static final boolean c(BoringLayout r02) {
        return I.i.w(r02);
    }
}
