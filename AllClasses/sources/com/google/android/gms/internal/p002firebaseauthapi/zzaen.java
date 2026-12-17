package com.google.android.gms.internal.p002firebaseauthapi;

import K3.a;
import S0.r;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import c3.C0790b;
import c3.C0794f;
import c3.C0796h;
import c3.C0797i;
import c3.C0799k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.firebase.auth.FirebaseAuth;
import i3.AbstractC1202c;
import i3.C1207h;
import i3.C1208i;
import i3.j;
import i3.k;
import i3.l;
import i3.q;
import i3.v;
import i3.y;
import j3.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class zzaen {
    private static final SparseArray<Pair<String, String>> zza = null;

    static {
        SparseArray<Pair<String, String>> r02 = new SparseArray();
        zza = r02;
        r02.put(17000, new Pair("ERROR_INVALID_CUSTOM_TOKEN", "The custom token format is incorrect. Please check the documentation."));
        r02.put(17002, new Pair("ERROR_CUSTOM_TOKEN_MISMATCH", "The custom token corresponds to a different audience."));
        r02.put(17004, new Pair("ERROR_INVALID_CREDENTIAL", "The supplied auth credential is incorrect, malformed or has expired."));
        r02.put(17008, new Pair("ERROR_INVALID_EMAIL", "The email address is badly formatted."));
        r02.put(17009, new Pair("ERROR_WRONG_PASSWORD", "The password is invalid or the user does not have a password."));
        r02.put(17024, new Pair("ERROR_USER_MISMATCH", "The supplied credentials do not correspond to the previously signed in user."));
        r02.put(17014, new Pair("ERROR_REQUIRES_RECENT_LOGIN", "This operation is sensitive and requires recent authentication. Log in again before retrying this request."));
        r02.put(17012, new Pair("ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL", "An account already exists with the same email address but different sign-in credentials. Sign in using a provider associated with this email address."));
        r02.put(17007, new Pair("ERROR_EMAIL_ALREADY_IN_USE", "The email address is already in use by another account."));
        r02.put(17025, new Pair("ERROR_CREDENTIAL_ALREADY_IN_USE", "This credential is already associated with a different user account."));
        r02.put(17005, new Pair("ERROR_USER_DISABLED", "The user account has been disabled by an administrator."));
        r02.put(17021, new Pair("ERROR_USER_TOKEN_EXPIRED", "The user's credential is no longer valid. The user must sign in again."));
        r02.put(17011, new Pair("ERROR_USER_NOT_FOUND", "There is no user record corresponding to this identifier. The user may have been deleted."));
        r02.put(17017, new Pair("ERROR_INVALID_USER_TOKEN", "This user's credential isn't valid for this project. This can happen if the user's token has been tampered with, or if the user isn't for the project associated with this API key."));
        r02.put(17006, new Pair("ERROR_OPERATION_NOT_ALLOWED", "This operation is not allowed. This may be because the given sign-in provider is disabled for this Firebase project. Enable it in the Firebase console, under the sign-in method tab of the Auth section."));
        r02.put(17026, new Pair("ERROR_WEAK_PASSWORD", "The given password is invalid."));
        r02.put(17029, new Pair("ERROR_EXPIRED_ACTION_CODE", "The out of band code has expired."));
        r02.put(17030, new Pair("ERROR_INVALID_ACTION_CODE", "The out of band code is invalid. This can happen if the code is malformed, expired, or has already been used."));
        r02.put(17031, new Pair("ERROR_INVALID_MESSAGE_PAYLOAD", "The email template corresponding to this action contains invalid characters in its message. Please fix by going to the Auth email templates section in the Firebase Console."));
        r02.put(17033, new Pair("ERROR_INVALID_RECIPIENT_EMAIL", "The email corresponding to this action failed to send as the provided recipient email address is invalid."));
        r02.put(17032, new Pair("ERROR_INVALID_SENDER", "The email template corresponding to this action contains an invalid sender email or name. Please fix by going to the Auth email templates section in the Firebase Console."));
        r02.put(17034, new Pair("ERROR_MISSING_EMAIL", "An email address must be provided."));
        r02.put(17035, new Pair("ERROR_MISSING_PASSWORD", "A password must be provided."));
        r02.put(17041, new Pair("ERROR_MISSING_PHONE_NUMBER", "To send verification codes, provide a phone number for the recipient."));
        r02.put(17042, new Pair("ERROR_INVALID_PHONE_NUMBER", "The format of the phone number provided is incorrect. Please enter the phone number in a format that can be parsed into E.164 format. E.164 phone numbers are written in the format [+][country code][subscriber number including area code]."));
        r02.put(17043, new Pair("ERROR_MISSING_VERIFICATION_CODE", "The verification code from SMS/TOTP is empty. Please enter the verification code."));
        r02.put(17044, new Pair("ERROR_INVALID_VERIFICATION_CODE", "The verification code from SMS/TOTP is invalid. Please check and enter the correct verification code again."));
        r02.put(17045, new Pair("ERROR_MISSING_VERIFICATION_ID", "The Phone Auth Credential was created with an empty verification ID."));
        r02.put(17046, new Pair("ERROR_INVALID_VERIFICATION_ID", "The verification ID used to create the phone auth credential is invalid."));
        r02.put(17049, new Pair("ERROR_RETRY_PHONE_AUTH", "An error occurred during authentication using the PhoneAuthCredential. Please retry authentication."));
        r02.put(17051, new Pair("ERROR_SESSION_EXPIRED", "The sms code has expired. Please re-send the verification code to try again."));
        r02.put(17052, new Pair("ERROR_QUOTA_EXCEEDED", "This project's quota for this operation has been exceeded."));
        r02.put(17028, new Pair("ERROR_APP_NOT_AUTHORIZED", "This app is not authorized to use Firebase Authentication. Please verify that the correct package name, SHA-1, and SHA-256 are configured in the Firebase Console."));
        r02.put(17063, new Pair("ERROR_API_NOT_AVAILABLE_WITHOUT_GOOGLE_PLAY", "The API that you are calling is not available on devices without Google Play services."));
        r02.put(17062, new Pair("ERROR_WEB_INTERNAL_ERROR", "There was an internal error in the web widget."));
        r02.put(17064, new Pair("ERROR_INVALID_CERT_HASH", "There was an error while trying to get your package certificate hash."));
        r02.put(17065, new Pair("ERROR_WEB_STORAGE_UNSUPPORTED", "This browser is not supported or 3rd party cookies and data may be disabled."));
        r02.put(17038, new Pair("ERROR_UNAUTHORIZED_DOMAIN", "The configured custom domain is not allowlisted. Please allowlist the domain in the Firebase console -> Authentication -> Settings -> Authorized domains tab."));
        r02.put(17040, new Pair("ERROR_MISSING_CONTINUE_URI", "A continue URL must be provided in the request."));
        r02.put(17068, new Pair("ERROR_DYNAMIC_LINK_NOT_ACTIVATED", "Please activate Dynamic Links in the Firebase Console and agree to the terms and conditions."));
        r02.put(17071, new Pair("ERROR_INVALID_PROVIDER_ID", "The provider ID provided for the attempted web operation is invalid."));
        r02.put(17057, new Pair("ERROR_WEB_CONTEXT_ALREADY_PRESENTED", "A headful operation is already in progress. Please wait for that to finish."));
        r02.put(17058, new Pair("ERROR_WEB_CONTEXT_CANCELED", "The web operation was canceled by the user."));
        r02.put(17072, new Pair("ERROR_TENANT_ID_MISMATCH", "The provided tenant ID does not match the Auth instance's tenant ID."));
        r02.put(17073, new Pair("ERROR_UNSUPPORTED_TENANT_OPERATION", "This operation is not supported in a multi-tenant context."));
        r02.put(17074, new Pair("ERROR_INVALID_DYNAMIC_LINK_DOMAIN", "The provided dynamic link domain is not configured or authorized for the current project."));
        r02.put(17214, new Pair("ERROR_INVALID_HOSTING_LINK_DOMAIN", "The provided hosting link domain is not configured in Firebase Hosting or is not owned by the current project. This cannot be a default hosting domain (web.app or firebaseapp.com). "));
        r02.put(17075, new Pair("ERROR_REJECTED_CREDENTIAL", "The request contains malformed or mismatching credentials."));
        r02.put(17077, new Pair("ERROR_PHONE_NUMBER_NOT_FOUND", "The provided phone number does not match any of the second factor phone numbers associated with this user."));
        r02.put(17079, new Pair("ERROR_INVALID_TENANT_ID", "The Auth instance's tenant ID is invalid."));
        r02.put(17078, new Pair("ERROR_SECOND_FACTOR_REQUIRED", "Please complete a second factor challenge to finish signing into this account."));
        r02.put(17080, new Pair("ERROR_API_NOT_AVAILABLE", "The API that you are calling is not available."));
        r02.put(17081, new Pair("ERROR_MISSING_MULTI_FACTOR_SESSION", "The request is missing proof of first factor successful sign-in."));
        r02.put(17082, new Pair("ERROR_MISSING_MULTI_FACTOR_INFO", "No second factor identifier is provided."));
        r02.put(17083, new Pair("ERROR_INVALID_MULTI_FACTOR_SESSION", "The request does not contain a valid proof of first factor successful sign-in."));
        r02.put(17084, new Pair("ERROR_MULTI_FACTOR_INFO_NOT_FOUND", "The user does not have a second factor matching the identifier provided."));
        r02.put(17085, new Pair("ERROR_ADMIN_RESTRICTED_OPERATION", "This operation is restricted to administrators only."));
        r02.put(17086, new Pair("ERROR_UNVERIFIED_EMAIL", "This operation requires a verified email."));
        r02.put(17087, new Pair("ERROR_SECOND_FACTOR_ALREADY_ENROLLED", "The second factor is already enrolled on this account."));
        r02.put(17088, new Pair("ERROR_MAXIMUM_SECOND_FACTOR_COUNT_EXCEEDED", "The maximum allowed number of second factors on a user has been exceeded."));
        r02.put(17089, new Pair("ERROR_UNSUPPORTED_FIRST_FACTOR", "Enrolling a second factor or signing in with a multi-factor account requires sign-in with a supported first factor."));
        r02.put(17090, new Pair("ERROR_EMAIL_CHANGE_NEEDS_VERIFICATION", "Multi-factor users must always have a verified email."));
        r02.put(17091, new Pair("ERROR_INTERNAL_SUCCESS_SIGN_OUT", "This is an internal error code indicating that the operation was successful but the user needs to be signed out."));
        r02.put(17093, new Pair("ERROR_MISSING_CLIENT_IDENTIFIER", "This request is missing a valid app identifier, meaning that Play Integrity checks, and reCAPTCHA checks were unsuccessful. Please try again, or check the logcat for more details."));
        r02.put(17209, new Pair("ERROR_PASSKEY_ENROLLMENT_NOT_FOUND", "Cannot find the passkey linked to the current account."));
        r02.put(17210, new Pair("ERROR_INVALID_AUTHENTICATOR_RESPONSE", "The response from Credential Manager is either not parseable, missing required fields or has invalid values for certain fields."));
        r02.put(18002, new Pair("ERROR_ALTERNATE_CLIENT_IDENTIFIER_REQUIRED", "This request contains an app identifier which could not be verified. Please try again with a different identifier(like reCAPTCHA). Check the logcat for more details."));
        r02.put(17094, new Pair("ERROR_MISSING_OR_INVALID_NONCE", "The request does not contain a valid nonce. This can occur if the SHA-256 hash of the provided raw nonce does not match the hashed nonce in the ID token payload."));
        r02.put(18001, new Pair("ERROR_USER_CANCELLED", "The user did not grant your application the permissions it requested."));
        r02.put(17095, new Pair("ERROR_UNSUPPORTED_PASSTHROUGH_OPERATION", "This operation is not supported while in passthrough mode."));
        r02.put(17096, new Pair("ERROR_TOKEN_REFRESH_UNAVAILABLE", "No refresh token is available."));
        r02.put(17201, new Pair("ERROR_MISSING_RECAPTCHA_TOKEN", "The request is missing a reCAPTCHA token."));
        r02.put(17202, new Pair("ERROR_INVALID_RECAPTCHA_TOKEN", "The request contains an invalid reCAPTCHA token."));
        r02.put(17203, new Pair("ERROR_INVALID_RECAPTCHA_ACTION", "The request contains an invalid ReCAPTCHA action."));
        r02.put(17200, new Pair("ERROR_RECAPTCHA_NOT_ENABLED", "ReCAPTCHA is not enabled."));
        r02.put(17204, new Pair("ERROR_MISSING_CLIENT_TYPE", "The request is missing the ReCAPTCHA client type."));
        r02.put(17205, new Pair("ERROR_MISSING_RECAPTCHA_VERSION", "The request is missing the ReCAPTCHA version."));
        r02.put(17206, new Pair("ERROR_INVALID_RECAPTCHA_VERSION", "The request contains an invalid ReCAPTCHA version."));
        r02.put(17207, new Pair("ERROR_INVALID_REQ_TYPE", "The request is invalid. This can occur if input parameters are missing or malformed."));
        r02.put(17056, new Pair("ERROR_CAPTCHA_CHECK_FAILED", "The ReCAPTCHA assessment failed for this request."));
    }

    public static C0796h zza(Status r32) {
        int r02 = r32.f10163a;
        String r12 = zza(zzb(r02), r32);
        if (r02 == 17020) goto L60;
        if (r02 == 17021) goto L58;
        if (r02 == 17051) goto L56;
        if (r02 == 17052) goto L54;
        switch(r02) {
            case 17000: goto L56;
            case 17002: goto L56;
            case 17004: goto L56;
            case 17005: goto L58;
            case 17006: goto L52;
            case 17007: goto L50;
            case 17008: goto L56;
            case 17009: goto L56;
            case 17010: goto L48;
            case 17011: goto L58;
            case 17012: goto L50;
            case 17038: goto L52;
            case 17049: goto L56;
            case 17068: goto L52;
            case 17077: goto L56;
            case 17079: goto L52;
            case 17080: goto L46;
            case 17081: goto L56;
            case 17082: goto L56;
            case 17083: goto L56;
            case 17084: goto L56;
            case 17085: goto L52;
            case 17086: goto L52;
            case 17087: goto L52;
            case 17088: goto L52;
            case 17089: goto L52;
            case 17090: goto L52;
            case 17091: goto L52;
            case 17093: goto L52;
            case 17094: goto L56;
            case 17095: goto L52;
            case 17096: goto L52;
            case 17200: goto L44;
            case 17201: goto L52;
            case 17202: goto L52;
            case 17203: goto L52;
            case 17204: goto L52;
            case 17205: goto L52;
            case 17206: goto L52;
            case 17207: goto L52;
            case 17209: goto L52;
            case 17210: goto L52;
            case 17214: goto L52;
            case 17495: goto L42;
            case 17499: goto L40;
            case 18001: goto L52;
            case 18002: goto L52;
            default: goto L12;
        };
    L12:
        switch(r02) {
            case 17014: goto L38;
            case 17015: goto L36;
            case 17016: goto L34;
            case 17017: goto L58;
            default: goto L13;
        };
    L13:
        switch(r02) {
            case 17024: goto L56;
            case 17025: goto L50;
            case 17026: goto L32;
            default: goto L14;
        };
    L14:
        switch(r02) {
            case 17028: goto L52;
            case 17029: goto L30;
            case 17030: goto L30;
            case 17031: goto L28;
            case 17032: goto L28;
            case 17033: goto L28;
            case 17034: goto L56;
            case 17035: goto L56;
            default: goto L15;
        };
    L15:
        switch(r02) {
            case 17040: goto L52;
            case 17041: goto L56;
            case 17042: goto L56;
            case 17043: goto L56;
            case 17044: goto L56;
            case 17045: goto L56;
            case 17046: goto L56;
            default: goto L16;
        };
    L16:
        switch(r02) {
            case 17056: goto L26;
            case 17057: goto L24;
            case 17058: goto L24;
            default: goto L17;
        };
    L17:
        switch(r02) {
            case 17061: goto L22;
            case 17062: goto L24;
            case 17063: goto L46;
            case 17064: goto L52;
            case 17065: goto L24;
            default: goto L18;
        };
    L18:
        switch(r02) {
            case 17071: goto L52;
            case 17072: goto L52;
            case 17073: goto L52;
            case 17074: goto L52;
            case 17075: goto L56;
            default: goto L20;
        };
    L20:
        return new C0796h("An internal error has occurred.");
    L22:
        return new C0797i(zza("There was a failure in the connection between the web widget and the Firebase Auth backend.", r32));
    L24:
        return new C1207h(zza(r02), r12);
    L26:
        return new C1207h(zza(r02), r12);
    L28:
        return new C1207h(zza(r02), r12);
    L30:
        return new C1207h(zza(r02), r12);
    L32:
        return new k(zza(r02), r12);
    L34:
        return new C0796h(zza("User was not linked to an account with the given provider.", r32));
    L36:
        return new C0796h(zza("User has already been linked to the given provider.", r32));
    L38:
        return new C1207h(zza(r02), r12);
    L40:
        return new C0796h(zza("An internal error has occurred.", r32));
    L42:
        return new a(zza("Please sign in before trying to get a token.", r32));
    L44:
        return new C1207h(zza(r02), r12);
    L46:
        return new C0790b(r12);
    L48:
        return new C0799k(zza("We have blocked all requests from this device due to unusual activity. Try again later.", r32));
    L50:
        return new C1207h(zza(r02), r12);
    L52:
        return new C1208i(zza(r02), r12);
    L54:
        return new C0799k(r12);
    L56:
        return new C1207h(zza(r02), r12);
    L58:
        return new C1207h(zza(r02), r12);
    L60:
        return new C0797i(zza("A network error (such as timeout, interrupted connection or unreachable host) has occurred.", r32));
    }

    private static String zzb(int r12) {
        Pair<String, String> r13 = zza.get(r12);
        if (r13 != null) goto L5;
        return "An internal error has occurred.";
    L5:
        return (String) r13.second;
    }

    public static boolean zzc(Exception r12) {
        if ((r12 instanceof C1208i) == true) goto L5;
        return false;
    L5:
        return ((C1208i) r12).f12590a.endsWith("INVALID_RECAPTCHA_TOKEN");
    }

    public static boolean zzd(Exception r12) {
        if ((r12 instanceof C1208i) == true) goto L5;
        return false;
    L5:
        return ((C1208i) r12).f12590a.endsWith("MISSING_RECAPTCHA_TOKEN");
    }

    public static boolean zzb(Exception r12) {
        if ((r12 instanceof C1208i) == true) goto L5;
        return false;
    L5:
        return ((C1208i) r12).f12590a.endsWith("APP_NOT_AUTHORIZED");
    }

    public static C0796h zza(Status r02, AbstractC1202c r12, String r22, String r32) {
        int r13 = r02.f10163a;
        if (r13 != 17012) goto L5;
    L11:
        String r03 = zza(zzb(r13), r02);
        return new C1207h(zza(r13), r03);
    L5:
        if (r13 == 17007) goto L11;
        if (r13 == 17025) goto L11;
        return zza(r02);
    }

    private static String zza(String r22, Status r32) {
        if (TextUtils.isEmpty(r32.f10164b) == false) goto L6;
        return r22;
    L6:
        return String.format(r.q(r22, " [ %s ]"), new Object[]{r32.f10164b});
    }

    public static j zza(FirebaseAuth r8, zzaas r9, l r10) {
        zzu.zza(r8);
        zzu.zza(r9);
        Pair<String, String> r02 = zza.get(17078);
        String r22 = (String) r02.first;
        String r03 = (String) r02.second;
        List<q> r32 = r9.zzc();
        ArrayList r42 = new ArrayList();
        Iterator<q> r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L8;
        q r52 = r33.next();
        if ((r52 instanceof v) == false) goto L4;
        r42.add((v) r52);
        goto L4
    L8:
        List<q> r34 = r9.zzc();
        ArrayList r43 = new ArrayList();
        Iterator<q> r35 = r34.iterator();
    L10:
        if (r35.hasNext() == false) goto L14;
        q r53 = r35.next();
        if ((r53 instanceof y) == false) goto L10;
        r43.add((y) r53);
        goto L10
    L14:
        List<q> r36 = r9.zzc();
        String r44 = r9.zzb();
        I.g(r36);
        I.e(r44);
        ArrayList r45 = new ArrayList();
        ArrayList r54 = new ArrayList();
        Iterator<q> r37 = r36.iterator();
    L16:
        if (r37.hasNext() == false) goto L25;
        q r6 = r37.next();
        if ((r6 instanceof v) == true) goto L19;
        if ((r6 instanceof y) == false) goto L24;
        r54.add((y) r6);
        goto L16
    L24:
        throw new IllegalArgumentException("MultiFactorInfo must be either PhoneMultiFactorInfo or TotpMultiFactorInfo. The factorId of this MultiFactorInfo: ".concat(r6.b()));
    L19:
        r45.add((v) r6);
        goto L16
    L25:
        C0794f r82 = r8.f10652a;
        r82.a();
        r9.zza();
        e r102 = (e) r10;
        I.e(r82.f9838b);
        return new j(r22, r03);
    }

    private static String zza(int r12) {
        Pair<String, String> r13 = zza.get(r12);
        if (r13 != null) goto L5;
        return "INTERNAL_ERROR";
    L5:
        return (String) r13.first;
    }

    public static boolean zza(Exception r12) {
        if ((r12 instanceof C1208i) == true) goto L5;
        return false;
    L5:
        return ((C1208i) r12).f12590a.endsWith("ALTERNATE_CLIENT_IDENTIFIER_REQUIRED");
    }
}
