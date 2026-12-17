package s1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: s1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1675a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f15431a;

    /* renamed from: b, reason: collision with root package name */
    public final i f15432b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15433c;

    public C1675a(int r12, i r22, int r32) {
        this.f15431a = r12;
        this.f15432b = r22;
        this.f15433c = r32;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View r32) {
        Bundle r33 = new Bundle();
        r33.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f15431a);
        this.f15432b.f15443a.performAction(this.f15433c, r33);
    }
}
