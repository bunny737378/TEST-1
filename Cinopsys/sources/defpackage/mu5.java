package defpackage;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class mu5 {
    public static final mu5 c = new mu5("PRODUCTION", (byte) 0);
    public final /* synthetic */ byte a;
    public final String b;

    public mu5(String str) {
        this.a = (byte) 3;
        this.b = cg5.j(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat(str);
    }

    public static void a(w1 w1Var, sge sgeVar) {
        String str = sgeVar.a;
        if (str != null) {
            w1Var.g0("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        w1Var.g0("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        w1Var.g0("X-CRASHLYTICS-API-CLIENT-VERSION", "21.1.0");
        w1Var.g0("Accept", "application/json");
        w1Var.g0("X-CRASHLYTICS-DEVICE-MODEL", sgeVar.b);
        String str2 = sgeVar.c;
        if (str2 != null) {
            w1Var.g0("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = sgeVar.d;
        if (str3 != null) {
            w1Var.g0("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = sgeVar.e.c().a;
        if (str4 != null) {
            w1Var.g0("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(sge sgeVar) {
        HashMap map = new HashMap();
        map.put("build_version", sgeVar.h);
        map.put("display_version", sgeVar.g);
        map.put("source", Integer.toString(sgeVar.i));
        String str = sgeVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public static String g(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e);
                str2 = cg5.n(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return lra.p(str, " : ", str2);
    }

    public final JSONObject c(tp6 tp6Var) {
        int iC = tp6Var.c();
        xe8 xe8Var = xe8.R;
        xe8Var.E("Settings response code was: " + iC);
        String str = this.b;
        if (iC != 200 && iC != 201 && iC != 202 && iC != 203) {
            String strK = cg5.k(iC, "Settings request failed; (status: ", ") from ", str);
            if (xe8Var.t(6)) {
                Log.e("FirebaseCrashlytics", strK, null);
            }
            return null;
        }
        String strB = tp6Var.b();
        try {
            return new JSONObject(strB);
        } catch (Exception e) {
            xe8Var.F(e, "Failed to parse settings JSON from ".concat(str));
            xe8Var.F(null, "Settings response " + strB);
            return null;
        }
    }

    public final void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", g(this.b, str, objArr));
        }
    }

    public final void e(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", g(this.b, str, objArr), remoteException);
        }
    }

    public final void f(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", g(this.b, str, objArr));
        }
    }

    public final String toString() {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                return str;
            case 1:
            default:
                return super.toString();
            case 2:
                return tb2.p(new StringBuilder("<"), str, '>');
        }
    }

    public /* synthetic */ mu5(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public mu5(String str, jy1 jy1Var) {
        this.a = (byte) 1;
        this.b = str;
    }
}
