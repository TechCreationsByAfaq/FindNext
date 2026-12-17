package s0;

import C2.f;
import S0.r;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import i1.AbstractC1185b;
import kotlin.jvm.internal.l;

/* renamed from: s0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1673a {

    /* renamed from: a, reason: collision with root package name */
    public final XmlResourceParser f15424a;

    /* renamed from: b, reason: collision with root package name */
    public int f15425b;

    /* renamed from: c, reason: collision with root package name */
    public final f f15426c;

    public C1673a(XmlResourceParser r32) {
        this.f15424a = r32;
        this.f15425b = 0;
        f r33 = new f(22, false);
        r33.f898b = new float[64];
        this.f15426c = r33;
    }

    public final float a(TypedArray r22, String r32, int r42, float r52) {
        if (AbstractC1185b.d(this.f15424a, r32) == false) goto L6;
        r52 = r22.getFloat(r42, r52);
    L6:
        b(r22.getChangingConfigurations());
        return r52;
    }

    public final void b(int r22) {
        this.f15425b = r22 | this.f15425b;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1673a) == true) goto L8;
        return false;
    L8:
        C1673a r53 = (C1673a) r52;
        XmlResourceParser r12 = r53.f15424a;
        if (l.c(this.f15424a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f15425b == r53.f15425b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f15424a.hashCode() * 31) + this.f15425b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("AndroidVectorParser(xmlParser=");
        r02.append(this.f15424a);
        r02.append(", config=");
        return r.t(r02, this.f15425b, ')');
    }
}
