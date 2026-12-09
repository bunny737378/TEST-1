package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class sl0 {
    public static final al0 a;

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(Boolean.class);
        try {
            ekiVarC = r1d.c(Boolean.TYPE);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        a = new al0("CallerNamedAuthorization", new aki(kg2VarA, false, ekiVarC));
    }

    public static final boolean a(ip6 ip6Var) {
        ip6Var.getClass();
        j23 j23Var = ip6Var.f;
        al0 al0Var = a;
        Boolean bool = (Boolean) j23Var.d(al0Var);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zContainsKey = ((Map) ip6Var.c.q).containsKey("Authorization");
        j23Var.e(al0Var, Boolean.valueOf(zContainsKey));
        return zContainsKey;
    }

    public static final void b(ip6 ip6Var, String str) {
        ip6Var.getClass();
        ra6 ra6Var = ip6Var.c;
        boolean zA = a(ip6Var);
        if (str != null) {
            ra6Var.w("Authorization", "Bearer ".concat(str));
        } else {
            if (zA) {
                return;
            }
            ((Map) ra6Var.q).remove("Authorization");
        }
    }
}
