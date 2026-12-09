package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pd implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ int v;

    public /* synthetic */ pd(List list, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = list;
        this.u = sr9Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        sr9 sr9Var = this.u;
        List list = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                rpe.a(list, sr9Var, uu5Var, nal.K(i2));
                break;
            case 1:
                rpe.a(list, sr9Var, uu5Var, nal.K(i2));
                break;
            case 2:
                wj7.o(list, sr9Var, uu5Var, nal.K(i2));
                break;
            case 3:
                aab.w(list, sr9Var, uu5Var, nal.K(i2));
                break;
            case 4:
                aab.w(list, sr9Var, uu5Var, nal.K(i2));
                break;
            case 5:
                aab.x(list, sr9Var, uu5Var, nal.K(i2));
                break;
            default:
                aab.x(list, sr9Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
