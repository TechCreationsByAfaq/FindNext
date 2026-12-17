package E0;

import android.content.res.Resources;
import android.os.Build;
import h0.C1134a;
import k0.C1246f;

/* renamed from: E0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0208q extends kotlin.jvm.internal.j implements B5.f {
    @Override // B5.f
    public final Object invoke(Object r52, Object r6, Object r7) {
        if (r52 != null) goto L9;
        B r02 = (B) this.receiver;
        Resources r12 = r02.getContext().getResources();
        Y0.c r32 = new Y0.c(r12.getDisplayMetrics().density, r12.getConfiguration().fontScale);
        C1134a r13 = new C1134a(r32, ((C1246f) r6).f12886a, (B5.c) r7);
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        throw null;
    L6:
        return Boolean.valueOf(T.f1936a.a(r02, null, r13));
    L9:
        throw new ClassCastException();
    }
}
