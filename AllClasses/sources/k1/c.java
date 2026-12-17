package K1;

import S.C0467e0;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class c extends I1.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3436a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3437b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3438c;

    public c(C0467e0 r22, C2.f r32) {
        this.f3436a = 1;
        this.f3437b = r22;
        this.f3438c = r32;
    }

    @Override // I1.g
    public void a() {
        switch(this.f3436a) {
            case 1: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        ((C2.f) this.f3438c).f898b = U0.i.f6992a;
    }

    @Override // I1.g
    public final void b() {
        switch(this.f3436a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((C0467e0) this.f3437b).setValue(Boolean.TRUE);
        ((C2.f) this.f3438c).f898b = new U0.j(true);
        return;
    L6:
        TextView r02 = (TextView) ((WeakReference) this.f3437b).get();
        InputFilter r12 = (InputFilter) ((WeakReference) this.f3438c).get();
        if (r12 == null) goto L38;
        if (r02 == null) goto L47;
        InputFilter[] r22 = r02.getFilters();
        if (r22 == null) goto L48;
        int r42 = 0;
    L15:
        if (r42 >= r22.length) goto L50;
        if (r22[r42] == r12) goto L19;
        r42 = r42 + 1;
        goto L15
    L19:
        if (r02.isAttachedToWindow() == false) goto L41;
        CharSequence r13 = r02.getText();
        I1.j r23 = I1.j.a();
        if (r13 != null) goto L23;
        int r43 = 0;
    L24:
        CharSequence r24 = r23.f(0, r43, 0, r13);
        if (r13 == r24) goto L49;
        int r14 = Selection.getSelectionStart(r24);
        int r32 = Selection.getSelectionEnd(r24);
        r02.setText(r24);
        if ((r24 instanceof Spannable) == false) goto L42;
        Spannable r25 = (Spannable) r24;
        if (r14 < 0) goto L33;
        if (r32 < 0) goto L33;
        Selection.setSelection(r25, r14, r32);
        return;
    L33:
        if (r14 < 0) goto L35;
        Selection.setSelection(r25, r14);
        return;
    L35:
        if (r32 < 0) goto L45;
        Selection.setSelection(r25, r32);
        return;
    L45:
        return;
    L42:
        return;
    L49:
        return;
    L23:
        r23.getClass();
        r43 = r13.length();
        goto L24
    L41:
        return;
    L50:
        return;
    L48:
        return;
    L47:
        return;
    }

    public c(TextView r22, d r32) {
        this.f3436a = 0;
        this.f3437b = new WeakReference(r22);
        this.f3438c = new WeakReference(r32);
    }
}
