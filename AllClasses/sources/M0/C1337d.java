package m0;

/* renamed from: m0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1337d {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f13330a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f13331b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1350q f13332c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1350q f13333d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C1350q f13334e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C1350q f13335f = null;
    public static final C1350q g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final C1350q f13336h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final C1350q f13337i = null;
    public static final C1350q j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final C1350q f13338k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final C1350q f13339l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final C1350q f13340m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final C1350q f13341n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final C1350q f13342o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final C1350q f13343p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final C1344k f13344q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final C1344k f13345r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final C1350q f13346s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final C1345l f13347t = null;

    /* renamed from: u, reason: collision with root package name */
    public static final AbstractC1336c[] f13348u = null;

    static {
        float[] r14 = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f13330a = r14;
        float[] r15 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f13331b = r15;
        C1351r r16 = new C1351r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1351r r28 = new C1351r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C1352s r18 = AbstractC1343j.f13359d;
        C1350q r17 = new C1350q("sRGB IEC61966-2.1", r14, r18, r16, 0);
        f13332c = r17;
        C1350q r19 = new C1350q("sRGB IEC61966-2.1 (Linear)", r14, r18, 1.0d, 0.0f, 1.0f, 1);
        f13333d = r19;
        C1350q r20 = new C1350q("scRGB-nl IEC 61966-2-2:2003", r14, r18, null, new k3.o(5), new k3.o(6), -0.799f, 2.399f, r16, 2);
        f13334e = r20;
        C1350q r12 = new C1350q("scRGB IEC 61966-2-2:2003", r14, r18, 1.0d, -0.5f, 7.499f, 3);
        f13335f = r12;
        C1350q r13 = new C1350q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, r18, new C1351r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        g = r13;
        C1350q r21 = new C1350q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, r18, new C1351r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f13336h = r21;
        C1350q r22 = new C1350q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C1352s(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f13337i = r22;
        C1350q r23 = new C1350q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, r18, r16, 7);
        j = r23;
        C1350q r162 = new C1350q("NTSC (1953)", r15, AbstractC1343j.f13356a, new C1351r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f13338k = r162;
        C1350q r152 = new C1350q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, r18, new C1351r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f13339l = r152;
        C1350q r24 = new C1350q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, r18, 2.2d, 0.0f, 1.0f, 10);
        f13340m = r24;
        C1350q r9 = new C1350q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC1343j.f13357b, new C1351r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f13341n = r9;
        C1352s r32 = AbstractC1343j.f13358c;
        C1350q r10 = new C1350q("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, r32, 1.0d, -65504.0f, 65504.0f, 12);
        f13342o = r10;
        C1350q r11 = new C1350q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, r32, 1.0d, -65504.0f, 65504.0f, 13);
        f13343p = r11;
        C1344k r25 = new C1344k(14, 1, AbstractC1335b.f13323b, "Generic XYZ");
        f13344q = r25;
        long r6 = AbstractC1335b.f13324c;
        C1344k r26 = new C1344k(15, 0, r6, "Generic L*a*b*");
        f13345r = r26;
        C1350q r27 = new C1350q("None", r14, r18, r28, 16);
        f13346s = r27;
        C1345l r33 = new C1345l("Oklab", r6, 17);
        f13347t = r33;
        f13348u = new AbstractC1336c[]{r17, r19, r20, r12, r13, r21, r22, r23, r162, r152, r24, r9, r10, r11, r25, r26, r27, r33};
    }
}
