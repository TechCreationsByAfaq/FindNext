package x;

/* renamed from: x.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1895o implements U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1897p f16615a;

    public C1895o(C1897p r12) {
        this.f16615a = r12;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // x.U
    public final float a(float r7) {
        if (Float.isNaN(r7) == false) goto L5;
        return 0.0f;
    L5:
        C1897p r02 = this.f16615a;
        float r72 = ((Number) r02.f16624a.invoke(Float.valueOf(r7))).floatValue();
        boolean r32 = false;
        if (r72 <= 0.0f) goto L8;
        boolean r22 = true;
    L9:
        r02.f16628e.setValue(Boolean.valueOf(r22));
        if (r72 >= 0.0f) goto L12;
        r32 = true;
    L12:
        r02.f16629f.setValue(Boolean.valueOf(r32));
        return r72;
    L8:
        r22 = false;
        goto L9
    }
}
