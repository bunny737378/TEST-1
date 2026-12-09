package defpackage;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ci1 implements vfg {
    public final Context q;

    public ci1(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.q = applicationContext;
    }

    public final xg1 a(ki1 ki1Var) {
        ki1Var.getClass();
        hi2 hi2Var = new hi2((byte) 21);
        Context context = this.q;
        lo loVar = new lo(context);
        loVar.a = hi2Var;
        loVar.c = ki1Var;
        if (((ki1) loVar.c) == null) {
            ds.i("Please provide a valid listener for purchases updates.");
            return null;
        }
        if (((hi2) loVar.a) == null) {
            ds.i("Pending purchases for one-time products must be supported.");
            return null;
        }
        ((hi2) loVar.a).getClass();
        ki1 ki1Var2 = (ki1) loVar.c;
        hi2 hi2Var2 = (hi2) loVar.a;
        if (ki1Var2 == null) {
            return loVar.a() ? new uwk(hi2Var2, context, loVar) : new xg1(hi2Var2, context, loVar);
        }
        ki1 ki1Var3 = (ki1) loVar.c;
        return loVar.a() ? new uwk(hi2Var2, context, ki1Var3, loVar) : new xg1(hi2Var2, context, ki1Var3, loVar);
    }

    @Override // defpackage.vfg
    public final Object get() {
        Object obj = zal.i;
        return new hcl(new y9l(this.q, o9l.a, e50.a, a36.c));
    }

    public /* synthetic */ ci1(Context context, boolean z) {
        this.q = context;
    }

    public ci1(Application application) {
        this.q = application.getApplicationContext();
    }
}
