package i;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: i.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1153b implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1156e f12325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1154c f12326b;

    public C1153b(C1154c r12, C1156e r22) {
        this.f12326b = r12;
        this.f12325a = r22;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView r12, View r22, int r32, long r42) {
        C1154c r13 = this.f12326b;
        DialogInterface.OnClickListener r23 = r13.f12339o;
        C1156e r43 = this.f12325a;
        r23.onClick(r43.f12347b, r32);
        if (r13.f12340p == true) goto L6;
        r43.f12347b.dismiss();
        return;
    }
}
