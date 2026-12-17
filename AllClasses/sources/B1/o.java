package b1;

import B.O;
import D0.j0;
import E0.AbstractC0169a;
import S.C0484n;
import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import b0.InterfaceC0721i;
import b0.InterfaceC0722j;

/* loaded from: classes.dex */
public final class o extends i {

    /* renamed from: B, reason: collision with root package name */
    public final View f9527B;

    /* renamed from: C, reason: collision with root package name */
    public final w0.d f9528C;

    /* renamed from: D, reason: collision with root package name */
    public InterfaceC0721i f9529D;

    /* renamed from: E, reason: collision with root package name */
    public B5.c f9530E;

    /* renamed from: F, reason: collision with root package name */
    public B5.c f9531F;

    /* renamed from: G, reason: collision with root package name */
    public B5.c f9532G;

    public o(Context r9, B5.c r10, C0484n r11, InterfaceC0722j r12, int r13, j0 r14) {
        View r102 = (View) r10.invoke(r9);
        w0.d r7 = new w0.d();
        super(r9, r11, r13, r7, r102, r14);
        this.f9527B = r102;
        this.f9528C = r7;
        setClipChildren(false);
        String r92 = String.valueOf(r13);
        SparseArray<Parcelable> r112 = null;
        if (r12 == null) goto L5;
        Object r132 = r12.c(r92);
    L7:
        if ((r132 instanceof SparseArray) == false) goto L9;
        r112 = (SparseArray) r132;
    L9:
        if (r112 == null) goto L11;
        r102.restoreHierarchyState(r112);
    L11:
        if (r12 == null) goto L13;
        setSavableRegistryEntry(r12.d(r92, new h(this, 2)));
    L13:
        C0727a r93 = C0727a.f9466e;
        this.f9530E = r93;
        this.f9531F = r93;
        this.f9532G = r93;
        return;
    L5:
        r132 = null;
        goto L7
    }

    public static final void l(o r12) {
        r12.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(InterfaceC0721i r22) {
        InterfaceC0721i r02 = this.f9529D;
        if (r02 == null) goto L5;
        ((O) r02).K();
    L5:
        this.f9529D = r22;
    }

    public final w0.d getDispatcher() {
        return this.f9528C;
    }

    public final B5.c getReleaseBlock() {
        return this.f9532G;
    }

    public final B5.c getResetBlock() {
        return this.f9531F;
    }

    public /* bridge */ /* synthetic */ AbstractC0169a getSubCompositionView() {
        return null;
    }

    public final B5.c getUpdateBlock() {
        return this.f9530E;
    }

    public final void setReleaseBlock(B5.c r22) {
        this.f9532G = r22;
        setRelease(new h(this, 3));
    }

    public final void setResetBlock(B5.c r22) {
        this.f9531F = r22;
        setReset(new h(this, 4));
    }

    public final void setUpdateBlock(B5.c r22) {
        this.f9530E = r22;
        setUpdate(new h(this, 5));
    }

    public View getViewRoot() {
        return this;
    }
}
