package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class z1f extends z26 {
    public final boolean R;
    public final bm2 S;
    public final Bundle T;
    public final Integer U;

    public z1f(Context context, Looper looper, bm2 bm2Var, Bundle bundle, f36 f36Var, g36 g36Var) {
        super(context, looper, 44, bm2Var, f36Var, g36Var);
        this.R = true;
        this.S = bm2Var;
        this.T = bundle;
        this.U = (Integer) bm2Var.x;
    }

    @Override // defpackage.nd1, defpackage.f50
    public final boolean l() {
        return this.R;
    }

    @Override // defpackage.nd1
    public final Bundle s() {
        bm2 bm2Var = this.S;
        boolean zEquals = this.u.getPackageName().equals((String) bm2Var.v);
        Bundle bundle = this.T;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) bm2Var.v);
        }
        return bundle;
    }
}
