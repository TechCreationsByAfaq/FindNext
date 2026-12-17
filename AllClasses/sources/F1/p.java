package f1;

import android.app.Notification;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class p {
    public static Notification.Builder a(Context r12, String r22) {
        return new Notification.Builder(r12, r22);
    }

    public static Notification.Builder b(Notification.Builder r02, int r12) {
        return r02.setBadgeIconType(r12);
    }

    public static Notification.Builder c(Notification.Builder r02, boolean r12) {
        return r02.setColorized(r12);
    }

    public static Notification.Builder d(Notification.Builder r02, int r12) {
        return r02.setGroupAlertBehavior(r12);
    }

    public static Notification.Builder e(Notification.Builder r02, CharSequence r12) {
        return r02.setSettingsText(r12);
    }

    public static Notification.Builder f(Notification.Builder r02, String r12) {
        return r02.setShortcutId(r12);
    }

    public static Notification.Builder g(Notification.Builder r02, long r12) {
        return r02.setTimeoutAfter(r12);
    }
}
