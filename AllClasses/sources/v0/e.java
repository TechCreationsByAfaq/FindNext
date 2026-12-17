package v0;

import android.view.KeyEvent;
import e0.AbstractC1005p;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class e extends AbstractC1005p implements d {

    /* renamed from: s, reason: collision with root package name */
    public B5.c f16127s;

    /* renamed from: t, reason: collision with root package name */
    public m f16128t;

    @Override // v0.d
    public final boolean J(KeyEvent r32) {
        B5.c r02 = this.f16127s;
        if (r02 != null) goto L7;
        return false;
    L7:
        return ((Boolean) r02.invoke(new b(r32))).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // v0.d
    public final boolean l(KeyEvent r32) {
        ?? r02 = this.f16128t;
        if (r02 != 0) goto L7;
        return false;
    L7:
        return ((Boolean) r02.invoke(new b(r32))).booleanValue();
    }
}
