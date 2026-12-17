package androidx.appcompat.widget;

import android.widget.AutoCompleteTextView;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public abstract class c {
    public static void a(AutoCompleteTextView r02) {
        r02.refreshAutoCompleteResults();
    }

    public static void b(SearchView.SearchAutoComplete r02, int r12) {
        r02.setInputMethodMode(r12);
    }
}
