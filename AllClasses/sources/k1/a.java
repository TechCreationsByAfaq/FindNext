package K1;

import I1.v;
import android.text.Editable;

/* loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f3431a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f3432b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f3433c;

    static {
        f3431a = new Object();
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence r32) {
        Class r02 = f3433c;
        if (r02 == null) goto L7;
        return new v(r02, r32);
    L7:
        return super.newEditable(r32);
    }
}
