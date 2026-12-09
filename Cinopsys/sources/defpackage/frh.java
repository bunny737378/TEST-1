package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class frh {
    public final Context a;
    public final u53 b;
    public final dg1 c;
    public final paa d;
    public final u53 e;

    public frh(Context context, pck pckVar) {
        paa paaVarA;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        dg1 dg1Var = new dg1(applicationContext, pckVar, (byte) 0);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        dg1 dg1Var2 = new dg1(applicationContext2, pckVar, (byte) 1);
        if (Build.VERSION.SDK_INT < 28) {
            Context applicationContext3 = context.getApplicationContext();
            applicationContext3.getClass();
            paaVarA = oaa.a(applicationContext3, pckVar);
        } else {
            paaVarA = null;
        }
        Context applicationContext4 = context.getApplicationContext();
        applicationContext4.getClass();
        dg1 dg1Var3 = new dg1(applicationContext4, pckVar, (byte) 2);
        this.a = context;
        this.b = dg1Var;
        this.c = dg1Var2;
        this.d = paaVarA;
        this.e = dg1Var3;
    }
}
