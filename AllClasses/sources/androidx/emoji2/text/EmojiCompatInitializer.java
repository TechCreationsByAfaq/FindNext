package androidx.emoji2.text;

import C.y;
import I1.j;
import I1.k;
import I1.s;
import W1.a;
import W1.b;
import android.content.Context;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    public EmojiCompatInitializer() {
    }

    @Override // W1.b
    public final Object create(Context r42) {
        s r02 = new s(new y(r42));
        r02.f2976b = 1;
        if (j.f2944k != null) goto L15;
        Object r12 = j.j;
        monitor-enter(r12);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (j.f2944k != null) goto L11;
        j.f2944k = new j(r02);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r12);     // Catch: Throwable -> L9
    L15:
        C0705v r43 = ((InterfaceC0703t) a.c(r42).d(ProcessLifecycleInitializer.class)).h();
        r43.a(new k(this, r43));
        return Boolean.TRUE;
    }

    @Override // W1.b
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
