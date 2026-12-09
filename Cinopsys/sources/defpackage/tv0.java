package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class tv0 extends v21 {
    public final /* synthetic */ vv0 t;
    public final /* synthetic */ Map u;
    public final /* synthetic */ ArrayList v;

    public tv0(vv0 vv0Var, Map map, ArrayList arrayList) {
        super((byte) 1);
        this.t = vv0Var;
        this.u = map;
        this.v = arrayList;
    }

    @Override // defpackage.v21
    public final v66 a() {
        vv0 vv0Var = this.t;
        return vv0Var.d.h(k90.q, pq4.x, this.u, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : vv0Var.a.n, 0, false, (480 & 512) != 0 ? null : null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0033 A[SYNTHETIC] */
    @Override // defpackage.v21
    public final void b(v66 v66Var) {
        LinkedHashMap linkedHashMap;
        List<k3b> list;
        gt5 gt5Var;
        ut5 ut5Var;
        boolean z;
        v66Var.getClass();
        vv0 vv0Var = this.t;
        ArrayList arrayList = this.v;
        synchronized (vv0Var) {
            synchronized (vv0Var) {
                linkedHashMap = vv0Var.k;
            }
            if (list != null) {
                for (k3b k3bVar : list) {
                    gt5Var = (gt5) k3bVar.q;
                    ut5Var = (ut5) k3bVar.t;
                    if (ul8.I(v66Var)) {
                        gt5Var.j(v66Var.a());
                    } else {
                        ujc ujcVarD0 = as4.d0(v66Var);
                        if (v66Var.a < 500 || ujcVarD0.q == wjc.NetworkError) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ut5Var.p(ujcVarD0, Boolean.valueOf(z));
                    }
                }
            }
        }
        list = (List) linkedHashMap.remove(arrayList);
        if (list != null) {
            while (r4.hasNext()) {
                gt5Var = (gt5) k3bVar.q;
                ut5Var = (ut5) k3bVar.t;
                if (ul8.I(v66Var)) {
                    gt5Var.j(v66Var.a());
                } else {
                    ujc ujcVarD1 = as4.d0(v66Var);
                    if (v66Var.a < 500) {
                        z = true;
                    } else {
                        z = true;
                    }
                    ut5Var.p(ujcVarD1, Boolean.valueOf(z));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void c(ujc ujcVar) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        boolean z;
        vv0 vv0Var = this.t;
        ArrayList arrayList = this.v;
        synchronized (vv0Var) {
            synchronized (vv0Var) {
                linkedHashMap = vv0Var.k;
            }
            if (list != null) {
                it = list.iterator();
                while (it.hasNext()) {
                    ut5 ut5Var = (ut5) ((k3b) it.next()).t;
                    if (ujcVar.q == wjc.NetworkError) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ut5Var.p(ujcVar, Boolean.valueOf(z));
                }
            }
        }
        list = (List) linkedHashMap.remove(arrayList);
        if (list != null) {
            it = list.iterator();
            while (it.hasNext()) {
                ut5 ut5Var2 = (ut5) ((k3b) it.next()).t;
                if (ujcVar.q == wjc.NetworkError) {
                    z = true;
                } else {
                    z = false;
                }
                ut5Var2.p(ujcVar, Boolean.valueOf(z));
            }
        }
    }
}
