package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k12 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ k12(List list, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        byte b2 = 25;
        byte b3 = 0;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        gt5 gt5Var2 = this.u;
        List<bh3> list = this.t;
        byte b4 = 1;
        switch (b) {
            case 0:
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                for (bh3 bh3Var : list) {
                    String str = bh3Var.c;
                    nk7.s0(nk7Var, bjb.p("header_", str != null ? "crew_".concat(str) : bh3Var.a.name()), new a12(b2), new cz2(674445846, true, new t6((Object) bh3Var, (byte) 4)), 4);
                    v2 v2Var = bh3Var.b;
                    nk7Var.t0(v2Var.b(), new g6(new j0(bh3Var, (byte) 15), v2Var, (byte) 12), null, new zb(v2Var, (byte) 3), new cz2(-1117249557, true, new zt0((List) v2Var, gt5Var2, (Object) gt5Var, (byte) 1)));
                }
                break;
            case 1:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k3b k3bVar = (k3b) it.next();
                    int iIntValue = ((Number) k3bVar.q).intValue();
                    List list2 = (List) k3bVar.t;
                    if (!list2.isEmpty()) {
                        mn7.t0(mn7Var, bjb.C(iIntValue, "header_"), new cz2(-1076941921, true, new vt0(iIntValue, b4)), 2);
                        mn7Var.u0(list2.size(), new gl5(new et6((byte) 25), list2, (byte) 10), new h6(list2, (byte) 21), new cz2(802480018, true, new lr7(list2, gt5Var2, gt5Var, b3)));
                    }
                }
                break;
            case 2:
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (hashSet.add(((lf9) obj2).a.a)) {
                        arrayList.add(obj2);
                    }
                }
                mn7Var2.u0(arrayList.size(), new gl5(new md9((byte) 17), arrayList, (byte) 19), new vw(arrayList, (byte) 3), new cz2(802480018, true, new mz9(arrayList, gt5Var2, gt5Var, b3)));
                break;
            default:
                mn7 mn7Var3 = (mn7) obj;
                mn7Var3.getClass();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (hashSet2.add(((lf9) obj3).a.a)) {
                        arrayList2.add(obj3);
                    }
                }
                mn7Var3.u0(arrayList2.size(), new pyd(new rne((byte) 8), arrayList2, (byte) 8), new vw(arrayList2, (byte) 7), new cz2(802480018, true, new mz9(arrayList2, gt5Var2, gt5Var, b4)));
                break;
        }
        return woiVar;
    }
}
