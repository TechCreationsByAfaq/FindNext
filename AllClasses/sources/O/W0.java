package o;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class W0 implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f13756a;

    public W0(SearchView r12) {
        this.f13756a = r12;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View r22, boolean r32) {
        SearchView r23 = this.f13756a;
        View.OnFocusChangeListener r02 = r23.f8845P;
        if (r02 == null) goto L6;
        r02.onFocusChange(r23, r32);
        return;
    }
}
