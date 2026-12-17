package x2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.internal.p000authapi.zbbj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: x2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1933e extends AbstractC0877l {

    /* renamed from: a, reason: collision with root package name */
    public final GoogleSignInOptions f16844a;

    public C1933e(Context r16, Looper r17, C0874i r18, GoogleSignInOptions r19, n r20, o r21) {
        super(r16, r17, 91, r18, r20, r21);
        if (r19 == null) goto L5;
        w2.b r12 = new w2.b();
        r12.f16343a = new HashSet();
        r12.f16349h = new HashMap();
        r12.f16343a = new HashSet(r19.f10126b);
        r12.f16344b = r19.f10129e;
        r12.f16345c = r19.f10130f;
        r12.f16346d = r19.f10128d;
        r12.f16347e = r19.f10131l;
        r12.f16348f = r19.f10127c;
        r12.g = r19.f10132m;
        r12.f16349h = GoogleSignInOptions.d(r19.f10133n);
        r12.f16350i = r19.f10134o;
    L6:
        r12.f16350i = zbbj.zba();
        Set r02 = r18.f10394b;
        if (r02.isEmpty() == true) goto L12;
        Iterator r03 = r02.iterator();
    L10:
        if (r03.hasNext() == false) goto L12;
        Scope r22 = (Scope) r03.next();
        HashSet r42 = r12.f16343a;
        r42.add(r22);
        r42.addAll(Arrays.asList(new Scope[0]));
    L12:
        Scope r04 = GoogleSignInOptions.f10123s;
        HashSet r23 = r12.f16343a;
        if (r23.contains(r04) == false) goto L18;
        Scope r05 = GoogleSignInOptions.f10122r;
        if (r23.contains(r05) == false) goto L18;
        r23.remove(r05);
    L18:
        if (r12.f16346d == true) goto L20;
    L24:
        ArrayList r6 = new ArrayList(r23);
        String r14 = r12.f16350i;
        this.f16844a = new GoogleSignInOptions(3, r6, r12.f16348f, r12.f16346d, r12.f16344b, r12.f16345c, r12.f16347e, r12.g, r12.f16349h, r14);
        return;
    L20:
        if (r12.f16348f != null) goto L22;
    L23:
        r12.f16343a.add(GoogleSignInOptions.f10121q);
        goto L24
    L22:
        if (r23.isEmpty() == true) goto L24;
    L5:
        r12 = new w2.b();
        r12.f16343a = new HashSet();
        r12.f16349h = new HashMap();
        goto L6
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final IInterface createServiceInterface(IBinder r42) {
        if (r42 != null) goto L4;
        return null;
    L4:
        IInterface r12 = r42.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if ((r12 instanceof k) == false) goto L8;
        return (k) r12;
    L8:
        return new k(r42, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Intent getSignInIntent() {
        Context r02 = getContext();
        A2.a r22 = h.f16848a;
        r22.a("getSignInIntent()", new Object[0]);
        SignInConfiguration r12 = new SignInConfiguration(r02.getPackageName(), this.f16844a);
        Intent r23 = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        r23.setPackage(r02.getPackageName());
        r23.setClass(r02, SignInHubActivity.class);
        Bundle r03 = new Bundle();
        r03.putParcelable("config", r12);
        r23.putExtra("config", r03);
        return r23;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean providesSignIn() {
        return true;
    }
}
