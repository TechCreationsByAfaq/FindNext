package f1;

import android.app.NotificationManager;

/* loaded from: classes.dex */
public abstract class t {
    public static boolean a(NotificationManager r02) {
        return r02.areNotificationsEnabled();
    }

    public static int b(NotificationManager r02) {
        return r02.getImportance();
    }
}
