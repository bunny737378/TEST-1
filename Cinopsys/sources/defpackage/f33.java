package defpackage;

import android.os.Bundle;
import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: loaded from: classes.dex */
public final class f33 {
    public static final pv d = pv.d();
    public static volatile f33 e;
    public final RemoteConfigManager a = RemoteConfigManager.getInstance();
    public ax6 b = new ax6();
    public final w54 c = w54.b();

    public static synchronized f33 e() {
        if (e == null) {
            e = new f33();
        }
        return e;
    }

    public static boolean k(long j) {
        return j >= 0;
    }

    public static boolean l(String str) {
        if (!str.trim().isEmpty()) {
            for (String str2 : str.split(";")) {
                if (str2.trim().equals("23.0.1")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(long j) {
        return j >= 0;
    }

    public static boolean o(double d2) {
        return 0.0d <= d2 && d2 <= 1.0d;
    }

    public final rra a(dtk dtkVar) {
        w54 w54Var = this.c;
        String strQ = dtkVar.q();
        if (strQ == null) {
            w54Var.getClass();
            w54.c.a("Key is null when getting boolean value on device cache.");
            return new rra();
        }
        if (w54Var.a == null) {
            w54Var.c(w54.a());
            if (w54Var.a == null) {
                return new rra();
            }
        }
        if (!w54Var.a.contains(strQ)) {
            return new rra();
        }
        try {
            return new rra(Boolean.valueOf(w54Var.a.getBoolean(strQ, false)));
        } catch (ClassCastException e2) {
            w54.c.b("Key %s from sharedPreferences has type other than long: %s", strQ, e2.getMessage());
            return new rra();
        }
    }

    public final rra b(dtk dtkVar) {
        w54 w54Var = this.c;
        String strQ = dtkVar.q();
        if (strQ == null) {
            w54Var.getClass();
            w54.c.a("Key is null when getting double value on device cache.");
            return new rra();
        }
        if (w54Var.a == null) {
            w54Var.c(w54.a());
            if (w54Var.a == null) {
                return new rra();
            }
        }
        if (!w54Var.a.contains(strQ)) {
            return new rra();
        }
        try {
            try {
                return new rra(Double.valueOf(Double.longBitsToDouble(w54Var.a.getLong(strQ, 0L))));
            } catch (ClassCastException e2) {
                w54.c.b("Key %s from sharedPreferences has type other than double: %s", strQ, e2.getMessage());
                return new rra();
            }
        } catch (ClassCastException unused) {
            return new rra(Double.valueOf(Float.valueOf(w54Var.a.getFloat(strQ, 0.0f)).doubleValue()));
        }
    }

    public final rra c(dtk dtkVar) {
        w54 w54Var = this.c;
        String strQ = dtkVar.q();
        if (strQ == null) {
            w54Var.getClass();
            w54.c.a("Key is null when getting long value on device cache.");
            return new rra();
        }
        if (w54Var.a == null) {
            w54Var.c(w54.a());
            if (w54Var.a == null) {
                return new rra();
            }
        }
        if (!w54Var.a.contains(strQ)) {
            return new rra();
        }
        try {
            return new rra(Long.valueOf(w54Var.a.getLong(strQ, 0L)));
        } catch (ClassCastException e2) {
            w54.c.b("Key %s from sharedPreferences has type other than long: %s", strQ, e2.getMessage());
            return new rra();
        }
    }

    public final rra d(dtk dtkVar) {
        w54 w54Var = this.c;
        String strQ = dtkVar.q();
        if (strQ == null) {
            w54Var.getClass();
            w54.c.a("Key is null when getting String value on device cache.");
            return new rra();
        }
        if (w54Var.a == null) {
            w54Var.c(w54.a());
            if (w54Var.a == null) {
                return new rra();
            }
        }
        if (!w54Var.a.contains(strQ)) {
            return new rra();
        }
        try {
            return new rra(w54Var.a.getString(strQ, ""));
        } catch (ClassCastException e2) {
            w54.c.b("Key %s from sharedPreferences has type other than String: %s", strQ, e2.getMessage());
            return new rra();
        }
    }

    public final Boolean f() {
        o33 o33Var;
        byte b;
        p33 p33Var;
        synchronized (o33.class) {
            o33Var = o33.E;
            b = 10;
            if (o33Var == null) {
                o33Var = new o33(b);
                o33.E = o33Var;
            }
        }
        rra rraVarG = g(o33Var);
        if ((rraVarG.b() ? (Boolean) rraVarG.a() : Boolean.FALSE).booleanValue()) {
            return Boolean.FALSE;
        }
        synchronized (p33.class) {
            p33Var = p33.E;
            if (p33Var == null) {
                p33Var = new p33(b);
                p33.E = p33Var;
            }
        }
        rra rraVarA = a(p33Var);
        if (rraVarA.b()) {
            return (Boolean) rraVarA.a();
        }
        rra rraVarG2 = g(p33Var);
        if (rraVarG2.b()) {
            return (Boolean) rraVarG2.a();
        }
        return null;
    }

    public final rra g(dtk dtkVar) {
        Bundle bundle = this.b.a;
        String strR = dtkVar.r();
        if (strR == null || !bundle.containsKey(strR)) {
            return new rra();
        }
        try {
            Boolean bool = (Boolean) bundle.get(strR);
            return bool == null ? new rra() : new rra(bool);
        } catch (ClassCastException e2) {
            ax6.b.b("Metadata key %s contains type other than boolean: %s", strR, e2.getMessage());
            return new rra();
        }
    }

    public final rra h(dtk dtkVar) {
        Bundle bundle = this.b.a;
        String strR = dtkVar.r();
        if (strR == null || !bundle.containsKey(strR)) {
            return new rra();
        }
        Object obj = bundle.get(strR);
        if (obj == null) {
            return new rra();
        }
        if (obj instanceof Float) {
            return new rra(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return new rra((Double) obj);
        }
        ax6.b.b("Metadata key %s contains type other than double: %s", strR);
        return new rra();
    }

    public final rra i(dtk dtkVar) {
        rra rraVar;
        Bundle bundle = this.b.a;
        String strR = dtkVar.r();
        if (strR == null || !bundle.containsKey(strR)) {
            rraVar = new rra();
        } else {
            try {
                Integer num = (Integer) bundle.get(strR);
                rraVar = num == null ? new rra() : new rra(num);
            } catch (ClassCastException e2) {
                ax6.b.b("Metadata key %s contains type other than int: %s", strR, e2.getMessage());
                rraVar = new rra();
            }
        }
        return rraVar.b() ? new rra(Long.valueOf(((Integer) rraVar.a()).intValue())) : new rra();
    }

    public final long j() {
        x33 x33Var;
        synchronized (x33.class) {
            x33Var = x33.E;
            if (x33Var == null) {
                x33Var = new x33((byte) 10);
                x33.E = x33Var;
            }
        }
        rra rraVar = this.a.getLong("fpr_rl_time_limit_sec");
        if (rraVar.b() && ((Long) rraVar.a()).longValue() > 0) {
            this.c.e("com.google.firebase.perf.TimeLimitSec", ((Long) rraVar.a()).longValue());
            return ((Long) rraVar.a()).longValue();
        }
        rra rraVarC = c(x33Var);
        if (!rraVarC.b() || ((Long) rraVarC.a()).longValue() <= 0) {
            return 600L;
        }
        return ((Long) rraVarC.a()).longValue();
    }

    public final boolean n() {
        z33 z33Var;
        byte b;
        boolean zBooleanValue;
        y33 y33Var;
        boolean zL;
        Boolean boolF = f();
        if (boolF == null || boolF.booleanValue()) {
            synchronized (z33.class) {
                z33Var = z33.E;
                b = 10;
                if (z33Var == null) {
                    z33Var = new z33(b);
                    z33.E = z33Var;
                }
            }
            rra rraVarA = a(z33Var);
            rra rraVar = this.a.getBoolean("fpr_enabled");
            if (!rraVar.b()) {
                zBooleanValue = rraVarA.b() ? ((Boolean) rraVarA.a()).booleanValue() : true;
            } else if (this.a.isLastFetchFailed()) {
                zBooleanValue = false;
            } else {
                Boolean bool = (Boolean) rraVar.a();
                if (!rraVarA.b() || rraVarA.a() != bool) {
                    this.c.g("com.google.firebase.perf.SdkEnabled", bool.booleanValue());
                }
                zBooleanValue = bool.booleanValue();
            }
            if (zBooleanValue) {
                synchronized (y33.class) {
                    y33Var = y33.E;
                    if (y33Var == null) {
                        y33Var = new y33(b);
                        y33.E = y33Var;
                    }
                }
                rra rraVarD = d(y33Var);
                rra string = this.a.getString("fpr_disabled_android_versions");
                if (string.b()) {
                    String str = (String) string.a();
                    if (!rraVarD.b() || !((String) rraVarD.a()).equals(str)) {
                        this.c.f("com.google.firebase.perf.SdkDisabledVersions", str);
                    }
                    zL = l(str);
                } else {
                    zL = rraVarD.b() ? l((String) rraVarD.a()) : l("");
                }
                if (!zL) {
                    return true;
                }
            }
        }
        return false;
    }
}
