package Y1;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import r.C1596e;

/* loaded from: classes.dex */
public final class k extends l {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f7400a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7401b;

    /* renamed from: c, reason: collision with root package name */
    public float f7402c;

    /* renamed from: d, reason: collision with root package name */
    public float f7403d;

    /* renamed from: e, reason: collision with root package name */
    public float f7404e;

    /* renamed from: f, reason: collision with root package name */
    public float f7405f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f7406h;

    /* renamed from: i, reason: collision with root package name */
    public float f7407i;
    public final Matrix j;

    /* renamed from: k, reason: collision with root package name */
    public String f7408k;

    public k() {
        this.f7400a = new Matrix();
        this.f7401b = new ArrayList();
        this.f7402c = 0.0f;
        this.f7403d = 0.0f;
        this.f7404e = 0.0f;
        this.f7405f = 1.0f;
        this.g = 1.0f;
        this.f7406h = 0.0f;
        this.f7407i = 0.0f;
        this.j = new Matrix();
        this.f7408k = null;
    }

    @Override // Y1.l
    public final boolean a() {
        int r12 = 0;
    L3:
        ArrayList r22 = this.f7401b;
        if (r12 >= r22.size()) goto L10;
        if (((l) r22.get(r12)).a() == true) goto L7;
        r12 = r12 + 1;
        goto L3
    L7:
        return true;
    L10:
        return false;
    }

    @Override // Y1.l
    public final boolean b(int[] r52) {
        int r02 = 0;
        boolean r12 = false;
    L3:
        ArrayList r22 = this.f7401b;
        if (r02 >= r22.size()) goto L6;
        r12 = r12 | ((l) r22.get(r02)).b(r52);
        r02 = r02 + 1;
        goto L3
    L6:
        return r12;
    }

    public final void c() {
        Matrix r02 = this.j;
        r02.reset();
        r02.postTranslate(-this.f7403d, -this.f7404e);
        r02.postScale(this.f7405f, this.g);
        r02.postRotate(this.f7402c, 0.0f, 0.0f);
        r02.postTranslate(this.f7406h + this.f7403d, this.f7407i + this.f7404e);
    }

    public String getGroupName() {
        return this.f7408k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.f7403d;
    }

    public float getPivotY() {
        return this.f7404e;
    }

    public float getRotation() {
        return this.f7402c;
    }

    public float getScaleX() {
        return this.f7405f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.f7406h;
    }

    public float getTranslateY() {
        return this.f7407i;
    }

    public void setPivotX(float r22) {
        if (r22 == this.f7403d) goto L6;
        this.f7403d = r22;
        c();
        return;
    }

    public void setPivotY(float r22) {
        if (r22 == this.f7404e) goto L6;
        this.f7404e = r22;
        c();
        return;
    }

    public void setRotation(float r22) {
        if (r22 == this.f7402c) goto L6;
        this.f7402c = r22;
        c();
        return;
    }

    public void setScaleX(float r22) {
        if (r22 == this.f7405f) goto L6;
        this.f7405f = r22;
        c();
        return;
    }

    public void setScaleY(float r22) {
        if (r22 == this.g) goto L6;
        this.g = r22;
        c();
        return;
    }

    public void setTranslateX(float r22) {
        if (r22 == this.f7406h) goto L6;
        this.f7406h = r22;
        c();
        return;
    }

    public void setTranslateY(float r22) {
        if (r22 == this.f7407i) goto L6;
        this.f7407i = r22;
        c();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(k r7, C1596e r8) {
        this.f7400a = new Matrix();
        this.f7401b = new ArrayList();
        this.f7402c = 0.0f;
        this.f7403d = 0.0f;
        this.f7404e = 0.0f;
        this.f7405f = 1.0f;
        this.g = 1.0f;
        this.f7406h = 0.0f;
        this.f7407i = 0.0f;
        Matrix r22 = new Matrix();
        this.j = r22;
        this.f7408k = null;
        this.f7402c = r7.f7402c;
        this.f7403d = r7.f7403d;
        this.f7404e = r7.f7404e;
        this.f7405f = r7.f7405f;
        this.g = r7.g;
        this.f7406h = r7.f7406h;
        this.f7407i = r7.f7407i;
        String r32 = r7.f7408k;
        this.f7408k = r32;
        if (r32 == null) goto L5;
        r8.put(r32, this);
    L5:
        r22.set(r7.j);
        ArrayList r72 = r7.f7401b;
        int r23 = 0;
    L7:
        if (r23 >= r72.size()) goto L23;
        Object r33 = r72.get(r23);
        if ((r33 instanceof k) == false) goto L12;
        this.f7401b.add(new k((k) r33, r8));
    L20:
        r23 = r23 + 1;
        goto L7
    L12:
        if ((r33 instanceof j) == false) goto L15;
        j r34 = (j) r33;
        j r42 = new j(r34);
        r42.f7392e = 0.0f;
        r42.g = 1.0f;
        r42.f7394h = 1.0f;
        r42.f7395i = 0.0f;
        r42.j = 1.0f;
        r42.f7396k = 0.0f;
        r42.f7397l = Paint.Cap.BUTT;
        r42.f7398m = Paint.Join.MITER;
        r42.f7399n = 4.0f;
        r42.f7391d = r34.f7391d;
        r42.f7392e = r34.f7392e;
        r42.g = r34.g;
        r42.f7393f = r34.f7393f;
        r42.f7411c = r34.f7411c;
        r42.f7394h = r34.f7394h;
        r42.f7395i = r34.f7395i;
        r42.j = r34.j;
        r42.f7396k = r34.f7396k;
        r42.f7397l = r34.f7397l;
        r42.f7398m = r34.f7398m;
        r42.f7399n = r34.f7399n;
        i r43 = r42;
    L17:
        this.f7401b.add(r43);
        Object r35 = r43.f7410b;
        if (r35 == null) goto L20;
        r8.put(r35, r43);
        goto L20
    L15:
        if ((r33 instanceof i) == false) goto L22;
        r43 = new i((i) r33);
        goto L17
    L22:
        throw new IllegalStateException("Unknown object in the tree!");
    }
}
