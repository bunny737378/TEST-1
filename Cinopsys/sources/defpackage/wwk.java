package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class wwk {
    public static final /* synthetic */ int a = 0;

    static {
        int i = ywk.r;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + qqh.D(exc.getMessage());
            int i = nuk.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static y5l b(int i, int i2, ih1 ih1Var, String str, w6l w6lVar) {
        try {
            e6l e6lVarR = l6l.r();
            e6lVarR.e(ih1Var.a);
            String str2 = ih1Var.c;
            e6lVarR.b();
            l6l.t((l6l) e6lVarR.t, str2);
            int i3 = ih1Var.b;
            if (i3 != 0) {
                e6lVarR.b();
                l6l.v((l6l) e6lVarR.t, i3);
            }
            if (i != 0) {
                e6lVarR.d(i);
            }
            if (str != null) {
                e6lVarR.b();
                l6l.s((l6l) e6lVarR.t, str);
            }
            v5l v5lVarT = y5l.t();
            v5lVarT.d(e6lVarR);
            v5lVarT.f(i2);
            if (!w6lVar.equals(w6l.t)) {
                v5lVarT.b();
                y5l.w((y5l) v5lVarT.t, w6lVar);
            }
            return (y5l) v5lVarT.a();
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static d6l c(int i, w6l w6lVar) {
        try {
            b6l b6lVarR = d6l.r();
            b6lVarR.g(i);
            if (!w6lVar.equals(w6l.t)) {
                b6lVarR.d(w6lVar);
            }
            return (d6l) b6lVarR.a();
        } catch (Exception e) {
            nuk.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
