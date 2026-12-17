package K1;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class h extends I1.g {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f3445a;

    public h(EditText r22) {
        this.f3445a = new WeakReference(r22);
    }

    @Override // I1.g
    public final void b() {
        i.a((EditText) this.f3445a.get(), 1);
    }
}
