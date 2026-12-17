package w1;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public final InputContentInfo f16341a;

    public f(Object r12) {
        this.f16341a = (InputContentInfo) r12;
    }

    @Override // w1.g
    public final ClipDescription a() {
        return this.f16341a.getDescription();
    }

    @Override // w1.g
    public final Object b() {
        return this.f16341a;
    }

    @Override // w1.g
    public final Uri c() {
        return this.f16341a.getContentUri();
    }

    @Override // w1.g
    public final void d() {
        this.f16341a.requestPermission();
    }

    @Override // w1.g
    public final Uri e() {
        return this.f16341a.getLinkUri();
    }

    public f(Uri r22, ClipDescription r32, Uri r42) {
        this.f16341a = new InputContentInfo(r22, r32, r42);
    }
}
