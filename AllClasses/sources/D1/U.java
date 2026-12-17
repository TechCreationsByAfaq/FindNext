package D1;

import java.io.File;

/* loaded from: classes.dex */
public final class U extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public static final U f1413a = null;

    static {
        f1413a = new U(1);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        File r23 = (File) r22;
        kotlin.jvm.internal.l.g(r23, "it");
        String r24 = r23.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.l.f(r24, "file.canonicalFile.absolutePath");
        return new j0(r24);
    }
}
