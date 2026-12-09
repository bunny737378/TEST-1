package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bu8 {
    public static final hb7 a = dtk.b(new il8(4));

    public static final String a(hu8 hu8Var) {
        Integer num;
        zs8 zs8Var = hu8Var.c;
        if (zs8Var != null && (num = zs8Var.b) != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return String.valueOf(num.intValue());
            }
        }
        return null;
    }

    public static final boolean b(pbd pbdVar) {
        Object acdVar;
        try {
            hb7 hb7Var = a;
            id7 id7VarSerializer = eu8.Companion.serializer();
            v1 v1Var = pbdVar.e;
            String str = v1Var != null ? v1Var.q : null;
            if (str == null) {
                str = "";
            }
            acdVar = Boolean.valueOf(e77.i(((eu8) hb7Var.b(id7VarSerializer, str)).c, Boolean.TRUE));
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Object obj = Boolean.FALSE;
        if (acdVar instanceof acd) {
            acdVar = obj;
        }
        return ((Boolean) acdVar).booleanValue();
    }

    public static final boolean d(hu8 hu8Var) {
        return e77.i(hu8Var.d, "removed");
    }

    public static final String e(hu8 hu8Var) {
        Integer num;
        zs8 zs8Var = hu8Var.c;
        if (zs8Var != null && (num = zs8Var.b) != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return String.valueOf(num.intValue());
            }
        }
        return null;
    }

    public static final Double f(hu8 hu8Var) {
        Double d = hu8Var.l;
        if (d != null) {
            return d;
        }
        Integer num = hu8Var.k;
        if (num != null) {
            return Double.valueOf(num.intValue());
        }
        return null;
    }
}
