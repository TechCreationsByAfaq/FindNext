package o;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* renamed from: o.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1418L implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13708a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13709b;

    public /* synthetic */ C1418L(Object r12, int r22) {
        this.f13708a = r22;
        this.f13709b = r12;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView r32, View r42, int r52, long r6) {
        switch(this.f13708a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((SearchView) this.f13709b).o(r52);
        return;
    L6:
        C1420N r33 = (C1420N) this.f13709b;
        r33.L.setSelection(r52);
        C1423Q r62 = r33.L;
        if (r62.getOnItemClickListener() == null) goto L9;
        r62.performItemClick(r42, r52, r33.f13717I.getItemId(r52));
    L9:
        r33.dismiss();
    }
}
