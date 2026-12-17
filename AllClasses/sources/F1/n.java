package f1;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;

/* loaded from: classes.dex */
public abstract class n {
    public static Notification.Action.Builder a(Icon r12, CharSequence r22, PendingIntent r32) {
        return new Notification.Action.Builder(r12, r22, r32);
    }

    public static Notification.Builder b(Notification.Builder r02, Icon r12) {
        return r02.setLargeIcon(r12);
    }

    public static Notification.Builder c(Notification.Builder r02, Object r12) {
        return r02.setSmallIcon((Icon) r12);
    }
}
