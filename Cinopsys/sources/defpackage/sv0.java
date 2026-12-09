package defpackage;

import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sv0 extends v21 {
    public final /* synthetic */ vv0 t;
    public final /* synthetic */ URL u;
    public final /* synthetic */ mq4 v;
    public final /* synthetic */ zi8 w;
    public final /* synthetic */ Map x;
    public final /* synthetic */ String y;
    public final /* synthetic */ v11 z;

    public sv0(vv0 vv0Var, URL url, mq4 mq4Var, zi8 zi8Var, Map map, String str, v11 v11Var) {
        super((byte) 1);
        this.t = vv0Var;
        this.u = url;
        this.v = mq4Var;
        this.w = zi8Var;
        this.x = map;
        this.y = str;
        this.z = v11Var;
    }

    @Override // defpackage.v21
    public final v66 a() {
        return this.t.d.h(this.u, this.v, this.w, null, this.x, false, (480 & 64) != 0 ? mp4.q : null, 0, false, (480 & 512) != 0 ? null : this.y);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0035 A[SYNTHETIC] */
    @Override // defpackage.v21
    public final void b(v66 v66Var) {
        LinkedHashMap linkedHashMap;
        List<k3b> list;
        vt5 vt5Var;
        ut5 ut5Var;
        boolean zI;
        int i;
        u66 u66Var;
        v66Var.getClass();
        vv0 vv0Var = this.t;
        v11 v11Var = this.z;
        synchronized (vv0Var) {
            synchronized (vv0Var) {
                linkedHashMap = vv0Var.o;
            }
            if (list != null) {
                for (k3b k3bVar : list) {
                    vt5Var = (vt5) k3bVar.q;
                    ut5Var = (ut5) k3bVar.t;
                    zI = ul8.I(v66Var);
                    i = v66Var.a;
                    if (zI) {
                        ow5 ow5Var = ((200 <= i || i >= 400) && i < 500) ? ow5.SHOULD_NOT_TRY_FALLBACK : ow5.SHOULD_RETRY;
                        ujc ujcVarD0 = as4.d0(v66Var);
                        ayc.w(ujcVarD0);
                        ut5Var.p(ujcVarD0, ow5Var);
                    } else if (i == 204) {
                        vt5Var.g(null, v66Var.d, v66Var.e);
                    } else {
                        u66Var = v66Var.b;
                        if (u66Var instanceof s66) {
                            try {
                                vt5Var.g(p7b.d0(((s66) u66Var).a), v66Var.d, v66Var.e);
                            } catch (rpc e) {
                                ujc ujcVarE0 = as4.e0(e);
                                ayc.w(ujcVarE0);
                                ut5Var.p(ujcVarE0, ow5.SHOULD_RETRY);
                            }
                        } else {
                            ujc ujcVar = new ujc(wjc.UnknownError, "Expected an RC Container Format payload for remote config.");
                            ayc.w(ujcVar);
                            ut5Var.p(ujcVar, ow5.SHOULD_RETRY);
                        }
                    }
                }
            }
        }
        list = (List) linkedHashMap.remove(v11Var);
        if (list != null) {
            while (r5.hasNext()) {
                vt5Var = (vt5) k3bVar.q;
                ut5Var = (ut5) k3bVar.t;
                zI = ul8.I(v66Var);
                i = v66Var.a;
                if (zI) {
                    if (200 <= i) {
                    }
                    ujc ujcVarD1 = as4.d0(v66Var);
                    ayc.w(ujcVarD1);
                    ut5Var.p(ujcVarD1, ow5Var);
                } else if (i == 204) {
                    vt5Var.g(null, v66Var.d, v66Var.e);
                } else {
                    u66Var = v66Var.b;
                    if (u66Var instanceof s66) {
                        ujc ujcVar2 = new ujc(wjc.UnknownError, "Expected an RC Container Format payload for remote config.");
                        ayc.w(ujcVar2);
                        ut5Var.p(ujcVar2, ow5.SHOULD_RETRY);
                    } else {
                        vt5Var.g(p7b.d0(((s66) u66Var).a), v66Var.d, v66Var.e);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    /* JADX WARN: Code duplicated, block: B:13:0x001c A[LOOP:0: B:11:0x0016->B:13:0x001c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:14:0x002c A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void c(ujc ujcVar) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        vv0 vv0Var = this.t;
        v11 v11Var = this.z;
        synchronized (vv0Var) {
            synchronized (vv0Var) {
                linkedHashMap = vv0Var.o;
            }
            if (list != null) {
                it = list.iterator();
                while (it.hasNext()) {
                    ((ut5) ((k3b) it.next()).t).p(ujcVar, ow5.SHOULD_RETRY);
                }
            }
        }
        list = (List) linkedHashMap.remove(v11Var);
        if (list != null) {
            it = list.iterator();
            while (it.hasNext()) {
                ((ut5) ((k3b) it.next()).t).p(ujcVar, ow5.SHOULD_RETRY);
            }
        }
    }
}
