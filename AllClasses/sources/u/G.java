package u;

import S.C0464d;
import S.C0467e0;
import S.Q0;

/* loaded from: classes.dex */
public final class G implements Q0 {

    /* renamed from: a, reason: collision with root package name */
    public Number f15609a;

    /* renamed from: b, reason: collision with root package name */
    public Number f15610b;

    /* renamed from: c, reason: collision with root package name */
    public final m0 f15611c;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f15612d;

    /* renamed from: e, reason: collision with root package name */
    public a0 f15613e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15614f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f15615l;

    /* renamed from: m, reason: collision with root package name */
    public long f15616m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ J f15617n;

    public G(J r7, Number r8, Number r9, m0 r10, C1747F r11) {
        this.f15617n = r7;
        this.f15609a = r8;
        this.f15610b = r9;
        this.f15611c = r10;
        this.f15612d = C0464d.M(r8, S.Q.f6396f);
        this.f15613e = new a0(r11, r10, this.f15609a, this.f15610b, null);
    }

    @Override // S.Q0
    public final Object getValue() {
        return this.f15612d.getValue();
    }
}
