package r0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: r0.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1618F extends AbstractC1620H implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f15111a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15112b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15113c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15114d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15115e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15116f;

    /* renamed from: l, reason: collision with root package name */
    public final float f15117l;

    /* renamed from: m, reason: collision with root package name */
    public final float f15118m;

    /* renamed from: n, reason: collision with root package name */
    public final List f15119n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f15120o;

    public C1618F(String r12, float r22, float r32, float r42, float r52, float r6, float r7, float r8, List r9, ArrayList r10) {
        this.f15111a = r12;
        this.f15112b = r22;
        this.f15113c = r32;
        this.f15114d = r42;
        this.f15115e = r52;
        this.f15116f = r6;
        this.f15117l = r7;
        this.f15118m = r8;
        this.f15119n = r9;
        this.f15120o = r10;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L34:
        return false;
    L8:
        if ((r52 instanceof C1618F) == false) goto L34;
        C1618F r53 = (C1618F) r52;
        String r22 = r53.f15111a;
        if (kotlin.jvm.internal.l.c(this.f15111a, r22) == true) goto L14;
        return false;
    L14:
        if (this.f15112b != r53.f15112b) goto L34;
        if (this.f15113c != r53.f15113c) goto L34;
        if (this.f15114d != r53.f15114d) goto L34;
        if (this.f15115e != r53.f15115e) goto L34;
        if (this.f15116f != r53.f15116f) goto L34;
        if (this.f15117l != r53.f15117l) goto L34;
        if (this.f15118m != r53.f15118m) goto L34;
        if (kotlin.jvm.internal.l.c(this.f15119n, r53.f15119n) == true) goto L31;
        return false;
    L31:
        if (kotlin.jvm.internal.l.c(this.f15120o, r53.f15120o) == true) goto L33;
        return false;
    L33:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f15111a.hashCode() * 31;
        int r03 = f5.f.o(this.f15112b, r02, 31);
        int r04 = f5.f.o(this.f15113c, r03, 31);
        int r05 = f5.f.o(this.f15114d, r04, 31);
        int r06 = f5.f.o(this.f15115e, r05, 31);
        int r07 = f5.f.o(this.f15116f, r06, 31);
        int r08 = f5.f.o(this.f15117l, r07, 31);
        int r09 = f5.f.o(this.f15118m, r08, 31);
        int r22 = (this.f15119n.hashCode() + r09) * 31;
        return this.f15120o.hashCode() + r22;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new X.h(this);
    }
}
