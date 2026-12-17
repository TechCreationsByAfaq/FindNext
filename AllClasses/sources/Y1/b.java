package Y1;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class b implements Drawable.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7378a;

    /* renamed from: b, reason: collision with root package name */
    public Object f7379b;

    public /* synthetic */ b() {
        this.f7378a = 1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r12) {
        switch(this.f7378a) {
            case 0: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        ((e) this.f7379b).invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable r22, Runnable r32, long r42) {
        switch(this.f7378a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        Drawable.Callback r02 = (Drawable.Callback) this.f7379b;
        if (r02 == null) goto L10;
        r02.scheduleDrawable(r22, r32, r42);
        return;
    L10:
        return;
    L8:
        ((e) this.f7379b).scheduleSelf(r32, r42);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable r22, Runnable r32) {
        switch(this.f7378a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        Drawable.Callback r02 = (Drawable.Callback) this.f7379b;
        if (r02 == null) goto L10;
        r02.unscheduleDrawable(r22, r32);
        return;
    L10:
        return;
    L8:
        ((e) this.f7379b).unscheduleSelf(r32);
    }

    public b(e r22) {
        this.f7378a = 0;
        this.f7379b = r22;
    }

    private final void a(Drawable r12) {
    }
}
