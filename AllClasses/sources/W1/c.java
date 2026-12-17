package w1;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f16338a = null;

    static {
        f16338a = new String[0];
    }

    public static void a(EditorInfo r12, CharSequence r13) {
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 30) goto L5;
        AbstractC1846b.a(r12, r13);
        return;
    L5:
        r13.getClass();
        if (r32 < 30) goto L8;
        AbstractC1846b.a(r12, r13);
        return;
    L8:
        int r33 = r12.initialSelStart;
        int r42 = r12.initialSelEnd;
        if (r33 <= r42) goto L11;
        int r52 = r42;
    L12:
        if (r33 > r42) goto L15;
        r33 = r42;
    L15:
        int r43 = r13.length();
        if (r52 < 0) goto L44;
        if (r33 > r43) goto L44;
        int r7 = r12.inputType & 4095;
        if (r7 != 129) goto L22;
    L43:
        b(r12, null, 0, 0);
        return;
    L22:
        if (r7 == 225) goto L43;
        if (r7 == 18) goto L43;
        if (r43 > 2048) goto L28;
        b(r12, r13, r52, r33);
        return;
    L28:
        int r44 = r33 - r52;
        if (r44 <= 1024) goto L31;
        int r6 = 0;
    L32:
        int r02 = 2048 - r6;
        int r72 = Math.min(r13.length() - r33, r02 - Math.min(r52, (int) (r02 * 0.8d)));
        int r03 = Math.min(r52, r02 - r72);
        int r53 = r52 - r03;
        if (Character.isLowSurrogate(r13.charAt(r53)) == false) goto L36;
        r53 = r53 + 1;
        r03 = r03 - 1;
    L36:
        if (Character.isHighSurrogate(r13.charAt((r33 + r72) - 1)) == false) goto L38;
        r72 = r72 - 1;
    L38:
        int r8 = r03 + r6;
        int r9 = r8 + r72;
        if (r6 == r44) goto L41;
        CharSequence r132 = TextUtils.concat(new CharSequence[]{r13.subSequence(r53, r53 + r03), r13.subSequence(r33, r72 + r33)});
    L42:
        b(r12, r132, r03, r8);
        return;
    L41:
        r132 = r13.subSequence(r53, r9 + r53);
        goto L42
    L31:
        r6 = r44;
    L44:
        b(r12, null, 0, 0);
        return;
    L11:
        r52 = r33;
        goto L12
    }

    public static void b(EditorInfo r22, CharSequence r32, int r42, int r52) {
        if (r22.extras != null) goto L5;
        r22.extras = new Bundle();
    L5:
        if (r32 == null) goto L7;
        SpannableStringBuilder r02 = new SpannableStringBuilder(r32);
    L8:
        r22.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", r02);
        r22.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", r42);
        r22.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", r52);
        return;
    L7:
        r02 = null;
        goto L8
    }
}
