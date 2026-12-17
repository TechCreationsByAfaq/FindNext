package f1;

import android.app.Notification;
import android.app.Person;

/* loaded from: classes.dex */
public abstract class q {
    public static Notification.Builder a(Notification.Builder r02, Person r12) {
        return r02.addPerson(r12);
    }

    public static Notification.Action.Builder b(Notification.Action.Builder r02, int r12) {
        return r02.setSemanticAction(r12);
    }
}
