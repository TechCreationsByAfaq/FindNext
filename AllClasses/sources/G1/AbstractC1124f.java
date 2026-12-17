package g1;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.Display;

/* renamed from: g1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1124f {
    public static Context a(Context r02, String r12) {
        return r02.createAttributionContext(r12);
    }

    public static String b(Context r02) {
        return r02.getAttributionTag();
    }

    public static Display c(Context r22) {
        return r22.getDisplay();
    L4:
        Log.w("ContextCompat", "The context:" + r22 + " is not associated with any display. Return a fallback display instead.");
        return ((DisplayManager) r22.getSystemService(DisplayManager.class)).getDisplay(0);
    }
}
