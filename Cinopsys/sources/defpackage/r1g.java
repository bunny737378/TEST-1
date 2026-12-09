package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r1g {
    public static final u47 e = new u47(200, 299, 1);
    public final hi2 a;
    public final Object b = new Object();
    public final LinkedHashMap c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();

    public r1g(hi2 hi2Var) {
        this.a = hi2Var;
    }

    public final boolean a(String str) {
        ztk ztkVarA = null;
        try {
            try {
                ztkVarA = this.a.a(5000, 5000, str);
                int iB = ztkVarA.B();
                u47 u47Var = e;
                boolean z = iB <= u47Var.t && u47Var.q <= iB;
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v("[Purchases] - " + se8Var.name(), "Health check for " + str + " returned " + iB + " (healthy=" + z + ')');
                }
                ztkVarA.u();
                return z;
            } catch (IOException e2) {
                se8 se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.v("[Purchases] - " + se8Var2.name(), "Health check for " + str + " failed to connect: " + e2);
                }
                if (ztkVarA != null) {
                    ztkVarA.u();
                }
                return false;
            }
        } catch (Throwable th) {
            if (ztkVarA != null) {
                ztkVarA.u();
            }
            throw th;
        }
    }
}
