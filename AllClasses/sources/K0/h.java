package K0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.m f3339a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlin.jvm.internal.m f3340b;

    /* JADX WARN: Multi-variable type inference failed */
    public h(B5.a r12, B5.a r22) {
        this.f3339a = (kotlin.jvm.internal.m) r12;
        this.f3340b = (kotlin.jvm.internal.m) r22;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.a, kotlin.jvm.internal.m] */
    public final B5.a a() {
        return this.f3340b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r1v6, types: [B5.a, kotlin.jvm.internal.m] */
    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f3339a.invoke()).floatValue() + ", maxValue=" + ((Number) this.f3340b.invoke()).floatValue() + ", reverseScrolling=false)";
    }
}
