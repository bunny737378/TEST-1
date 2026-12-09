package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ws6 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final m37 a;
    public final Context b;
    public final String c;
    public final wd5 d;
    public final pn3 e;
    public oq0 f;

    public ws6(Context context, String str, wd5 wd5Var, pn3 pn3Var) {
        if (context == null) {
            ds.i("appContext must not be null");
            throw null;
        }
        if (str == null) {
            ds.i("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = wd5Var;
        this.e = pn3Var;
        this.a = new m37();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final sd5 b(boolean z) {
        String str;
        String str2 = null;
        if (Looper.getMainLooper().isCurrentThread()) {
            String str3 = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        }
        wd5 wd5Var = this.d;
        if (z) {
            try {
                str = ((rq0) leg.P(((vd5) wd5Var).e(), 10000L)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) leg.P(((vd5) wd5Var).c(), 10000L);
        } catch (Exception e2) {
            Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", e2);
        }
        return new sd5(str2, str);
    }

    public final synchronized oq0 c() {
        String str;
        oq0 oq0Var = this.f;
        if (oq0Var != null && (oq0Var.b != null || !this.e.k())) {
            return this.f;
        }
        xe8 xe8Var = xe8.R;
        xe8Var.E("Determining Crashlytics installation ID...");
        Context context = this.b;
        String str2 = iv2.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        xe8Var.E("Cached Firebase Installation ID: " + string);
        if (this.e.k()) {
            sd5 sd5VarB = b(false);
            xe8Var.E("Fetched Firebase Installation ID: " + sd5VarB.a);
            if (sd5VarB.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                sd5VarB = new sd5(str, null);
            }
            if (Objects.equals(sd5VarB.a, string)) {
                this.f = new oq0(sharedPreferences.getString("crashlytics.installation.id", null), sd5VarB.a, sd5VarB.b);
            } else {
                this.f = new oq0(a(sharedPreferences, sd5VarB.a), sd5VarB.a, sd5VarB.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new oq0(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f = new oq0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        xe8Var.E("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        m37 m37Var = this.a;
        Context context = this.b;
        synchronized (m37Var) {
            String str2 = m37Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                m37Var.a = str2;
            }
            str = "".equals(str2) ? null : m37Var.a;
        }
        return str;
    }
}
