package U3;

import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public final class a extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final int f7045a;

    public a(String r22, int r32) {
        I.f(r22, "Provided message must not be empty.");
        super(r22);
        this.f7045a = r32;
    }

    public a(Exception r32) {
        I.f("Internal error has occurred when executing ML Kit tasks", "Provided message must not be empty.");
        super("Internal error has occurred when executing ML Kit tasks", r32);
        this.f7045a = 13;
    }
}
