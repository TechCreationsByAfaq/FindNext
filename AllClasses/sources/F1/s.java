package f1;

import android.app.Notification;

/* loaded from: classes.dex */
public abstract class s {
    public static Notification.Action.Builder a(Notification.Action.Builder r02, boolean r12) {
        return r02.setAuthenticationRequired(r12);
    }

    public static Notification.Builder b(Notification.Builder r02, int r12) {
        return r02.setForegroundServiceBehavior(r12);
    }
}
