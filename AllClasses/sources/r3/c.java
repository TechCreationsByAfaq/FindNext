package r3;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p3.f;
import p3.g;

/* loaded from: classes.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f15397a = null;

    static {
        SimpleDateFormat r02 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f15397a = r02;
        r02.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p3.InterfaceC1529a
    public final void encode(Object r22, Object r32) {
        SimpleDateFormat r02 = f15397a;
        ((g) r32).add(r02.format((Date) r22));
    }
}
