package o;

import android.graphics.Typeface;
import android.widget.TextView;

/* renamed from: o.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1426U implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f13750a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f13751b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13752c;

    public RunnableC1426U(TextView r12, Typeface r22, int r32) {
        this.f13750a = r12;
        this.f13751b = r22;
        this.f13752c = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Typeface r02 = this.f13751b;
        int r12 = this.f13752c;
        this.f13750a.setTypeface(r02, r12);
    }
}
