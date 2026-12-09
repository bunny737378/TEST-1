package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zu0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;

    public /* synthetic */ zu0(Object obj, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean z = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                a03 a03Var = (a03) obj2;
                a03Var.a.f(z);
                a03Var.b.i(z);
                return new bv0((xs7) obj, a03Var);
            default:
                rk6 rk6Var = (rk6) obj2;
                List list = (List) obj;
                list.getClass();
                rk6Var.C(z ? new lf6(list) : new uf6(list));
                return woi.a;
        }
    }
}
