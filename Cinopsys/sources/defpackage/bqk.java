package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bqk {
    public static final hdl a;
    public static volatile String b;
    public static final b0l c;

    static {
        aqk aqkVar = aqk.b;
        int i = rx6.u;
        ldl ldlVar = new ldl(aqkVar, true, j2d.B);
        u93 u93Var = new u93();
        u93Var.a = ldlVar;
        c = new b0l(u93Var, (byte) 4);
        a = new hdl("__phenotype_server_token", u93Var, "");
        b = null;
    }

    public static String a() {
        return (String) a.get();
    }
}
