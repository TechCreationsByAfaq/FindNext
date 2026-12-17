package androidx.lifecycle;

import android.os.Bundle;
import c.AbstractActivityC0756l;
import java.util.Iterator;
import java.util.Map;
import o5.C1511k;

/* loaded from: classes.dex */
public final class T implements V1.c {

    /* renamed from: a, reason: collision with root package name */
    public final V1.d f9367a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9368b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f9369c;

    /* renamed from: d, reason: collision with root package name */
    public final C1511k f9370d;

    public T(V1.d r22, AbstractActivityC0756l r32) {
        kotlin.jvm.internal.l.g(r22, "savedStateRegistry");
        this.f9367a = r22;
        this.f9370d = I2.b.L(new S(r32, 0));
    }

    @Override // V1.c
    public final Bundle a() {
        Bundle r02 = new Bundle();
        Bundle r12 = this.f9369c;
        if (r12 == null) goto L5;
        r02.putAll(r12);
    L5:
        Iterator r13 = ((U) this.f9370d.getValue()).f9371b.entrySet().iterator();
    L7:
        if (r13.hasNext() == false) goto L11;
        Map.Entry r22 = (Map.Entry) r13.next();
        String r32 = (String) r22.getKey();
        Bundle r23 = ((O) r22.getValue()).f9358e.a();
        if (kotlin.jvm.internal.l.c(r23, Bundle.EMPTY) == true) goto L7;
        r02.putBundle(r32, r23);
        goto L7
    L11:
        this.f9368b = false;
        return r02;
    }

    public final void b() {
        if (this.f9368b == true) goto L11;
        Bundle r02 = this.f9367a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle r12 = new Bundle();
        Bundle r22 = this.f9369c;
        if (r22 == null) goto L7;
        r12.putAll(r22);
    L7:
        if (r02 == null) goto L9;
        r12.putAll(r02);
    L9:
        this.f9369c = r12;
        this.f9368b = true;
        U r03 = (U) this.f9370d.getValue();
        return;
    }
}
