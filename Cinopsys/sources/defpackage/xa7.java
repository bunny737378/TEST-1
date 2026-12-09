package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class xa7 {
    public static final f17 a = bn1.b(ocg.a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final zb7 a(Number number) {
        return new jb7(number, false, null);
    }

    public static final zb7 b(String str) {
        return str == null ? mb7.INSTANCE : new jb7(str, true, null);
    }

    public static final void c(wa7 wa7Var, String str) {
        throw new IllegalArgumentException("Element " + r1d.a(wa7Var.getClass()) + " is not a " + str);
    }

    public static final Boolean d(zb7 zb7Var) {
        String strD = zb7Var.d();
        String[] strArr = ncg.a;
        strD.getClass();
        if (strD.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strD.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final String e(zb7 zb7Var) {
        zb7Var.getClass();
        if (zb7Var instanceof mb7) {
            return null;
        }
        return zb7Var.d();
    }

    public static final Integer f(zb7 zb7Var) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(i(zb7Var));
        } catch (ua7 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final pb7 g(wa7 wa7Var) {
        wa7Var.getClass();
        pb7 pb7Var = wa7Var instanceof pb7 ? (pb7) wa7Var : null;
        if (pb7Var != null) {
            return pb7Var;
        }
        c(wa7Var, "JsonObject");
        throw null;
    }

    public static final zb7 h(wa7 wa7Var) {
        wa7Var.getClass();
        zb7 zb7Var = wa7Var instanceof zb7 ? (zb7) wa7Var : null;
        if (zb7Var != null) {
            return zb7Var;
        }
        c(wa7Var, "JsonPrimitive");
        throw null;
    }

    public static final long i(zb7 zb7Var) {
        mcg mcgVarD = dtk.d(ha7.d, zb7Var.d());
        String str = mcgVarD.y;
        long jM = mcgVarD.m();
        if (mcgVarD.h() == 10) {
            return jM;
        }
        int i = mcgVarD.t;
        int i2 = i > 0 ? i - 1 : i;
        b2.t(mcgVarD, lra.p("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
