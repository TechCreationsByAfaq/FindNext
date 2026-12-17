package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import h.AbstractC1133a;

/* loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: a, reason: collision with root package name */
    public final int f8720a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8721b;

    public AlertController$RecycleListView(Context r22, AttributeSet r32) {
        super(r22, r32);
        TypedArray r23 = r22.obtainStyledAttributes(r32, AbstractC1133a.f12222t);
        this.f8721b = r23.getDimensionPixelOffset(0, -1);
        this.f8720a = r23.getDimensionPixelOffset(1, -1);
    }
}
