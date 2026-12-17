package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f8918a;

    public a(SearchView r12) {
        this.f8918a = r12;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r42) {
        SearchView r02 = this.f8918a;
        ImageView r12 = r02.f8868y;
        SearchView.SearchAutoComplete r22 = r02.f8864u;
        if (r42 != r12) goto L8;
        r02.x(false);
        r22.requestFocus();
        r22.setImeVisibility(true);
        View.OnClickListener r43 = r02.f8846Q;
        if (r43 == null) goto L34;
        r43.onClick(r02);
        return;
    L34:
        return;
    L8:
        if (r42 != r02.f8833A) goto L11;
        r02.n();
        return;
    L11:
        if (r42 != r02.f8869z) goto L14;
        r02.r();
        return;
    L14:
        if (r42 != r02.f8834B) goto L30;
        SearchableInfo r44 = r02.f8859g0;
        if (r44 == null) goto L42;
    L29:
        Log.w("SearchView", "Could not find voice search activity");
        return;
    L19:
        if (r44.getVoiceSearchLaunchWebSearch() == false) goto L26;
        Intent r23 = new Intent(r02.M);     // Catch: ActivityNotFoundException -> L29
        ComponentName r45 = r44.getSearchActivity();     // Catch: ActivityNotFoundException -> L29
        if (r45 != null) goto L23;
        String r46 = null;
    L24:
        r23.putExtra("calling_package", r46);     // Catch: ActivityNotFoundException -> L29
        r02.getContext().startActivity(r23);     // Catch: ActivityNotFoundException -> L29
        return;
    L23:
        r46 = r45.flattenToShortString();     // Catch: ActivityNotFoundException -> L29
        goto L24
    L26:
        if (r44.getVoiceSearchLaunchRecognizer() == false) goto L39;
        Intent r47 = r02.l(r02.N, r44);     // Catch: ActivityNotFoundException -> L29
        r02.getContext().startActivity(r47);     // Catch: ActivityNotFoundException -> L29
        return;
    L39:
        return;
    L42:
        return;
    L30:
        if (r42 != r22) goto L41;
        r02.m();
        return;
    }
}
