package i1;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* renamed from: i1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1194k {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f12513a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f12514b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12515c;

    public C1194k(ColorStateList r12, Configuration r22, Resources.Theme r32) {
        this.f12513a = r12;
        this.f12514b = r22;
        if (r32 != null) goto L5;
        int r13 = 0;
    L6:
        this.f12515c = r13;
        return;
    L5:
        r13 = r32.hashCode();
        goto L6
    }
}
