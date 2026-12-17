package O;

import android.content.Context;
import android.view.ViewGroup;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class r extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final int f4426a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4427b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f4428c;

    /* renamed from: d, reason: collision with root package name */
    public final I.v f4429d;

    /* renamed from: e, reason: collision with root package name */
    public int f4430e;

    public r(Context r52) {
        super(r52);
        this.f4426a = 5;
        ArrayList r02 = new ArrayList();
        this.f4427b = r02;
        ArrayList r12 = new ArrayList();
        this.f4428c = r12;
        this.f4429d = new I.v(17);
        setClipChildren(false);
        t r22 = new t(r52);
        addView(r22);
        r02.add(r22);
        r12.add(r22);
        this.f4430e = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final t a(s r7) {
        I.v r02 = this.f4429d;
        t r12 = (t) ((LinkedHashMap) r02.f2902b).get(r7);
        if (r12 == null) goto L5;
        return r12;
    L5:
        ArrayList r13 = this.f4428c;
        kotlin.jvm.internal.l.g(r13, "<this>");
        if (r13.isEmpty() == false) goto L8;
        Object r14 = null;
    L9:
        t r15 = (t) r14;
        LinkedHashMap r22 = (LinkedHashMap) r02.f2902b;
        LinkedHashMap r03 = (LinkedHashMap) r02.f2903c;
        if (r15 != null) goto L24;
        int r16 = this.f4430e;
        ArrayList r42 = this.f4427b;
        if (r16 <= AbstractC1546l.d0(r42)) goto L14;
        r15 = new t(getContext());
        addView(r15);
        r42.add(r15);
    L20:
        int r43 = this.f4430e;
        if (r43 >= (this.f4426a - 1)) goto L23;
        this.f4430e = r43 + 1;
        goto L24
    L23:
        this.f4430e = 0;
        goto L24
    L14:
        r15 = (t) r42.get(this.f4430e);
        s r44 = (s) r03.get(r15);
        if (r44 == null) goto L20;
        r44.U();
        t r52 = (t) r22.get(r44);
        if (r52 == null) goto L19;
        s r53 = (s) r03.remove(r52);
    L19:
        r22.remove(r44);
        r15.c();
    L24:
        r22.put(r7, r15);
        r03.put(r15, r7);
        return r15;
    L8:
        r14 = r13.remove(0);
        goto L9
    }

    @Override // android.view.View
    public final void onMeasure(int r12, int r22) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
    }
}
