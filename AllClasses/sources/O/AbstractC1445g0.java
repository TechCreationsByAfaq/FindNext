package o;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;

/* renamed from: o.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1445g0 {
    public static StaticLayout a(CharSequence r22, Layout.Alignment r32, int r42, int r52, TextView r6, TextPaint r7, AbstractC1451j0 r8) {
        StaticLayout.Builder r23 = StaticLayout.Builder.obtain(r22, 0, r22.length(), r7, r42);
        StaticLayout.Builder r33 = r23.setAlignment(r32).setLineSpacing(r6.getLineSpacingExtra(), r6.getLineSpacingMultiplier()).setIncludePad(r6.getIncludeFontPadding()).setBreakStrategy(r6.getBreakStrategy()).setHyphenationFrequency(r6.getHyphenationFrequency());
        if (r52 != (-1)) goto L5;
        r52 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L5:
        r33.setMaxLines(r52);
        r8.a(r23, r6);     // Catch: ClassCastException -> L8
    L10:
        return r23.build();
    L8:
        Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        goto L10
    }
}
