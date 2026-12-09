package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class bv implements vfg {
    public Context q;

    public bv(Context context, byte b) {
        switch (b) {
            case 2:
                this.q = context;
                break;
            case 3:
                ual.j0(context != null, "Context cannot be null", new Object[0]);
                this.q = context.getApplicationContext();
                break;
            default:
                this.q = context.getApplicationContext();
                break;
        }
    }

    public final wm3 a() {
        Context context = this.q;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        wm3 wm3Var = new wm3();
        wm3Var.q = oe4.a(d26.a);
        vgl vglVar = new vgl((Object) context, (byte) 14);
        wm3Var.t = vglVar;
        wm3Var.u = oe4.a(new pq6(vglVar, new tg3(vglVar, (byte) 0), (byte) 9));
        vgl vglVar2 = wm3Var.t;
        wm3Var.v = new tg3(vglVar2, (byte) 1);
        byte b = 26;
        lgc lgcVarA = oe4.a(new pq6(wm3Var.v, oe4.a(new vgl((Object) vglVar2, (byte) 10)), b));
        wm3Var.w = lgcVarA;
        hi2 hi2Var = new hi2(b);
        vgl vglVar3 = wm3Var.t;
        fsc fscVar = new fsc(vglVar3, lgcVarA, hi2Var, (byte) 3);
        lgc lgcVar = wm3Var.q;
        lgc lgcVar2 = wm3Var.u;
        wm3Var.x = oe4.a(new fsc(new bm2((Object) lgcVar, (Object) lgcVar2, (Object) fscVar, (Object) lgcVarA, (Object) lgcVarA, (byte) 7), new ty2(vglVar3, lgcVar2, lgcVarA, fscVar, lgcVar, lgcVarA, lgcVarA, (byte) 4), new gy0(lgcVar, lgcVarA, fscVar, lgcVarA, (byte) 23), (byte) 12));
        return wm3Var;
    }

    @Override // defpackage.vfg
    public final Object get() {
        Object obj = zal.i;
        v70 v70Var = new v70();
        Context context = this.q;
        v70Var.q = context;
        context.getClass();
        if (((vfg) v70Var.t) == null) {
            v70Var.t = zal.l;
        }
        boolean z = false;
        if (((vfg) v70Var.u) == null) {
            v70Var.u = d26.F(new ci1((Context) v70Var.q, z));
        }
        byte b = 3;
        if (((b0l) v70Var.v) == null) {
            v70Var.v = new b0l(v70Var, b);
        }
        if (((vfg) v70Var.w) == null) {
            Context context2 = (Context) v70Var.q;
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, new ffl(new bv(context2, (byte) 3)), new gfl());
            v70Var.w = d26.F(new wx6(arrayList));
        }
        if (((exi) v70Var.x) == null) {
            v70Var.x = new exi((Object) v70Var, (byte) 5);
        }
        return new zal((Context) v70Var.q, (vfg) v70Var.t, (vfg) v70Var.u, (b0l) v70Var.v, (vfg) v70Var.w, (exi) v70Var.x);
    }
}
