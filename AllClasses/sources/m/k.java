package m;

import android.view.ActionMode;
import android.view.SearchEvent;
import android.view.Window;

/* loaded from: classes.dex */
public abstract class k {
    public static boolean a(Window.Callback r02, SearchEvent r12) {
        return r02.onSearchRequested(r12);
    }

    public static ActionMode b(Window.Callback r02, ActionMode.Callback r12, int r22) {
        return r02.onWindowStartingActionMode(r12, r22);
    }
}
