package o;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;

/* renamed from: o.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1441e0 {
    public static StaticLayout a(CharSequence r8, Layout.Alignment r9, int r10, TextView r11, TextPaint r12) {
        return new StaticLayout(r8, r12, r10, r9, r11.getLineSpacingMultiplier(), r11.getLineSpacingExtra(), r11.getIncludeFontPadding());
    }

    public static int b(TextView r02) {
        return r02.getMaxLines();
    }
}
