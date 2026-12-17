package E0;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;

/* renamed from: E0.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0218v0 implements InterfaceC0216u0 {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f2129a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f2130b;

    public C0218v0(ArrayList r52, ArrayList r6) {
        int r02 = r52.size();
        this.f2129a = new int[r02];
        this.f2130b = new float[r02];
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        this.f2129a[r12] = ((Integer) r52.get(r12)).intValue();
        this.f2130b[r12] = ((Float) r6.get(r12)).floatValue();
        r12 = r12 + 1;
        goto L3
    }

    @Override // E0.InterfaceC0216u0
    public void a(View r12, float[] r22) {
        l0.G.d(r22);
        b(r12, r22);
    }

    public void b(View r52, float[] r6) {
        Object r02 = r52.getParent();
        boolean r12 = r02 instanceof View;
        float[] r22 = this.f2130b;
        if (r12 == false) goto L5;
        b((View) r02, r6);
        l0.G.d(r22);
        l0.G.h(r22, -r52.getScrollX(), -r52.getScrollY());
        Y.x(r6, r22);
        float r03 = r52.getLeft();
        float r13 = r52.getTop();
        l0.G.d(r22);
        l0.G.h(r22, r03, r13);
        Y.x(r6, r22);
    L6:
        Matrix r53 = r52.getMatrix();
        if (r53.isIdentity() == true) goto L10;
        l0.M.y(r53, r22);
        Y.x(r6, r22);
        return;
    L10:
        return;
    L5:
        int[] r04 = this.f2129a;
        r52.getLocationInWindow(r04);
        l0.G.d(r22);
        l0.G.h(r22, -r52.getScrollX(), -r52.getScrollY());
        Y.x(r6, r22);
        float r14 = r04[0];
        float r05 = r04[1];
        l0.G.d(r22);
        l0.G.h(r22, r14, r05);
        Y.x(r6, r22);
        goto L6
    }

    public C0218v0(int r12, int r22) {
        this.f2129a = new int[]{r12, r22};
        this.f2130b = new float[]{0.0f, 1.0f};
    }

    public C0218v0(int r12, int r22, int r32) {
        this.f2129a = new int[]{r12, r22, r32};
        this.f2130b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public C0218v0(float[] r12) {
        this.f2130b = r12;
        this.f2129a = new int[2];
    }
}
