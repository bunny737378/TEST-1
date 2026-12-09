package defpackage;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class a33 {
    public static final Pattern e;
    public static final Pattern f;
    public final HashSet a = new HashSet();
    public final Executor b;
    public final s23 c;
    public final s23 d;

    static {
        Charset.forName("UTF-8");
        e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public a33(Executor executor, s23 s23Var, s23 s23Var2) {
        this.b = executor;
        this.c = s23Var;
        this.d = s23Var2;
    }

    public static HashSet b(s23 s23Var) {
        HashSet hashSet = new HashSet();
        u23 u23VarC = s23Var.c();
        if (u23VarC != null) {
            Iterator<String> itKeys = u23VarC.b.keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    public static String c(s23 s23Var, String str) {
        u23 u23VarC = s23Var.c();
        if (u23VarC == null) {
            return null;
        }
        try {
            return u23VarC.b.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void e(String str, String str2) {
        Log.w("FirebaseRemoteConfig", bjb.q("No value of type '", str2, "' exists for parameter key '", str, "'."));
    }

    public final void a(String str, u23 u23Var) {
        if (u23Var == null) {
            return;
        }
        synchronized (this.a) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                this.b.execute(new dy1((m3d) it.next(), str, u23Var, (byte) 1));
            }
        }
    }

    public final ve5 d(String str) {
        s23 s23Var = this.c;
        String strC = c(s23Var, str);
        if (strC != null) {
            a(str, s23Var.c());
            return new ve5(strC, 2);
        }
        String strC2 = c(this.d, str);
        if (strC2 != null) {
            return new ve5(strC2, 1);
        }
        e(str, "FirebaseRemoteConfigValue");
        return new ve5("", 0);
    }
}
