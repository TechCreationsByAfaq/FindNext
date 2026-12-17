package C2;

import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b f896a = null;

    static {
        f896a = new b();
    }

    @Override // java.util.Comparator
    public final int compare(Object r32, Object r42) {
        com.google.android.gms.common.c r33 = (com.google.android.gms.common.c) r32;
        com.google.android.gms.common.c r43 = (com.google.android.gms.common.c) r42;
        if (r33.f10317a.equals(r43.f10317a) == true) goto L6;
        return r33.f10317a.compareTo(r43.f10317a);
    L6:
        return (r33.b() > r43.b() ? 1 : (r33.b() == r43.b() ? 0 : -1));
    }
}
