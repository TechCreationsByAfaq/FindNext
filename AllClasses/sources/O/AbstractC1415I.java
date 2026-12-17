package o;

import android.content.res.Resources;
import android.widget.ThemedSpinnerAdapter;
import java.util.Objects;

/* renamed from: o.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1415I {
    public static void a(ThemedSpinnerAdapter r12, Resources.Theme r22) {
        if (Objects.equals(r12.getDropDownViewTheme(), r22) == true) goto L6;
        r12.setDropDownViewTheme(r22);
        return;
    }
}
