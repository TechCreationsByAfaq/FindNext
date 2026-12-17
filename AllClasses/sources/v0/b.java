package v0;

import android.view.KeyEvent;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final KeyEvent f16122a;

    public /* synthetic */ b(KeyEvent r12) {
        this.f16122a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof b) == false) goto L10;
        KeyEvent r33 = ((b) r32).f16122a;
        if (l.c(this.f16122a, r33) == false) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f16122a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f16122a + ')';
    }
}
