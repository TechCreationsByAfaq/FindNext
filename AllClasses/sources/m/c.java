package m;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.neartrack.familygps.R;

/* loaded from: classes.dex */
public final class c extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public int f13261a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f13262b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f13263c;

    /* renamed from: d, reason: collision with root package name */
    public Resources f13264d;

    public c(Context r12, int r22) {
        super(r12);
        this.f13261a = r22;
    }

    public final void a() {
        if (this.f13262b != null) goto L7;
        this.f13262b = getResources().newTheme();
        Resources.Theme r02 = getBaseContext().getTheme();
        if (r02 == null) goto L7;
        this.f13262b.setTo(r02);
    L7:
        this.f13262b.applyStyle(this.f13261a, true);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context r12) {
        super.attachBaseContext(r12);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f13264d != null) goto L6;
        this.f13264d = super.getResources();
    L6:
        return this.f13264d;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String r22) {
        if ("layout_inflater".equals(r22) == false) goto L10;
        if (this.f13263c != null) goto L8;
        this.f13263c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
    L8:
        return this.f13263c;
    L10:
        return getBaseContext().getSystemService(r22);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme r02 = this.f13262b;
        if (r02 == null) goto L6;
        return r02;
    L6:
        if (this.f13261a != 0) goto L8;
        this.f13261a = R.style.Theme_AppCompat_Light;
    L8:
        a();
        return this.f13262b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int r22) {
        if (this.f13261a == r22) goto L6;
        this.f13261a = r22;
        a();
        return;
    }
}
