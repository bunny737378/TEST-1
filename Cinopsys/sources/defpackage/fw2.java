package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fw2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pw2 t;

    public /* synthetic */ fw2(pw2 pw2Var, byte b) {
        this.q = b;
        this.t = pw2Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        pw2 pw2Var = this.t;
        switch (b) {
            case 0:
                pw2Var.reportFullyDrawn();
                return woi.a;
            case 1:
                return new bt5(pw2Var.x, new fw2(pw2Var, (byte) 0));
            case 2:
                a84 a84Var = new a84();
                pw2Var.getNavigationEventDispatcher().b(a84Var);
                return a84Var;
            case 3:
                return new dnd(pw2Var.getApplication(), pw2Var, pw2Var.getIntent() != null ? pw2Var.getIntent().getExtras() : null);
            default:
                byte b2 = 1;
                goa goaVar = new goa(new ew2(pw2Var, (byte) 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (e77.i(Looper.myLooper(), Looper.getMainLooper())) {
                        pw2Var.q.a(new gw2(goaVar, pw2Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new xh1(pw2Var, goaVar, b2));
                    }
                }
                return goaVar;
        }
    }
}
