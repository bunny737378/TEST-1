package defpackage;

import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rn implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vn t;
    public final /* synthetic */ Date u;
    public final /* synthetic */ Set v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ rn(vn vnVar, Date date, Set set, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = vnVar;
        this.u = date;
        this.v = set;
        this.w = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.w;
        Set set = this.v;
        Date date = this.u;
        vn vnVar = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                vnVar.G(true, date, set);
                gt5Var.j(list);
                break;
            default:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                vnVar.G(false, date, set);
                gt5Var.j(ujcVar);
                break;
        }
        return woiVar;
    }
}
