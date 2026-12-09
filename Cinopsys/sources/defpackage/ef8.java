package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ef8 {
    public static final vc7 b;
    public static final gf8 c;
    public final String a;

    static {
        gjb gjbVar = gjb.a;
        ze8[] ze8VarArr = (ze8[]) bn1.N(re3.b).toArray(new ze8[0]);
        ze8[] ze8VarArr2 = (ze8[]) Arrays.copyOf(ze8VarArr, ze8VarArr.length);
        nie nieVar = nie.t;
        List listE1 = ze0.e1(ze8VarArr2);
        vc7 vc7Var = new vc7();
        vc7Var.a = od1.a;
        vc7Var.b = listE1;
        synchronized (vc7Var) {
            vc7Var.a = nieVar;
        }
        b = vc7Var;
        c = new gf8(vc7Var);
    }

    public ef8(String str) {
        this.a = str;
    }

    public final void a(Exception exc) {
        leg.g0(this.a, "Sync failed with exception", exc);
    }

    public final void b(String str) {
        str.getClass();
        leg.g0(this.a, str, null);
    }

    public final void c(String str, Throwable th) {
        leg.g0(this.a, str, th);
    }

    public final void d(String str) {
        leg.X0(this.a, null, str, false);
    }

    public final void e(String str, Throwable th) {
        leg.X0(this.a, th, str, true);
    }
}
