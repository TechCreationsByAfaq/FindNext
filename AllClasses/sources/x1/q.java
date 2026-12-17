package x1;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import r1.C1649g;
import r1.InterfaceC1648f;
import r1.InterfaceC1659q;

/* loaded from: classes.dex */
public final class q implements InterfaceC1659q {
    public final C1649g a(View r10, C1649g r11) {
        if (Log.isLoggable("ReceiveContent", 3) == false) goto L6;
        Log.d("ReceiveContent", "onReceive: " + r11);
    L6:
        if (r11.f15313a.i() != 2) goto L8;
        return r11;
    L8:
        InterfaceC1648f r112 = r11.f15313a;
        ClipData r02 = r112.b();
        int r113 = r112.f();
        TextView r102 = (TextView) r10;
        Editable r12 = (Editable) r102.getText();
        Context r103 = r102.getContext();
        int r32 = 0;
        boolean r42 = false;
    L10:
        if (r32 >= r02.getItemCount()) goto L22;
        ClipData.Item r52 = r02.getItemAt(r32);
        if ((r113 & 1) == 0) goto L16;
        CharSequence r53 = r52.coerceToText(r103);
        if ((r53 instanceof Spanned) == false) goto L17;
        r53 = r53.toString();
    L17:
        if (r53 == null) goto L21;
        if (r42 == true) goto L20;
        int r43 = Selection.getSelectionStart(r12);
        int r7 = Selection.getSelectionEnd(r12);
        int r8 = Math.max(0, Math.min(r43, r7));
        int r44 = Math.max(0, Math.max(r43, r7));
        Selection.setSelection(r12, r44);
        r12.replace(r8, r44, r53);
        r42 = true;
        goto L21
    L20:
        r12.insert(Selection.getSelectionEnd(r12), "\n");
        r12.insert(Selection.getSelectionEnd(r12), r53);
    L21:
        r32 = r32 + 1;
        goto L10
    L16:
        r53 = r52.coerceToStyledText(r103);
        goto L17
    L22:
        return null;
    }
}
