package f1;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class l {
    public static Notification.Builder a(Notification.Builder r02, Notification.Action r12) {
        return r02.addAction(r12);
    }

    public static Notification.Action.Builder b(Notification.Action.Builder r02, Bundle r12) {
        return r02.addExtras(r12);
    }

    public static Notification.Action.Builder c(Notification.Action.Builder r02, RemoteInput r12) {
        return r02.addRemoteInput(r12);
    }

    public static Notification.Action d(Notification.Action.Builder r02) {
        return r02.build();
    }

    public static Notification.Action.Builder e(int r12, CharSequence r22, PendingIntent r32) {
        return new Notification.Action.Builder(r12, r22, r32);
    }

    public static String f(Notification r02) {
        return r02.getGroup();
    }

    public static Notification.Builder g(Notification.Builder r02, String r12) {
        return r02.setGroup(r12);
    }

    public static Notification.Builder h(Notification.Builder r02, boolean r12) {
        return r02.setGroupSummary(r12);
    }

    public static Notification.Builder i(Notification.Builder r02, boolean r12) {
        return r02.setLocalOnly(r12);
    }

    public static Notification.Builder j(Notification.Builder r02, String r12) {
        return r02.setSortKey(r12);
    }
}
