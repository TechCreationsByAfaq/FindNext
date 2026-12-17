package com.google.android.play.core.integrity.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f10627a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final Map f10628b = null;

    static {
        HashMap r02 = new HashMap();
        f10627a = r02;
        HashMap r12 = new HashMap();
        f10628b = r12;
        r02.put(-1, "Integrity API is not available.\nIntegrity API is not enabled, or the Play Store version might be old.\nRecommended actions:\n1) Make sure that Integrity API is enabled in Google Play Console.\n2) Ask the user to update Play Store.\n");
        r02.put(-2, "The Play Store app is either not installed or not the official version.\nAsk the user to install an official and recent version of Play Store.\n");
        r02.put(-3, "Network error: unable to obtain integrity details.\nAsk the user to check for a connection.\n");
        r02.put(-4, "No active account found in the Play Store app. Note that the Play Integrity API now supports unauthenticated requests. This error code is used only for older Play Store versions that lack support.\nAsk the user to authenticate in Play Store.\n");
        r02.put(-5, "PackageManager could not find this app.\nSomething is wrong (possibly an attack). Non-actionable.\n");
        r02.put(-6, "Google Play Services is not available or version is too old.\nAsk the user to Install or Update Play Services.\n");
        r02.put(-7, "The calling app UID (user id) does not match the one from Package Manager.\nSomething is wrong (possibly an attack). Non-actionable.\n");
        r02.put(-8, "The calling app is making too many requests to the API and hence is throttled.\nRetry with an exponential backoff.\n");
        r02.put(-9, "Binding to the service in the Play Store has failed. This can be due to having an old Play Store version installed on the device.\nAsk the user to update Play Store.\n");
        r02.put(-10, "Nonce length is too short. The nonce must be a minimum of 16 bytes (before base64 encoding) to allow for a better security.\nRetry with a longer nonce.\n");
        r02.put(-11, "Nonce length is too long. The nonce must be less than 500 bytes before base64 encoding.\nRetry with a shorter nonce.\n");
        r02.put(-12, "Unknown internal Google server error.\nRetry with an exponential backoff. Consider filing a bug if fails consistently.\n");
        r02.put(-13, "Nonce is not encoded as a base64 web-safe no-wrap string.\nRetry with correct nonce format.\n");
        r02.put(-14, "The Play Store needs to be updated.\nAsk the user to update the Google Play Store.\n");
        r02.put(-15, "Play Services needs to be updated.\nAsk the user to update Google Play Services.\n");
        r02.put(-16, "The provided cloud project number is invalid.\nUse the cloud project number which can be found in Project info in your Google Cloud Console for the cloud project where Play Integrity API is enabled.\n");
        r02.put(-100, "Unknown error processing integrity request.\nRetry with an exponential backoff. Consider filing a bug if fails consistently.\n");
        r02.put(-17, "There is a transient error on the calling device.\nRetry with an exponential backoff.\n");
        r12.put(-1, "API_NOT_AVAILABLE");
        r12.put(-3, "NETWORK_ERROR");
        r12.put(-2, "PLAY_STORE_NOT_FOUND");
        r12.put(-4, "PLAY_STORE_ACCOUNT_NOT_FOUND");
        r12.put(-14, "PLAY_STORE_VERSION_OUTDATED");
        r12.put(-5, "APP_NOT_INSTALLED");
        r12.put(-6, "PLAY_SERVICES_NOT_FOUND");
        r12.put(-15, "PLAY_SERVICES_VERSION_OUTDATED");
        r12.put(-7, "APP_UID_MISMATCH");
        r12.put(-8, "TOO_MANY_REQUESTS");
        r12.put(-9, "CANNOT_BIND_TO_SERVICE");
        r12.put(-10, "NONCE_TOO_SHORT");
        r12.put(-11, "NONCE_TOO_LONG");
        r12.put(-13, "NONCE_IS_NOT_BASE64");
        r12.put(-16, "CLOUD_PROJECT_NUMBER_IS_INVALID");
        r12.put(-12, "GOOGLE_SERVER_UNAVAILABLE");
        r12.put(-100, "INTERNAL_ERROR");
        r12.put(-17, "CLIENT_TRANSIENT_ERROR");
    }

    public static String a(int r32) {
        Map r02 = f10627a;
        Integer r33 = Integer.valueOf(r32);
        if (r02.containsKey(r33) == false) goto L9;
        Map r12 = f10628b;
        if (r12.containsKey(r33) == true) goto L8;
        return "";
    L8:
        return ((String) r02.get(r33)) + " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/IntegrityErrorCode.html#" + ((String) r12.get(r33)) + ")";
    L9:
        return "";
    }
}
