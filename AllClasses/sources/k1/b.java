package K1;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import m5.C1380c;

/* loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f3434a;

    /* renamed from: b, reason: collision with root package name */
    public final C1380c f3435b;

    public b(EditText r32, InputConnection r42, EditorInfo r52) {
        C1380c r02 = new C1380c();
        super(r42, false);
        this.f3434a = r32;
        this.f3435b = r02;
        if (I1.j.c() == false) goto L6;
        I1.j.a().h(r52);
        return;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r32, int r42) {
        Editable r02 = this.f3434a.getEditableText();
        this.f3435b.getClass();
        if (C1380c.i(this, r02, r32, r42, false) == false) goto L5;
    L6:
        return true;
    L5:
        if (super.deleteSurroundingText(r32, r42) == true) goto L6;
        return false;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r32, int r42) {
        Editable r02 = this.f3434a.getEditableText();
        this.f3435b.getClass();
        if (C1380c.i(this, r02, r32, r42, true) == false) goto L5;
        return true;
    L5:
        if (super.deleteSurroundingTextInCodePoints(r32, r42) == true) goto L10;
        return false;
    L10:
        return true;
    }
}
