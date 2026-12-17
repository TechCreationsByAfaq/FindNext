package F1;

import android.content.Context;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class a {
    public static final boolean a(Context r12, String r22) {
        l.g(r12, "context");
        l.g(r22, "name");
        return r12.deleteSharedPreferences(r22);
    }
}
