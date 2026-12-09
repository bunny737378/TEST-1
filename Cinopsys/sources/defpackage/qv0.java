package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class qv0 extends v21 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ vv0 u;
    public final /* synthetic */ String v;
    public final /* synthetic */ v11 w;
    public final /* synthetic */ t x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv0(vv0 vv0Var, t tVar, String str, v11 v11Var, byte b) {
        super((byte) 1);
        this.t = b;
        this.u = vv0Var;
        this.x = tVar;
        this.v = str;
        this.w = v11Var;
    }

    @Override // defpackage.v21
    public final v66 a() {
        byte b = this.t;
        t tVar = this.x;
        vv0 vv0Var = this.u;
        switch (b) {
            case 0:
                tq0 tq0Var = vv0Var.d;
                k90 k90Var = vv0Var.a;
                return tq0Var.h(k90Var.m, (jq4) tVar, null, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : k90Var.n, 0, false, (480 & 512) != 0 ? null : this.v);
            default:
                tq0 tq0Var2 = vv0Var.d;
                k90 k90Var2 = vv0Var.a;
                return tq0Var2.h(k90Var2.m, (kq4) tVar, null, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : k90Var2.n, 0, false, (480 & 512) != 0 ? null : this.v);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00a2 A[SYNTHETIC] */
    @Override // defpackage.v21
    public final void b(v66 v66Var) {
        LinkedHashMap linkedHashMap;
        List<k3b> list;
        gt5 gt5Var;
        ut5 ut5Var;
        boolean z;
        LinkedHashMap linkedHashMap2;
        List<k3b> list2;
        vt5 vt5Var;
        ut5 ut5Var2;
        nw5 nw5Var;
        byte b = this.t;
        v66Var.getClass();
        switch (b) {
            case 0:
                vv0 vv0Var = this.u;
                v11 v11Var = this.w;
                synchronized (vv0Var) {
                    synchronized (vv0Var) {
                        linkedHashMap = vv0Var.g;
                    }
                    if (list != null) {
                        for (k3b k3bVar : list) {
                            gt5Var = (gt5) k3bVar.q;
                            ut5Var = (ut5) k3bVar.t;
                            try {
                                if (ul8.I(v66Var)) {
                                    gt5Var.j(pp6.d(v66Var));
                                } else {
                                    ujc ujcVarD0 = as4.d0(v66Var);
                                    ayc.w(ujcVarD0);
                                    if (v66Var.a >= 500) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    ut5Var.p(ujcVarD0, Boolean.valueOf(z));
                                }
                            } catch (JSONException e) {
                                ujc ujcVarE0 = as4.e0(e);
                                ayc.w(ujcVarE0);
                                ut5Var.p(ujcVarE0, Boolean.FALSE);
                            }
                        }
                        return;
                    }
                    return;
                }
                list = (List) linkedHashMap.remove(v11Var);
                if (list != null) {
                    while (r6.hasNext()) {
                        gt5Var = (gt5) k3bVar.q;
                        ut5Var = (ut5) k3bVar.t;
                        if (ul8.I(v66Var)) {
                            gt5Var.j(pp6.d(v66Var));
                        } else {
                            ujc ujcVarD1 = as4.d0(v66Var);
                            ayc.w(ujcVarD1);
                            if (v66Var.a >= 500) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ut5Var.p(ujcVarD1, Boolean.valueOf(z));
                        }
                    }
                    return;
                }
                return;
            default:
                vv0 vv0Var2 = this.u;
                v11 v11Var2 = this.w;
                synchronized (vv0Var2) {
                    synchronized (vv0Var2) {
                        linkedHashMap2 = vv0Var2.i;
                    }
                    if (list2 != null) {
                        for (k3b k3bVar2 : list2) {
                            vt5Var = (vt5) k3bVar2.q;
                            ut5Var2 = (ut5) k3bVar2.t;
                            if (ul8.I(v66Var)) {
                                try {
                                    vt5Var.g(v66Var.a(), s06.S(v66Var), v66Var.h);
                                } catch (JSONException e2) {
                                    nw5 nw5Var2 = nw5.SHOULD_FALLBACK_TO_CACHED_OFFERINGS;
                                    ujc ujcVarE1 = as4.e0(e2);
                                    ayc.w(ujcVarE1);
                                    ut5Var2.p(ujcVarE1, nw5Var2);
                                }
                            } else {
                                if (v66Var.a >= 500) {
                                    nw5Var = nw5.SHOULD_FALLBACK_TO_CACHED_OFFERINGS;
                                } else {
                                    nw5Var = nw5.SHOULD_NOT_FALLBACK;
                                }
                                ujc ujcVarD2 = as4.d0(v66Var);
                                ayc.w(ujcVarD2);
                                ut5Var2.p(ujcVarD2, nw5Var);
                            }
                        }
                        return;
                    }
                    return;
                }
                list2 = (List) linkedHashMap2.remove(v11Var2);
                if (list2 != null) {
                    while (r6.hasNext()) {
                        vt5Var = (vt5) k3bVar2.q;
                        ut5Var2 = (ut5) k3bVar2.t;
                        if (ul8.I(v66Var)) {
                            vt5Var.g(v66Var.a(), s06.S(v66Var), v66Var.h);
                        } else {
                            if (v66Var.a >= 500) {
                                nw5Var = nw5.SHOULD_FALLBACK_TO_CACHED_OFFERINGS;
                            } else {
                                nw5Var = nw5.SHOULD_NOT_FALLBACK;
                            }
                            ujc ujcVarD3 = as4.d0(v66Var);
                            ayc.w(ujcVarD3);
                            ut5Var2.p(ujcVarD3, nw5Var);
                        }
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x0021 A[LOOP:0: B:13:0x001b->B:15:0x0021, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x004b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0055 A[LOOP:1: B:33:0x004f->B:35:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void c(ujc ujcVar) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        LinkedHashMap linkedHashMap2;
        List list2;
        Iterator it2;
        switch (this.t) {
            case 0:
                vv0 vv0Var = this.u;
                v11 v11Var = this.w;
                synchronized (vv0Var) {
                    synchronized (vv0Var) {
                        linkedHashMap = vv0Var.g;
                    }
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            ((ut5) ((k3b) it.next()).t).p(ujcVar, Boolean.FALSE);
                        }
                        return;
                    }
                    return;
                }
                list = (List) linkedHashMap.remove(v11Var);
                if (list != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        ((ut5) ((k3b) it.next()).t).p(ujcVar, Boolean.FALSE);
                    }
                    return;
                }
                return;
            default:
                vv0 vv0Var2 = this.u;
                v11 v11Var2 = this.w;
                synchronized (vv0Var2) {
                    synchronized (vv0Var2) {
                        linkedHashMap2 = vv0Var2.i;
                    }
                    if (list2 != null) {
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((ut5) ((k3b) it2.next()).t).p(ujcVar, nw5.SHOULD_FALLBACK_TO_CACHED_OFFERINGS);
                        }
                        return;
                    }
                    return;
                }
                list2 = (List) linkedHashMap2.remove(v11Var2);
                if (list2 != null) {
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((ut5) ((k3b) it2.next()).t).p(ujcVar, nw5.SHOULD_FALLBACK_TO_CACHED_OFFERINGS);
                    }
                    return;
                }
                return;
        }
    }
}
