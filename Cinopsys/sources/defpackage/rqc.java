package defpackage;

import android.content.Context;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class rqc {
    public final f33 a;
    public final double b;
    public final double c;
    public final pqc d;
    public final pqc e;

    public rqc(Context context, jqc jqcVar) {
        boolean z = false;
        hi2 hi2Var = new hi2((byte) 0);
        double dNextDouble = new Random().nextDouble();
        double dNextDouble2 = new Random().nextDouble();
        f33 f33VarE = f33.e();
        this.d = null;
        this.e = null;
        if (!(0.0d <= dNextDouble && dNextDouble < 1.0d)) {
            ds.i("Sampling bucket ID should be in range [0.0, 1.0).");
            throw null;
        }
        if (0.0d <= dNextDouble2 && dNextDouble2 < 1.0d) {
            z = true;
        }
        if (!z) {
            ds.i("Fragment sampling bucket ID should be in range [0.0, 1.0).");
            throw null;
        }
        this.b = dNextDouble;
        this.c = dNextDouble2;
        this.a = f33VarE;
        this.d = new pqc(jqcVar, hi2Var, f33VarE, "Trace");
        this.e = new pqc(jqcVar, hi2Var, f33VarE, "Network");
        e9e.u(context);
    }

    public static boolean a(i67 i67Var) {
        return i67Var.size() > 0 && ((rbb) i67Var.get(0)).t() > 0 && ((rbb) i67Var.get(0)).s() == nbe.u;
    }
}
