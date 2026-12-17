package f1;

import android.app.Notification;
import android.widget.RemoteViews;

/* loaded from: classes.dex */
public abstract class o {
    public static Notification.Action.Builder a(Notification.Action.Builder r02, boolean r12) {
        return r02.setAllowGeneratedReplies(r12);
    }

    public static Notification.Builder b(Notification.Builder r02, RemoteViews r12) {
        return r02.setCustomBigContentView(r12);
    }

    public static Notification.Builder c(Notification.Builder r02, RemoteViews r12) {
        return r02.setCustomContentView(r12);
    }

    public static Notification.Builder d(Notification.Builder r02, RemoteViews r12) {
        return r02.setCustomHeadsUpContentView(r12);
    }

    public static Notification.Builder e(Notification.Builder r02, CharSequence[] r12) {
        return r02.setRemoteInputHistory(r12);
    }
}
