package G;

import S.C0488p;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* renamed from: G.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0240l extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2526a;

    public C0240l(int r12) {
        this.f2526a = r12;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        C0488p r33 = (C0488p) r32;
        ((Number) r42).intValue();
        r33.T(-1451087197);
        int r43 = this.f2526a;
        if (r43 == 0) goto L21;
        r33.k(AndroidCompositionLocals_androidKt.f9090a);
        Resources r02 = ((Context) r33.k(AndroidCompositionLocals_androidKt.f9091b)).getResources();
        if (r43 != 1) goto L7;
        int r44 = R.string.cut;
    L18:
        String r45 = r02.getString(r44);
        r33.p(false);
        return r45;
    L7:
        if (r43 != 2) goto L9;
        r44 = R.string.copy;
        goto L18
    L9:
        if (r43 != 3) goto L11;
        r44 = R.string.paste;
        goto L18
    L11:
        if (r43 != 4) goto L14;
        r44 = R.string.selectAll;
        goto L18
    L14:
        throw null;
    L21:
        throw null;
    }
}
