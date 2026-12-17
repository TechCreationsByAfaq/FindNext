package n1;

import android.content.Context;
import android.os.UserManager;

/* loaded from: classes.dex */
public abstract class n {
    public static boolean a(Context r12) {
        return ((UserManager) r12.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
