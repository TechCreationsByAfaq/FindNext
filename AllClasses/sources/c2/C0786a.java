package c2;

import b2.C0729b;
import e2.InterfaceC1013d;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: c2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786a implements InterfaceC1013d {

    /* renamed from: c, reason: collision with root package name */
    public static final String f9815c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f9816d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0786a f9817e = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f9818a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9819b;

    static {
        String r02 = D5.b.I("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f9815c = r02;
        D5.b.I("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        D5.b.I("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f9816d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C0729b[]{new C0729b("proto"), new C0729b("json")})));
        f9817e = new C0786a(r02, null);
    }

    public C0786a(String r12, String r22) {
        this.f9818a = r12;
        this.f9819b = r22;
    }

    public static C0786a a(byte[] r32) {
        String r02 = new String(r32, Charset.forName("UTF-8"));
        if (r02.startsWith("1$") == false) goto L18;
        String[] r03 = r02.substring(2).split(Pattern.quote("\\"), 2);
        if (r03.length != 2) goto L16;
        String r33 = r03[0];
        if (r33.isEmpty() == true) goto L14;
        String r04 = r03[1];
        if (r04.isEmpty() == false) goto L12;
        r04 = null;
    L12:
        return new C0786a(r33, r04);
    L14:
        throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
    L16:
        throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
    L18:
        throw new IllegalArgumentException("Version marker missing from extras");
    }
}
