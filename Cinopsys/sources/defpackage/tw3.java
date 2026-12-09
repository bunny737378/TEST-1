package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class tw3 {
    public static final kz3 a;

    static {
        String property;
        kz3 kz3Var;
        int i = tvg.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            ay3 ay3Var = xc4.a;
            e76 e76Var = ji8.a;
            e76 e76Var2 = e76Var.x;
            kz3Var = e76Var;
            if (e76Var == null) {
                kz3Var = sw3.C;
            }
        } else {
            kz3Var = sw3.C;
        }
        a = kz3Var;
    }
}
