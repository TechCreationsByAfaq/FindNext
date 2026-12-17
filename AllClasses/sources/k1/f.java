package K1;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class f extends AbstractC0984a {
    public final TextView j;

    /* renamed from: k, reason: collision with root package name */
    public final d f3443k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3444l;

    public f(TextView r22) {
        this.j = r22;
        this.f3444l = true;
        this.f3443k = new d(r22);
    }

    @Override // d4.AbstractC0984a
    public final InputFilter[] E(InputFilter[] r7) {
        int r12 = 0;
        if (this.f3444l == true) goto L22;
        SparseArray r02 = new SparseArray(1);
        int r22 = 0;
    L6:
        if (r22 >= r7.length) goto L12;
        InputFilter r32 = r7[r22];
        if ((r32 instanceof d) == false) goto L10;
        r02.put(r22, r32);
    L10:
        r22 = r22 + 1;
        goto L6
    L12:
        if (r02.size() == 0) goto L39;
        int r23 = r7.length;
        InputFilter[] r33 = new InputFilter[r7.length - r02.size()];
        int r42 = 0;
    L15:
        if (r12 >= r23) goto L21;
        if (r02.indexOfKey(r12) >= 0) goto L19;
        r33[r42] = r7[r12];
        r42 = r42 + 1;
    L19:
        r12 = r12 + 1;
        goto L15
    L21:
        return r33;
    L39:
        return r7;
    L22:
        int r03 = r7.length;
        int r34 = 0;
    L23:
        d r43 = this.f3443k;
        if (r34 >= r03) goto L29;
        if (r7[r34] == r43) goto L40;
        r34 = r34 + 1;
        goto L23
    L40:
        return r7;
    L29:
        InputFilter[] r24 = new InputFilter[r7.length + 1];
        System.arraycopy(r7, 0, r24, 0, r03);
        r24[r03] = r43;
        return r24;
    }

    @Override // d4.AbstractC0984a
    public final boolean H() {
        return this.f3444l;
    }

    @Override // d4.AbstractC0984a
    public final void Q(boolean r12) {
        if (r12 == false) goto L5;
        a0();
        return;
    }

    @Override // d4.AbstractC0984a
    public final void R(boolean r22) {
        this.f3444l = r22;
        a0();
        TextView r23 = this.j;
        r23.setFilters(E(r23.getFilters()));
    }

    public final void a0() {
        TextView r02 = this.j;
        TransformationMethod r12 = r02.getTransformationMethod();
        if (this.f3444l == false) goto L12;
        if ((r12 instanceof j) == false) goto L8;
    L14:
        r02.setTransformationMethod(r12);
        return;
    L8:
        if ((r12 instanceof PasswordTransformationMethod) == true) goto L14;
        r12 = new j(r12);
        goto L14
    L12:
        if ((r12 instanceof j) == false) goto L14;
        r12 = ((j) r12).f3449a;
        goto L14
    }
}
