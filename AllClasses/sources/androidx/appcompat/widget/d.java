package androidx.appcompat.widget;

import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView.SearchAutoComplete f8920a;

    public d(SearchView.SearchAutoComplete r12) {
        this.f8920a = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchView.SearchAutoComplete r02 = this.f8920a;
        if (r02.f8872l == false) goto L6;
        ((InputMethodManager) r02.getContext().getSystemService("input_method")).showSoftInput(r02, 0);
        r02.f8872l = false;
        return;
    }
}
