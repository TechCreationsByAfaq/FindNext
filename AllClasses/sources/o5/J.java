package O5;

import v.AbstractC1816w;

/* loaded from: classes.dex */
public enum J extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final J f4653a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final J f4654b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final J f4655c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ J[] f4656d = null;

    static {
        J r32 = new J("START", 0);
        f4653a = r32;
        J r42 = new J("STOP", 1);
        f4654b = r42;
        J r52 = new J("STOP_AND_RESET_REPLAY_CACHE", 2);
        f4655c = r52;
        J[] r6 = {r32, r42, r52};
        f4656d = r6;
        AbstractC1816w.e(r6);
    }

    public static J valueOf(String r12) {
        return (J) Enum.valueOf(J.class, r12);
    }

    public static J[] values() {
        return (J[]) f4656d.clone();
    }
}
