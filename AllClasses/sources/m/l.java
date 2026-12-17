package m;

import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window;
import java.util.List;

/* loaded from: classes.dex */
public abstract class l {
    public static void a(Window.Callback r02, List<KeyboardShortcutGroup> r12, Menu r22, int r32) {
        r02.onProvideKeyboardShortcuts(r12, r22, r32);
    }
}
