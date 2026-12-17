package c3;

import com.google.android.gms.common.internal.I;

/* renamed from: c3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0796h extends Exception {
    public C0796h(String r22) {
        I.f(r22, "Detail message must not be empty");
        super(r22);
    }

    public C0796h(String r22, Throwable r32) {
        I.f(r22, "Detail message must not be empty");
        super(r22, r32);
    }
}
