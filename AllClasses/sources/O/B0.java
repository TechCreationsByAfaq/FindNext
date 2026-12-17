package o;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class B0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13661a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13662b;

    public /* synthetic */ B0(Object r12, int r22) {
        this.f13661a = r22;
        this.f13662b = r12;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView r12, View r22, int r32, long r42) {
        switch(this.f13661a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        ((SearchView) this.f13662b).p(r32);
        return;
    L7:
        if (r32 == (-1)) goto L12;
        C1475v0 r13 = ((H0) this.f13662b).f13683c;
        if (r13 == null) goto L13;
        r13.setListSelectionHidden(false);
        return;
    L13:
        return;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView r12) {
        int r13 = this.f13661a;
    }

    private final void a(AdapterView r12) {
    }

    private final void b(AdapterView r12) {
    }
}
