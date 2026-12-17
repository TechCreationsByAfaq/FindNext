package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.InterfaceC0869d;
import com.google.android.gms.common.internal.InterfaceC0870e;
import com.google.android.gms.common.internal.InterfaceC0880o;
import java.util.Set;

/* loaded from: classes.dex */
public interface g extends InterfaceC0839b {
    void connect(InterfaceC0869d r12);

    void disconnect();

    void disconnect(String r12);

    com.google.android.gms.common.c[] getAvailableFeatures();

    String getEndpointPackageName();

    String getLastDisconnectMessage();

    int getMinApkVersion();

    void getRemoteService(InterfaceC0880o r12, Set r22);

    Set getScopesForConnectionlessNonSignIn();

    boolean isConnected();

    boolean isConnecting();

    void onUserSignOut(InterfaceC0870e r12);

    boolean requiresGooglePlayServices();

    boolean requiresSignIn();
}
