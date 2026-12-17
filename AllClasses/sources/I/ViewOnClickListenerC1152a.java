package i;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import o.m1;

/* renamed from: i.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1152a implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12324b;

    public /* synthetic */ ViewOnClickListenerC1152a(Object r12, int r22) {
        this.f12323a = r22;
        this.f12324b = r12;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r32) {
        switch(this.f12323a) {
            case 0: goto L13;
            case 1: goto L11;
            default: goto L4;
        };
    L4:
        m1 r33 = ((Toolbar) this.f12324b).f8887Q;
        if (r33 != null) goto L7;
        n.n r34 = null;
    L8:
        if (r34 == null) goto L33;
        r34.collapseActionView();
        return;
    L33:
        return;
    L7:
        r34 = r33.f13869b;
        goto L8
    L11:
        ((m.a) this.f12324b).a();
        return;
    L13:
        C1156e r02 = (C1156e) this.f12324b;
        if (r32 != r02.g) goto L19;
        Message r12 = r02.f12353i;
        if (r12 == null) goto L19;
        Message r35 = Message.obtain(r12);
    L29:
        if (r35 == null) goto L31;
        r35.sendToTarget();
    L31:
        r02.f12344C.obtainMessage(1, r02.f12347b).sendToTarget();
        return;
    L19:
        if (r32 != r02.j) goto L24;
        Message r13 = r02.f12355l;
        if (r13 == null) goto L24;
        r35 = Message.obtain(r13);
    L24:
        if (r32 != r02.f12356m) goto L28;
        Message r36 = r02.f12358o;
        if (r36 == null) goto L28;
        r35 = Message.obtain(r36);
    L28:
        r35 = null;
        goto L29
    }
}
