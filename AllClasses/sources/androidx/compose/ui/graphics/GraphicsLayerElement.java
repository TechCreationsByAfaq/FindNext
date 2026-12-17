package androidx.compose.ui.graphics;

import D0.AbstractC0124f;
import D0.V;
import D0.d0;
import e0.AbstractC1005p;
import f5.f;
import i0.C1180c;
import kotlin.jvm.internal.l;
import l0.C1292u;
import l0.M;
import l0.S;
import l0.T;
import l0.W;

/* loaded from: classes.dex */
final class GraphicsLayerElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f9071a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9072b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9073c;

    /* renamed from: d, reason: collision with root package name */
    public final float f9074d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9075e;

    /* renamed from: f, reason: collision with root package name */
    public final S f9076f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final long f9077h;

    /* renamed from: i, reason: collision with root package name */
    public final long f9078i;

    public GraphicsLayerElement(float r12, float r22, float r32, float r42, long r52, S r7, boolean r8, long r9, long r11) {
        this.f9071a = r12;
        this.f9072b = r22;
        this.f9073c = r32;
        this.f9074d = r42;
        this.f9075e = r52;
        this.f9076f = r7;
        this.g = r8;
        this.f9077h = r9;
        this.f9078i = r11;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof GraphicsLayerElement) == true) goto L8;
        return false;
    L8:
        GraphicsLayerElement r82 = (GraphicsLayerElement) r8;
        float r12 = r82.f9071a;
        if (Float.compare(this.f9071a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f9072b, r82.f9072b) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f9073c, r82.f9073c) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(0.0f, 0.0f) == 0) goto L21;
        return false;
    L21:
        if (Float.compare(0.0f, 0.0f) == 0) goto L24;
        return false;
    L24:
        if (Float.compare(this.f9074d, r82.f9074d) == 0) goto L27;
        return false;
    L27:
        if (Float.compare(0.0f, 0.0f) == 0) goto L30;
        return false;
    L30:
        if (Float.compare(0.0f, 0.0f) == 0) goto L33;
        return false;
    L33:
        if (Float.compare(0.0f, 0.0f) == 0) goto L36;
        return false;
    L36:
        if (Float.compare(8.0f, 8.0f) == 0) goto L38;
        return false;
    L38:
        int r13 = W.f13036c;
        if (this.f9075e == r82.f9075e) goto L41;
        return false;
    L41:
        if (l.c(this.f9076f, r82.f9076f) == true) goto L44;
        return false;
    L44:
        if (this.g == r82.g) goto L47;
        return false;
    L47:
        if (l.c(null, null) == true) goto L50;
        return false;
    L50:
        if (C1292u.c(this.f9077h, r82.f9077h) == true) goto L53;
        return false;
    L53:
        if (C1292u.c(this.f9078i, r82.f9078i) == true) goto L56;
        return false;
    L56:
        if (M.o(0) == true) goto L58;
        return false;
    L58:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f9071a) * 31;
        int r03 = f.o(this.f9072b, r02, 31);
        int r04 = f.o(0.0f, f.o(0.0f, f.o(this.f9073c, r03, 31), 31), 31);
        int r05 = f.o(8.0f, f.o(0.0f, f.o(0.0f, f.o(0.0f, f.o(this.f9074d, r04, 31), 31), 31), 31), 31);
        int r22 = W.f13036c;
        long r32 = this.f9075e;
        int r23 = (((int) (r32 ^ (r32 >>> 32))) + r05) * 31;
        int r06 = (this.f9076f.hashCode() + r23) * 31;
        if (this.g == false) goto L5;
        int r24 = 1231;
    L7:
        return f.p(f.p((r06 + r24) * 961, this.f9077h, 31), this.f9078i, 31);
    L5:
        r24 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        T r02 = new T();
        r02.f13025s = this.f9071a;
        r02.f13026t = this.f9072b;
        r02.f13027u = this.f9073c;
        r02.f13028v = this.f9074d;
        r02.f13029w = 8.0f;
        r02.f13030x = this.f9075e;
        r02.f13031y = this.f9076f;
        r02.f13032z = this.g;
        r02.f13022A = this.f9077h;
        r02.f13023B = this.f9078i;
        r02.f13024C = new C1180c(r02, 2);
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        T r33 = (T) r32;
        r33.f13025s = this.f9071a;
        r33.f13026t = this.f9072b;
        r33.f13027u = this.f9073c;
        r33.f13028v = this.f9074d;
        r33.f13029w = 8.0f;
        r33.f13030x = this.f9075e;
        r33.f13031y = this.f9076f;
        r33.f13032z = this.g;
        r33.f13022A = this.f9077h;
        r33.f13023B = this.f9078i;
        d0 r02 = AbstractC0124f.t(r33, 2).f1243r;
        if (r02 == null) goto L6;
        r02.Y0(r33.f13024C, true);
        return;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("GraphicsLayerElement(scaleX=");
        r02.append(this.f9071a);
        r02.append(", scaleY=");
        r02.append(this.f9072b);
        r02.append(", alpha=");
        r02.append(this.f9073c);
        r02.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        r02.append(this.f9074d);
        r02.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        r02.append(W.c(this.f9075e));
        r02.append(", shape=");
        r02.append(this.f9076f);
        r02.append(", clip=");
        r02.append(this.g);
        r02.append(", renderEffect=null, ambientShadowColor=");
        f.y(this.f9077h, r02, ", spotShadowColor=");
        r02.append(C1292u.j(this.f9078i));
        r02.append(", compositingStrategy=CompositingStrategy(value=0))");
        return r02.toString();
    }
}
