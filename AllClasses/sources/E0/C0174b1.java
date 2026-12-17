package E0;

import java.util.ArrayList;

/* renamed from: E0.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0174b1 implements D0.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f2014a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2015b;

    /* renamed from: c, reason: collision with root package name */
    public Float f2016c;

    /* renamed from: d, reason: collision with root package name */
    public Float f2017d;

    /* renamed from: e, reason: collision with root package name */
    public K0.h f2018e;

    /* renamed from: f, reason: collision with root package name */
    public K0.h f2019f;

    public C0174b1(int r12, ArrayList r22) {
        this.f2014a = r12;
        this.f2015b = r22;
        this.f2016c = null;
        this.f2017d = null;
        this.f2018e = null;
        this.f2019f = null;
    }

    @Override // D0.k0
    public final boolean u() {
        return this.f2015b.contains(this);
    }
}
