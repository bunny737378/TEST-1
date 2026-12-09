package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class z26 extends nd1 implements f50 {
    public final Set Q;

    public z26(Context context, Looper looper, int i, bm2 bm2Var, f36 f36Var, g36 g36Var) {
        super(context, looper, bdl.a(context), d36.d, i, new mxi(f36Var, (byte) 1), new exi((Object) g36Var, (byte) 2), (String) bm2Var.w);
        Set set = (Set) bm2Var.u;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                ds.r("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.Q = set;
    }

    @Override // defpackage.f50
    public final Set a() {
        return l() ? this.Q : Collections.EMPTY_SET;
    }

    @Override // defpackage.nd1
    public final Account q() {
        return null;
    }

    @Override // defpackage.nd1
    public final Set t() {
        return this.Q;
    }
}
