package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class eo6 {
    public static final /* synthetic */ int a = 0;

    static {
        xt1 xt1Var = xt1.v;
        pp6.m("\"\\");
        pp6.m("\t ,=");
    }

    public static final boolean a(obd obdVar) {
        if (e77.i(obdVar.q.b, "HEAD")) {
            return false;
        }
        int i = obdVar.v;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || ohk.e(obdVar) != -1) {
            return true;
        }
        String strB = obdVar.x.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        return "chunked".equalsIgnoreCase(strB);
    }
}
