package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class jr3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;

    public /* synthetic */ jr3(boolean z, Object obj, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        Object obj2 = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                KeyEvent keyEvent = ((od7) obj).a;
                sj5 sj5Var = (sj5) obj2;
                int i = z ? 3 : 4;
                if (dr4.O(keyEvent)) {
                    uj5 uj5Var = (uj5) sj5Var;
                    if (!uj5Var.h(i, true)) {
                        uj5Var.h(1, true);
                    }
                    return Boolean.TRUE;
                }
                if (!dr4.M(keyEvent)) {
                    return Boolean.FALSE;
                }
                uj5 uj5Var2 = (uj5) sj5Var;
                uj5Var2.h(i, true);
                uj5Var2.h(2, true);
                return Boolean.TRUE;
            case 1:
                KeyEvent keyEvent2 = ((od7) obj).a;
                sj5 sj5Var2 = (sj5) obj2;
                if (z ? us3.p(keyEvent2) : us3.q(keyEvent2)) {
                    ((uj5) sj5Var2).h(1, true);
                    return Boolean.TRUE;
                }
                if (!(z ? us3.q(keyEvent2) : us3.p(keyEvent2))) {
                    return Boolean.FALSE;
                }
                ((uj5) sj5Var2).h(2, true);
                return Boolean.TRUE;
            default:
                KeyEvent keyEvent3 = ((od7) obj).a;
                if (!z || !dr4.O(keyEvent3)) {
                    return Boolean.FALSE;
                }
                ((et5) obj2).b();
                return Boolean.TRUE;
        }
    }
}
