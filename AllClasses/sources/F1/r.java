package f1;

import android.app.Notification;
import android.content.LocusId;

/* loaded from: classes.dex */
public abstract class r {
    public static Notification.Builder a(Notification.Builder r02, boolean r12) {
        return r02.setAllowSystemGeneratedContextualActions(r12);
    }

    public static Notification.Builder b(Notification.Builder r02, Notification.BubbleMetadata r12) {
        return r02.setBubbleMetadata(r12);
    }

    public static Notification.Action.Builder c(Notification.Action.Builder r02, boolean r12) {
        return r02.setContextual(r12);
    }

    public static Notification.Builder d(Notification.Builder r02, Object r12) {
        return r02.setLocusId((LocusId) r12);
    }
}
