package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ti6 implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ti6(int i, String str, String str2, String str3, String str4, String str5) {
        this.u = str;
        this.v = str2;
        this.w = str3;
        this.x = str4;
        this.y = str5;
        this.t = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = 0;
        int i = this.t;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                List list = (List) obj6;
                gt5 gt5Var = (gt5) obj3;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(list.size(), new gl5(new se2((gt5) obj4, (byte) 3), list, (byte) 6), new nj6(new yb(i, gt5Var), list, b2), new gl5(list, gt5Var, (byte) 7), new cz2(-1942245546, true, new zt0(list, obj2, (Object) gt5Var, (byte) 2)));
                if (((a3b) obj5).c) {
                    nk7.s0(nk7Var, null, new ss(i, (byte) 21), zsk.c, 5);
                }
                break;
            default:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d((String) obj6, "id", false);
                kadVar.d((String) obj5, "list_id", false);
                kadVar.d((String) obj4, "type", false);
                kadVar.d((String) obj3, "sort_by", false);
                kadVar.d((String) obj2, "sort_how", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, 100), "limit", false);
                kadVar.e("full,images", "extended", false);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ti6(List list, a3b a3bVar, gt5 gt5Var, gt5 gt5Var2, int i, cz2 cz2Var) {
        this.u = list;
        this.v = a3bVar;
        this.w = gt5Var;
        this.x = gt5Var2;
        this.t = i;
        this.y = cz2Var;
    }
}
