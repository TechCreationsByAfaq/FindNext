package f1;

import android.app.Notification;
import android.media.AudioAttributes;
import android.net.Uri;

/* loaded from: classes.dex */
public abstract class m {
    public static Notification.Builder a(Notification.Builder r02, String r12) {
        return r02.addPerson(r12);
    }

    public static Notification.Builder b(Notification.Builder r02, String r12) {
        return r02.setCategory(r12);
    }

    public static Notification.Builder c(Notification.Builder r02, int r12) {
        return r02.setColor(r12);
    }

    public static Notification.Builder d(Notification.Builder r02, Notification r12) {
        return r02.setPublicVersion(r12);
    }

    public static Notification.Builder e(Notification.Builder r02, Uri r12, Object r22) {
        return r02.setSound(r12, (AudioAttributes) r22);
    }

    public static Notification.Builder f(Notification.Builder r02, int r12) {
        return r02.setVisibility(r12);
    }
}
