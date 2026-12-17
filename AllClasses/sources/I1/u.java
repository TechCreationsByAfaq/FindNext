package I1;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class u implements TextWatcher, SpanWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2980a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f2981b;

    public u(Object r32) {
        this.f2981b = new AtomicInteger(0);
        this.f2980a = r32;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable r22) {
        ((TextWatcher) this.f2980a).afterTextChanged(r22);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence r22, int r32, int r42, int r52) {
        ((TextWatcher) this.f2980a).beforeTextChanged(r22, r32, r42, r52);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable r22, Object r32, int r42, int r52) {
        if (this.f2981b.get() > 0) goto L5;
    L7:
        ((SpanWatcher) this.f2980a).onSpanAdded(r22, r32, r42, r52);
        return;
    L5:
        if ((r32 instanceof x) == false) goto L7;
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable r9, Object r10, int r11, int r12, int r13, int r14) {
        if (this.f2981b.get() <= 0) goto L8;
        if ((r10 instanceof x) == false) goto L8;
        return;
    L8:
        if (Build.VERSION.SDK_INT < 28) goto L10;
    L14:
        int r42 = r11;
        int r6 = r13;
    L15:
        ((SpanWatcher) this.f2980a).onSpanChanged(r9, r10, r42, r12, r6, r14);
        return;
    L10:
        if (r11 <= r12) goto L12;
        r11 = 0;
    L12:
        if (r13 <= r14) goto L14;
        r42 = r11;
        r6 = 0;
        goto L15
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable r22, Object r32, int r42, int r52) {
        if (this.f2981b.get() > 0) goto L5;
    L7:
        ((SpanWatcher) this.f2980a).onSpanRemoved(r22, r32, r42, r52);
        return;
    L5:
        if ((r32 instanceof x) == false) goto L7;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence r22, int r32, int r42, int r52) {
        ((TextWatcher) this.f2980a).onTextChanged(r22, r32, r42, r52);
    }
}
