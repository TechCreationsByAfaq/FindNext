package E0;

import S.C0501x;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import k0.C1243c;
import o5.C1514n;

/* renamed from: E0.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0170a0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2005a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f2006b;

    public /* synthetic */ C0170a0(S.X r12, int r22) {
        this.f2005a = r22;
        this.f2006b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        C1514n r02 = C1514n.f14137a;
        S.X r12 = this.f2006b;
        switch(this.f2005a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        float r53 = ((Number) r52).floatValue();
        return (Float) ((B5.c) r12.getValue()).invoke(Float.valueOf(r53));
    L6:
        long r22 = ((C1243c) r52).f12873a;
        ((B5.c) r12.getValue()).invoke(new C1243c(r22));
        return r02;
    L8:
        Configuration r23 = new Configuration((Configuration) r52);
        C0501x r54 = AndroidCompositionLocals_androidKt.f9090a;
        r12.setValue(r23);
        return r02;
    }
}
