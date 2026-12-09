package defpackage;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public final class gcl extends x5l {
    public SecureRandom u;
    public final AtomicLong v;
    public int w;
    public Integer x;
    public static final String[] y = {"firebase_", "google_", "ga_"};
    public static final List z = Arrays.asList("currency", "transaction_id", "value");
    public static final String[] A = {"_err"};

    public gcl(f4l f4lVar) {
        super(f4lVar);
        this.x = null;
        this.v = new AtomicLong(0L);
    }

    public static final boolean A0(int i, Bundle bundle) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean E0(String str, String[] strArr) {
        ual.p(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final String F0(int i) {
        if (i == 3) {
            return "invalid_param_name";
        }
        if (i == 4) {
            return "invalid_param_value";
        }
        if (i == 5) {
            return "too_many_params";
        }
        if (i == 14) {
            return "invalid_param_name";
        }
        if (i == 17) {
            return "too_many_params";
        }
        if (i == 25) {
            return "invalid_param_value";
        }
        if (i == 28) {
            return "too_many_params";
        }
        switch (i) {
            case 20:
            case 21:
                return "invalid_param_name";
            case 22:
            case 23:
                return "invalid_param_value";
            default:
                return "";
        }
    }

    public static boolean G0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static byte[] L0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static ArrayList W0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dpk dpkVar = (dpk) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", dpkVar.q);
            bundle.putString("origin", dpkVar.t);
            bundle.putLong("creation_timestamp", dpkVar.v);
            bundle.putString("name", dpkVar.u.t);
            Object objD = dpkVar.u.d();
            ual.p(objD);
            rqh.N(bundle, objD);
            bundle.putBoolean("active", dpkVar.w);
            String str = dpkVar.x;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            itk itkVar = dpkVar.y;
            if (itkVar != null) {
                bundle.putString("timed_out_event_name", itkVar.q);
                wsk wskVar = itkVar.t;
                if (wskVar != null) {
                    bundle.putBundle("timed_out_event_params", wskVar.i());
                }
            }
            bundle.putLong("trigger_timeout", dpkVar.z);
            itk itkVar2 = dpkVar.A;
            if (itkVar2 != null) {
                bundle.putString("triggered_event_name", itkVar2.q);
                wsk wskVar2 = itkVar2.t;
                if (wskVar2 != null) {
                    bundle.putBundle("triggered_event_params", wskVar2.i());
                }
            }
            bundle.putLong("triggered_timestamp", dpkVar.u.u);
            bundle.putLong("time_to_live", dpkVar.B);
            itk itkVar3 = dpkVar.C;
            if (itkVar3 != null) {
                bundle.putString("expired_event_name", itkVar3.q);
                wsk wskVar3 = itkVar3.t;
                if (wskVar3 != null) {
                    bundle.putBundle("expired_event_params", wskVar3.i());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean a1(Context context) {
        ActivityInfo receiverInfo;
        ual.p(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void b1(v0l v0lVar, Bundle bundle, boolean z2) {
        if (bundle != null && v0lVar != null) {
            if (!bundle.containsKey("_sc") || z2) {
                String str = v0lVar.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = v0lVar.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", v0lVar.c);
                return;
            }
            z2 = false;
        }
        if (bundle != null && v0lVar == null && z2) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static boolean e1(String str) {
        ual.m(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean f0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean h1(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
            return true;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            String host = new URL(stringExtra).getHost();
            if (TextUtils.isEmpty(host)) {
                return false;
            }
            return host.matches("^(www\\.)?google(\\.com?)?(\\.[a-z]{2}t?)?$");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String j0(int i, String str, boolean z2) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z2) {
            return str.substring(0, str.offsetByCodePoints(0, i)).concat("...");
        }
        return null;
    }

    public static void t0(ecl eclVar, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        A0(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        eclVar.c(str, "_err", bundle);
    }

    public static MessageDigest u0() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static long v0(byte[] bArr) {
        ual.p(bArr);
        int length = bArr.length;
        long j = 0;
        if (length <= 0) {
            w46.q();
            return 0L;
        }
        int i = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    public static boolean w0(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean x0(String str) {
        return z0((String) z0l.F0.a(null), str);
    }

    public static boolean z0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("*") || Arrays.asList(str.split(",")).contains(str2);
    }

    public final Object B0(int i, Object obj, boolean z2, boolean z3) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return j0(i, obj.toString(), z2);
        }
        if (!z3) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleI0 = I0((Bundle) parcelable);
                if (!bundleI0.isEmpty()) {
                    arrayList.add(bundleI0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final void C0(Bundle bundle, int i, String str, Object obj) {
        if (A0(i, bundle)) {
            zrk zrkVar = ((f4l) this.q).v;
            bundle.putString("_ev", j0(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int D0(String str) {
        f4l f4lVar = (f4l) this.q;
        if ("_ldl".equals(str)) {
            zrk zrkVar = f4lVar.v;
            return 2048;
        }
        if ("_id".equals(str)) {
            zrk zrkVar2 = f4lVar.v;
            return 256;
        }
        if ("_lgclid".equals(str)) {
            zrk zrkVar3 = f4lVar.v;
            return 100;
        }
        zrk zrkVar4 = f4lVar.v;
        return 36;
    }

    public final boolean H0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((f4l) this.q).v.d0("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle I0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objL0 = l0(str, bundle.get(str));
                if (objL0 == null) {
                    f4l f4lVar = (f4l) this.q;
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.C.b("Param value can't be null", f4lVar.B.b(str));
                } else {
                    s0(bundle2, str, objL0);
                }
            }
        }
        return bundle2;
    }

    public final itk J0(String str, String str2, Bundle bundle, String str3, long j, long j2, boolean z2, h0l h0lVar) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m1(str2) != 0) {
            f4l f4lVar = (f4l) this.q;
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("Invalid conditional property event name", f4lVar.B.c(str2));
            vbd.q();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleM0 = m0(str, str2, bundle2, Collections.singletonList("_o"), true, h0lVar);
        if (z2) {
            bundleM0 = I0(bundleM0);
        }
        ual.p(bundleM0);
        return new itk(str2, new wsk(bundleM0), str3, j, j2);
    }

    public final boolean K0(Context context, String str) {
        Signature[] signatureArr;
        f4l f4lVar = (f4l) this.q;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoA = ufk.a(context).a(64, str);
            if (packageInfoA == null || (signatureArr = packageInfoA.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Error obtaining certificate", e2);
            return true;
        }
    }

    public final boolean M0(int i) {
        Boolean bool = ((f4l) this.q).o().w;
        if (N0() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int N0() {
        Integer numValueOf = this.x;
        if (numValueOf == null) {
            f4l f4lVar = (f4l) this.q;
            e36 e36Var = e36.b;
            Context context = f4lVar.q;
            e36Var.getClass();
            AtomicBoolean atomicBoolean = m46.a;
            int i = 0;
            try {
                i = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            numValueOf = Integer.valueOf(i / 1000);
            this.x = numValueOf;
        }
        return numValueOf.intValue();
    }

    public final void O0(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Params already contained engagement", Long.valueOf(j2));
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    public final void P0(String str, pvk pvkVar) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning string value to wrapper", e);
        }
    }

    public final void Q0(pvk pvkVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning long value to wrapper", e);
        }
    }

    public final void R0(pvk pvkVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning int value to wrapper", e);
        }
    }

    public final void S0(pvk pvkVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning byte array to wrapper", e);
        }
    }

    public final void T0(pvk pvkVar, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z2);
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning boolean value to wrapper", e);
        }
    }

    public final void U0(pvk pvkVar, Bundle bundle) {
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning bundle value to wrapper", e);
        }
    }

    public final void V0(pvk pvkVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning bundle list to wrapper", e);
        }
    }

    public final URL X0(long j, String str, String str2, String str3) {
        f4l f4lVar = (f4l) this.q;
        try {
            ual.m(str2);
            ual.m(str);
            String strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v192000." + N0()) + "&rdid=" + str2 + "&bundleid=" + str + "&retry=" + j;
            if (str.equals(f4lVar.v.d0("debug.deferred.deeplink"))) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException | MalformedURLException e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    public final boolean Y0(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = ((f4l) this.q).q.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    public final void Z0(String str, double d) {
        f4l f4lVar = (f4l) this.q;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = f4lVar.q.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d));
            if (editorEdit.commit()) {
                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                Context context = f4lVar.q;
                if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                }
            }
        } catch (RuntimeException e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("Failed to persist Deferred Deep Link. exception", e);
        }
    }

    @Override // defpackage.x5l
    public final boolean a0() {
        return true;
    }

    public final long c1() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.v;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.v;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((f4l) this.q).C.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.w + 1;
            this.w = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    public final int d0(String str) {
        if (!i1("event param", str)) {
            return 3;
        }
        if (!k1("event param", null, null, str)) {
            return 14;
        }
        zrk zrkVar = ((f4l) this.q).v;
        return !l1(40, "event param", str) ? 3 : 0;
    }

    public final SecureRandom d1() {
        P();
        SecureRandom secureRandom = this.u;
        if (secureRandom != null) {
            return secureRandom;
        }
        SecureRandom secureRandom2 = new SecureRandom();
        this.u = secureRandom2;
        return secureRandom2;
    }

    public final int e0(String str) {
        if (!j1("event param", str)) {
            return 3;
        }
        if (!k1("event param", null, null, str)) {
            return 14;
        }
        zrk zrkVar = ((f4l) this.q).v;
        return !l1(40, "event param", str) ? 3 : 0;
    }

    public final void f1(Bundle bundle, Uri uri, boolean z2) {
        String string;
        if (uri != null) {
            try {
                if (!uri.isHierarchical() || uri.getScheme() == null || uri.getAuthority() == null) {
                    string = "";
                } else {
                    String scheme = uri.getScheme();
                    String authority = uri.getAuthority();
                    String path = uri.getPath();
                    StringBuilder sb = new StringBuilder(String.valueOf(scheme).length() + 3 + String.valueOf(authority).length() + String.valueOf(path).length());
                    sb.append(scheme);
                    sb.append("://");
                    sb.append(authority);
                    sb.append(path);
                    string = sb.toString();
                }
            } catch (UnsupportedOperationException e) {
                k2l k2lVar = ((f4l) this.q).x;
                f4l.m(k2lVar);
                k2lVar.A.b("Install referrer url isn't a hierarchical URI", e);
            }
            if (!TextUtils.isEmpty(string)) {
                bundle.putString("_dlurl", string.substring(0, Math.min(500, string.length())));
            }
            String query = uri.getQuery();
            String str = query != null ? query : "";
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("_dlqp", str.substring(0, Math.min(500, str.length())));
            }
            if (z2) {
                return;
            }
            bundle.putLong("_dlee", 1L);
        }
    }

    public final boolean g0(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String string = obj.toString();
        if (string.codePointCount(0, string.length()) <= i) {
            return true;
        }
        k2l k2lVar = ((f4l) this.q).x;
        f4l.m(k2lVar);
        k2lVar.C.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
        return false;
    }

    public final Bundle g1(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        f4l f4lVar = (f4l) this.q;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter2 = uri.getQueryParameter("utm_campaign");
                    queryParameter3 = uri.getQueryParameter("utm_source");
                    queryParameter4 = uri.getQueryParameter("utm_medium");
                    queryParameter5 = uri.getQueryParameter("gclid");
                    queryParameter6 = uri.getQueryParameter("gbraid");
                    queryParameter7 = uri.getQueryParameter("utm_id");
                    queryParameter8 = uri.getQueryParameter("dclid");
                    queryParameter9 = uri.getQueryParameter("srsltid");
                    queryParameter = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (!TextUtils.isEmpty(queryParameter2) || !TextUtils.isEmpty(queryParameter3) || !TextUtils.isEmpty(queryParameter4) || !TextUtils.isEmpty(queryParameter5) || !TextUtils.isEmpty(queryParameter6) || !TextUtils.isEmpty(queryParameter7) || !TextUtils.isEmpty(queryParameter8) || !TextUtils.isEmpty(queryParameter9) || !TextUtils.isEmpty(queryParameter)) {
                    Bundle bundle = new Bundle();
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString("campaign", queryParameter2);
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString("source", queryParameter3);
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString("medium", queryParameter4);
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("gclid", queryParameter5);
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("gbraid", queryParameter6);
                    }
                    String queryParameter10 = uri.getQueryParameter("gad_source");
                    if (!TextUtils.isEmpty(queryParameter10)) {
                        bundle.putString("gad_source", queryParameter10);
                    }
                    String queryParameter11 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter11)) {
                        bundle.putString("term", queryParameter11);
                    }
                    String queryParameter12 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter12)) {
                        bundle.putString("content", queryParameter12);
                    }
                    String queryParameter13 = uri.getQueryParameter("aclid");
                    if (!TextUtils.isEmpty(queryParameter13)) {
                        bundle.putString("aclid", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("cp1");
                    if (!TextUtils.isEmpty(queryParameter14)) {
                        bundle.putString("cp1", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter15)) {
                        bundle.putString("anid", queryParameter15);
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("campaign_id", queryParameter7);
                    }
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("dclid", queryParameter8);
                    }
                    String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter16)) {
                        bundle.putString("source_platform", queryParameter16);
                    }
                    String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter17)) {
                        bundle.putString("creative_format", queryParameter17);
                    }
                    String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter18)) {
                        bundle.putString("marketing_tactic", queryParameter18);
                    }
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString("srsltid", queryParameter9);
                    }
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("sfmc_id", queryParameter);
                    }
                    for (String str : uri.getQueryParameterNames()) {
                        if (str.startsWith("gad_")) {
                            String queryParameter19 = uri.getQueryParameter(str);
                            if (!TextUtils.isEmpty(queryParameter19)) {
                                bundle.putString(str, queryParameter19);
                            }
                        }
                    }
                    String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                    f4lVar.v.getClass();
                    if (string.length() > 500) {
                        string = j0(500 - 3, string, true);
                    }
                    if (!TextUtils.isEmpty(string)) {
                        bundle.putString("deep_link_url", string);
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.b("Install referrer url isn't a hierarchical URI", e);
            }
        }
        return null;
    }

    public final void h0(String str, String str2, String str3, Bundle bundle, List list, boolean z2, h0l h0lVar) {
        int iD0;
        String str4;
        boolean z3;
        int iK0;
        list = list;
        f4l f4lVar = (f4l) this.q;
        zrk zrkVar = f4lVar.v;
        k2l k2lVar = f4lVar.x;
        r1l r1lVar = f4lVar.B;
        String str5 = null;
        boolean zJ0 = zrkVar.j0(null, z0l.S0);
        gcl gclVar = ((f4l) f4lVar.v.q).A;
        f4l.k(gclVar);
        int i = 231100000;
        int i2 = true != gclVar.M0(231100000) ? 0 : 35;
        int i3 = 0;
        boolean z4 = false;
        for (String str6 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str6)) {
                iD0 = !z2 ? d0(str6) : 0;
                if (iD0 == 0) {
                    iD0 = e0(str6);
                }
            } else {
                iD0 = 0;
            }
            if (iD0 != 0) {
                C0(bundle, iD0, str6, iD0 == 3 ? str6 : str5);
                bundle.remove(str6);
                if (zJ0) {
                    h0lVar.b(str, F0(iD0));
                }
                i2 = i2;
            } else {
                if (f0(bundle.get(str6))) {
                    f4l.m(k2lVar);
                    k2lVar.C.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str6);
                    iK0 = 22;
                    str4 = str6;
                    z3 = true;
                } else {
                    str4 = str6;
                    z3 = true;
                    iK0 = k0(str, str2, str4, bundle.get(str6), bundle, list, z2, false, h0lVar);
                }
                if (iK0 == 0 || "_ev".equals(str4)) {
                    if (e1(str4) && !E0(str4, dbg.f)) {
                        int i4 = i3 + 1;
                        if (M0(i)) {
                            if (i4 > i2) {
                                if (!z4) {
                                    f4l.m(k2lVar);
                                    h2l h2lVar = k2lVar.z;
                                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 55);
                                    sb.append("Item can't contain more than ");
                                    sb.append(i2);
                                    sb.append(" item-scoped custom params");
                                    h2lVar.c(r1lVar.a(str2), r1lVar.e(bundle), sb.toString());
                                }
                                A0(28, bundle);
                                bundle.remove(str4);
                                if (zJ0) {
                                    h0lVar.b(str, F0(28));
                                }
                                list = list;
                                i3 = i4;
                                i2 = i2;
                                z4 = z3;
                            }
                            str5 = null;
                            i = 231100000;
                        } else {
                            f4l.m(k2lVar);
                            k2lVar.z.c(r1lVar.a(str2), r1lVar.e(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                            A0(23, bundle);
                            bundle.remove(str4);
                            if (zJ0) {
                                h0lVar.b(str, F0(23));
                            }
                        }
                        i3 = i4;
                    }
                    i2 = i2;
                    str5 = null;
                    i = 231100000;
                } else {
                    C0(bundle, iK0, str4, bundle.get(str4));
                    bundle.remove(str4);
                    if (zJ0) {
                        h0lVar.b(str, F0(iK0));
                    }
                }
            }
            i2 = i2;
            str5 = null;
            i = 231100000;
        }
    }

    public final boolean i0(String str) {
        f4l f4lVar = (f4l) this.q;
        if (TextUtils.isEmpty(str)) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.z.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        ual.p(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        k2l k2lVar2 = f4lVar.x;
        f4l.m(k2lVar2);
        k2lVar2.z.b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", k2l.d0(str));
        return false;
    }

    public final boolean i1(String str, String str2) {
        f4l f4lVar = (f4l) this.q;
        if (str2 == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.z.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.z.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.z.c(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                k2l k2lVar4 = f4lVar.x;
                f4l.m(k2lVar4);
                k2lVar4.z.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean j1(String str, String str2) {
        f4l f4lVar = (f4l) this.q;
        if (str2 == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.z.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.z.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                k2l k2lVar3 = f4lVar.x;
                f4l.m(k2lVar3);
                k2lVar3.z.c(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                k2l k2lVar4 = f4lVar.x;
                f4l.m(k2lVar4);
                k2lVar4.z.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    public final int k0(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z2, boolean z3, h0l h0lVar) {
        int i;
        int size;
        String str4 = str3;
        f4l f4lVar = (f4l) this.q;
        P();
        if (!f0(obj)) {
            i = 0;
        } else {
            if (!z3) {
                return 21;
            }
            if (!E0(str4, dbg.e)) {
                return 20;
            }
            eal ealVarO = f4lVar.o();
            ealVarO.P();
            ealVarO.a0();
            if (ealVarO.g0()) {
                gcl gclVar = ((f4l) ealVarO.q).A;
                f4l.k(gclVar);
                if (gclVar.N0() < 200900) {
                    return 25;
                }
            }
            boolean z4 = obj instanceof Parcelable[];
            if (z4) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.C.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str4, Integer.valueOf(size));
                if (z4) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str4, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str4, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i = 17;
            } else {
                i = 0;
            }
        }
        if (G0(str2) || !G0(str4)) {
            f4lVar.v.getClass();
        } else {
            f4lVar.v.getClass();
        }
        if (!g0("param", str4, 500, obj)) {
            if (!z3) {
                return 4;
            }
            if (obj instanceof Bundle) {
                h0(str, str2, str4, (Bundle) obj, list, z2, h0lVar);
                return i;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.C.c(parcelable.getClass(), str4, "All Parcelable[] elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    h0(str, str2, str4, (Bundle) parcelable, list, z2, h0lVar);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    if (!(obj2 instanceof Bundle)) {
                        k2l k2lVar3 = f4lVar.x;
                        f4l.m(k2lVar3);
                        k2lVar3.C.c(obj2 != null ? obj2.getClass() : "null", str4, "All ArrayList elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    h0(str, str2, str4, (Bundle) obj2, list, z2, h0lVar);
                    i2++;
                    str4 = str3;
                }
            }
        }
        return i;
    }

    public final boolean k1(String str, String[] strArr, String[] strArr2, String str2) {
        f4l f4lVar = (f4l) this.q;
        if (str2 == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.z.b("Name is required and can't be null. Type", str);
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(y[i])) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.z.c(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !E0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && E0(str2, strArr2)) {
            return true;
        }
        k2l k2lVar3 = f4lVar.x;
        f4l.m(k2lVar3);
        k2lVar3.z.c(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final Object l0(String str, Object obj) {
        f4l f4lVar = (f4l) this.q;
        if ("_ev".equals(str)) {
            f4lVar.v.getClass();
            return B0(500, obj, true, true);
        }
        if (G0(str)) {
            f4lVar.v.getClass();
        } else {
            f4lVar.v.getClass();
        }
        return B0(500, obj, false, true);
    }

    public final boolean l1(int i, String str, String str2) {
        f4l f4lVar = (f4l) this.q;
        if (str2 == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.z.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        k2l k2lVar2 = f4lVar.x;
        f4l.m(k2lVar2);
        k2lVar2.z.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    public final Bundle m0(String str, String str2, Bundle bundle, List list, boolean z2, h0l h0lVar) {
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        gcl gclVar = this;
        String str3 = str2;
        String str4 = null;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        f4l f4lVar = (f4l) gclVar.q;
        zrk zrkVar = f4lVar.v;
        r1l r1lVar = f4lVar.B;
        gcl gclVar2 = ((f4l) zrkVar.q).A;
        f4l.k(gclVar2);
        int i4 = gclVar2.M0(201500000) ? 100 : 25;
        boolean zJ0 = f4lVar.v.j0(null, z0l.S0);
        ArrayList arrayList2 = new ArrayList(bundle.keySet());
        Collections.sort(arrayList2, new j3d(z, (byte) 1));
        int size = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        boolean z3 = false;
        while (i5 < size) {
            String str5 = (String) arrayList2.get(i5);
            String str6 = str4;
            boolean zE0 = E0(str3, jn4.o);
            if (list == 0 || !list.contains(str5)) {
                int iD0 = !z2 ? gclVar.d0(str5) : 0;
                if (iD0 == 0) {
                    iD0 = gclVar.e0(str5);
                }
                i = iD0;
            } else {
                i = 0;
            }
            if (i != 0) {
                gclVar.C0(bundle2, i, str5, i == 3 ? str5 : str6);
                bundle2.remove(str5);
                if (zJ0) {
                    h0lVar.b(str, F0(i));
                }
                str3 = str2;
                arrayList = arrayList2;
                i2 = size;
                i3 = i5;
            } else {
                arrayList = arrayList2;
                i2 = size;
                i3 = i5;
                str3 = str2;
                int iK0 = gclVar.k0(str, str3, str5, bundle.get(str5), bundle2, list, z2, zE0, h0lVar);
                if (iK0 == 17) {
                    gclVar.C0(bundle2, 17, str5, Boolean.FALSE);
                } else if (iK0 != 0 && !"_ev".equals(str5)) {
                    gclVar.C0(bundle2, iK0, iK0 == 21 ? str3 : str5, bundle.get(str5));
                    bundle2.remove(str5);
                    if (zJ0) {
                        h0lVar.b(str, F0(iK0));
                    }
                }
                if (e1(str5)) {
                    int i7 = i6 + 1;
                    if (i7 > i4) {
                        if (!z3) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 37);
                            sb.append("Event can't contain more than ");
                            sb.append(i4);
                            sb.append(" params");
                            String string = sb.toString();
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.z.c(r1lVar.a(str3), r1lVar.e(bundle), string);
                        }
                        A0(5, bundle2);
                        bundle2.remove(str5);
                        if (zJ0) {
                            h0lVar.b(str, "too_many_params");
                        }
                        i6 = i7;
                        z3 = true;
                    } else {
                        i6 = i7;
                    }
                }
            }
            i5 = i3 + 1;
            gclVar = this;
            arrayList2 = arrayList;
            str4 = str6;
            size = i2;
        }
        return bundle2;
    }

    public final int m1(String str) {
        if (!j1("event", str)) {
            return 2;
        }
        if (!k1("event", jn4.k, jn4.l, str)) {
            return 13;
        }
        zrk zrkVar = ((f4l) this.q).v;
        return !l1(40, "event", str) ? 2 : 0;
    }

    public final void n0(m2l m2lVar, int i) {
        Bundle bundle = m2lVar.e;
        int i2 = 0;
        boolean z2 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (e1(str) && (i2 = i2 + 1) > i) {
                if (!z2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i);
                    sb.append(" params");
                    String string = sb.toString();
                    f4l f4lVar = (f4l) this.q;
                    k2l k2lVar = f4lVar.x;
                    r1l r1lVar = f4lVar.B;
                    f4l.m(k2lVar);
                    k2lVar.z.c(r1lVar.a(m2lVar.a), r1lVar.e(bundle), string);
                    A0(5, bundle);
                }
                bundle.remove(str);
                z2 = true;
            }
        }
    }

    public final boolean n1(String str) {
        return E0(str, jn4.m);
    }

    public final void o0(Parcelable[] parcelableArr, int i) {
        ual.p(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            boolean z2 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (e1(str) && !E0(str, dbg.f) && (i2 = i2 + 1) > i) {
                    if (!z2) {
                        f4l f4lVar = (f4l) this.q;
                        k2l k2lVar = f4lVar.x;
                        r1l r1lVar = f4lVar.B;
                        f4l.m(k2lVar);
                        h2l h2lVar = k2lVar.z;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i);
                        sb.append(" item-scoped custom parameters");
                        h2lVar.c(r1lVar.b(str), r1lVar.e(bundle), sb.toString());
                    }
                    A0(28, bundle);
                    bundle.remove(str);
                    z2 = true;
                }
            }
        }
    }

    public final int o1(String str) {
        if (!j1("user property", str)) {
            return 6;
        }
        if (!k1("user property", d26.f, null, str)) {
            return 15;
        }
        zrk zrkVar = ((f4l) this.q).v;
        return !l1(24, "user property", str) ? 6 : 0;
    }

    public final void p0(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                if (!bundle.containsKey(str)) {
                    gcl gclVar = ((f4l) this.q).A;
                    f4l.k(gclVar);
                    gclVar.s0(bundle, str, bundle2.get(str));
                }
            }
        }
    }

    public final int q0(String str, Object obj) {
        return "_ldl".equals(str) ? g0("user property referrer", str, D0(str), obj) : g0("user property", str, D0(str), obj) ? 0 : 7;
    }

    public final Object r0(String str, Object obj) {
        return "_ldl".equals(str) ? B0(D0(str), obj, true, false) : B0(D0(str), obj, false, false);
    }

    public final void s0(Bundle bundle, String str, Object obj) {
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
                return;
            }
            if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
                return;
            }
            if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
                return;
            }
            if (obj instanceof Bundle[]) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
                return;
            }
            if (str != null) {
                String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
                f4l f4lVar = (f4l) this.q;
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.C.c(f4lVar.B.b(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
            }
        }
    }

    public final boolean y0(String str) {
        P();
        f4l f4lVar = (f4l) this.q;
        if (((Context) ufk.a(f4lVar.q).a).checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.E.b("Permission not granted", str);
        return false;
    }
}
