package defpackage;

import android.util.Log;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class iq3 {
    public static final long a;
    public static final long b;
    public static final /* synthetic */ int c = 0;

    static {
        xw2 xw2Var = uk4.t;
        a = bki.d0(5, yk4.MINUTES);
        b = bki.d0(25, yk4.HOURS);
    }

    public static final boolean a(Date date, boolean z, bg2 bg2Var, gt5 gt5Var) {
        String strL;
        String str;
        byte b2 = 1;
        if (date == null) {
            return true;
        }
        qe8 qe8Var = qe8.DEBUG;
        zl3 zl3Var = new zl3(qe8Var, z, b2);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) zl3Var.b();
                    Log.d(strL, str);
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 2:
                Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) zl3Var.b();
                    Log.d(strL, str);
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 6:
                Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) zl3Var.b();
                    Log.d(strL, str);
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) zl3Var.b();
                    Log.d(strL, str);
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 12:
                Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) zl3Var.b());
                }
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            case 14:
                Log.e("[Purchases] - ERROR", (String) zl3Var.b());
                return b(date, ((uk4) gt5Var.j(Boolean.valueOf(z))).q, bg2Var);
            default:
                qp3.c();
                return false;
        }
    }

    public static final boolean b(Date date, long j, bg2 bg2Var) {
        if (date == null) {
            return true;
        }
        xw2 xw2Var = uk4.t;
        return uk4.c(bki.e0(new Date().getTime() - date.getTime(), yk4.MILLISECONDS), j) >= 0;
    }
}
