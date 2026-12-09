package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class td implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ sr9 u;

    public /* synthetic */ td(List list, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = list;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.u;
        List list = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                rpe.v(list, sr9Var, uu5Var, nal.K(1));
                break;
            default:
                hw7.e(list, sr9Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
