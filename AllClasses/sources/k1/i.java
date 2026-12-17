package K1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class i implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f3446a;

    /* renamed from: b, reason: collision with root package name */
    public h f3447b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3448c;

    public i(EditText r12) {
        this.f3446a = r12;
        this.f3448c = true;
    }

    public static void a(EditText r42, int r52) {
        if (r52 != 1) goto L20;
        if (r42 != null) goto L6;
        return;
    L6:
        if (r42.isAttachedToWindow() == false) goto L22;
        Editable r43 = r42.getEditableText();
        int r53 = Selection.getSelectionStart(r43);
        int r02 = Selection.getSelectionEnd(r43);
        I1.j r12 = I1.j.a();
        if (r43 != null) goto L10;
        int r32 = 0;
    L11:
        r12.f(0, r32, 0, r43);
        if (r53 < 0) goto L15;
        if (r02 < 0) goto L15;
        Selection.setSelection(r43, r53, r02);
        return;
    L15:
        if (r53 < 0) goto L17;
        Selection.setSelection(r43, r53);
        return;
    L17:
        if (r02 < 0) goto L25;
        Selection.setSelection(r43, r02);
        return;
    L25:
        return;
    L10:
        r12.getClass();
        r32 = r43.length();
        goto L11
    L22:
        return;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence r32, int r42, int r52, int r6) {
        EditText r02 = this.f3446a;
        if (r02.isInEditMode() == false) goto L5;
        return;
    L5:
        if (this.f3448c == true) goto L7;
        return;
    L7:
        if (I1.j.c() == false) goto L30;
        if (r52 <= r6) goto L11;
        return;
    L11:
        if ((r32 instanceof Spannable) == false) goto L28;
        int r53 = I1.j.a().b();
        if (r53 != 0) goto L15;
    L20:
        I1.j r33 = I1.j.a();
        if (this.f3447b != null) goto L23;
        this.f3447b = new h(r02);
    L23:
        r33.g(this.f3447b);
        return;
    L15:
        if (r53 != 1) goto L17;
        I1.j r54 = I1.j.a();
        int r62 = r6 + r42;
        r54.f(r42, r62, 0, (Spannable) r32);
        return;
    L17:
        if (r53 == 3) goto L20;
        return;
    L28:
        return;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable r12) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence r12, int r22, int r32, int r42) {
    }
}
