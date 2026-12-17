package o;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import r1.C1646d;
import r1.InterfaceC1645c;

/* renamed from: o.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1409C {
    public static boolean a(DragEvent r22, TextView r32, Activity r42) {
        r42.requestDragAndDropPermissions(r22);
        int r43 = r32.getOffsetForPosition(r22.getX(), r22.getY());
        r32.beginBatchEdit();
        Selection.setSelection((Spannable) r32.getText(), r43);     // Catch: Throwable -> L10
        ClipData r23 = r22.getClipData();     // Catch: Throwable -> L10
        if (Build.VERSION.SDK_INT < 31) goto L6;
        InterfaceC1645c r44 = new x2.i(r23, 3);     // Catch: Throwable -> L10
    L7:
        r1.N.f(r32, r44.a());     // Catch: Throwable -> L10
        r32.endBatchEdit();
        return true;
    L6:
        C1646d r45 = new C1646d();     // Catch: Throwable -> L10
        r45.f15303b = r23;     // Catch: Throwable -> L10
        r45.f15304c = 3;     // Catch: Throwable -> L10
        r44 = r45;
    L10:
        th = move-exception;
        r32.endBatchEdit();
        throw th;
    }

    public static boolean b(DragEvent r22, View r32, Activity r42) {
        r42.requestDragAndDropPermissions(r22);
        ClipData r23 = r22.getClipData();
        if (Build.VERSION.SDK_INT < 31) goto L5;
        InterfaceC1645c r43 = new x2.i(r23, 3);
    L6:
        r1.N.f(r32, r43.a());
        return true;
    L5:
        C1646d r44 = new C1646d();
        r44.f15303b = r23;
        r44.f15304c = 3;
        r43 = r44;
        goto L6
    }
}
