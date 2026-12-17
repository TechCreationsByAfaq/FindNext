package o;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class U0 implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f13753a;

    public U0(SearchView r12) {
        this.f13753a = r12;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence r22, int r32, int r42, int r52) {
        SearchView r33 = this.f13753a;
        Editable r43 = r33.f8864u.getText();
        r33.f8856d0 = r43;
        boolean r44 = TextUtils.isEmpty(r43);
        r33.w(!r44);
        int r02 = 8;
        if (r33.f8855c0 == true) goto L5;
    L8:
        r33.f8834B.setVisibility(r02);
        r33.s();
        r33.v();
        r22.toString();
        return;
    L5:
        if (r33.f8848S == true) goto L8;
        if (r44 == false) goto L8;
        r33.f8869z.setVisibility(8);
        r02 = 0;
        goto L8
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable r12) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence r12, int r22, int r32, int r42) {
    }
}
