package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class b implements View.OnKeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f8919a;

    public b(SearchView r12) {
        this.f8919a = r12;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View r8, int r9, KeyEvent r10) {
        SearchView r02 = this.f8919a;
        if (r02.f8859g0 != null) goto L5;
        return false;
    L5:
        SearchView.SearchAutoComplete r12 = r02.f8864u;
        if (r12.isPopupShowing() == false) goto L41;
        if (r12.getListSelection() == (-1)) goto L41;
        if (r02.f8859g0 != null) goto L13;
        return false;
    L13:
        if (r02.f8849T != null) goto L16;
        return false;
    L16:
        if (r10.getAction() == 0) goto L18;
        return false;
    L18:
        if (r10.hasNoModifiers() == false) goto L51;
        if (r9 != 66) goto L21;
    L38:
        r02.o(r12.getListSelection());
    L54:
        return true;
    L21:
        if (r9 == 84) goto L38;
        if (r9 == 61) goto L38;
        if (r9 != 21) goto L28;
    L33:
        if (r9 != 21) goto L35;
        int r82 = 0;
    L36:
        r12.setSelection(r82);
        r12.setListSelection(0);
        r12.clearListSelection();
        r12.a();
        goto L54
    L35:
        r82 = r12.length();
        goto L36
    L28:
        if (r9 == 22) goto L33;
        if (r9 != 19) goto L52;
        r12.getListSelection();
        return false;
    L52:
        return false;
    L51:
        return false;
    L41:
        if (TextUtils.getTrimmedLength(r12.getText()) != 0) goto L44;
    L50:
        return false;
    L44:
        if (r10.hasNoModifiers() == false) goto L50;
        if (r10.getAction() != 1) goto L50;
        if (r9 != 66) goto L50;
        r8.cancelLongPress();
        r02.getContext().startActivity(r02.k(null, "android.intent.action.SEARCH", null, r12.getText().toString()));
        return true;
    }
}
