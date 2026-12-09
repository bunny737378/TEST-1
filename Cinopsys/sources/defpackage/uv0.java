package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class uv0 extends v21 {
    public final /* synthetic */ byte t = 1;
    public final /* synthetic */ String u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Map x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public uv0(vv0 vv0Var, LinkedHashMap linkedHashMap, List list, LinkedHashMap linkedHashMap2, String str, List list2) {
        super((byte) 1);
        this.v = vv0Var;
        this.w = linkedHashMap;
        this.y = list;
        this.x = linkedHashMap2;
        this.u = str;
        this.z = list2;
    }

    @Override // defpackage.v21
    public final v66 a() {
        byte b = this.t;
        Object obj = this.w;
        Object obj2 = this.v;
        switch (b) {
            case 0:
                vv0 vv0Var = (vv0) obj2;
                tq0 tq0Var = vv0Var.d;
                k90 k90Var = vv0Var.a;
                return tq0Var.h(k90Var.m, lq4.y, (LinkedHashMap) obj, (List) this.y, jk8.W((Map) vv0Var.e.w, (LinkedHashMap) this.x), false, (480 & 64) != 0 ? mp4.q : k90Var.n, 0, false, (480 & 512) != 0 ? null : this.u);
            default:
                gy0 gy0Var = (gy0) obj2;
                tq0 tq0Var2 = (tq0) gy0Var.v;
                k90 k90Var2 = (k90) gy0Var.u;
                return tq0Var2.h(k90Var2.m, (t) obj, this.x, null, (Map) gy0Var.w, false, (480 & 64) != 0 ? mp4.q : k90Var2.n, 0, false, (480 & 512) != 0 ? null : this.u);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:21:0x0056, B:23:0x005c, B:24:0x0064, B:26:0x0071, B:31:0x007f, B:27:0x0074, B:29:0x007a, B:30:0x007d), top: B:43:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:21:0x0056, B:23:0x005c, B:24:0x0064, B:26:0x0071, B:31:0x007f, B:27:0x0074, B:29:0x007a, B:30:0x007d), top: B:43:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:21:0x0056, B:23:0x005c, B:24:0x0064, B:26:0x0071, B:31:0x007f, B:27:0x0074, B:29:0x007a, B:30:0x007d), top: B:43:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:21:0x0056, B:23:0x005c, B:24:0x0064, B:26:0x0071, B:31:0x007f, B:27:0x0074, B:29:0x007a, B:30:0x007d), top: B:43:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x005c A[SYNTHETIC] */
    @Override // defpackage.v21
    public final void b(v66 v66Var) {
        LinkedHashMap linkedHashMap;
        List<k3b> list;
        gt5 gt5Var;
        vt5 vt5Var;
        ujc ujcVarD0;
        fob fobVar;
        byte b = this.t;
        ujc ujcVarD1 = null;
        v66Var.getClass();
        switch (b) {
            case 0:
                vv0 vv0Var = (vv0) this.v;
                List list2 = (List) this.z;
                synchronized (vv0Var) {
                    synchronized (vv0Var) {
                        linkedHashMap = vv0Var.h;
                    }
                    if (list != null) {
                        for (k3b k3bVar : list) {
                            gt5Var = (gt5) k3bVar.q;
                            vt5Var = (vt5) k3bVar.t;
                            try {
                                if (ul8.I(v66Var)) {
                                    gt5Var.j(dbb.u(v66Var));
                                } else {
                                    ujcVarD0 = as4.d0(v66Var);
                                    ayc.w(ujcVarD0);
                                    if (v66Var.a >= 500) {
                                        fobVar = fob.SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME;
                                    } else if (ujcVarD0.q == wjc.UnsupportedError) {
                                        fobVar = fob.SHOULD_NOT_CONSUME;
                                    } else {
                                        fobVar = fob.SHOULD_BE_MARKED_SYNCED;
                                    }
                                    vt5Var.g(ujcVarD0, fobVar, v66Var.a());
                                }
                            } catch (JSONException e) {
                                ujc ujcVarE0 = as4.e0(e);
                                ayc.w(ujcVarE0);
                                vt5Var.g(ujcVarE0, fob.SHOULD_NOT_CONSUME, null);
                            }
                        }
                        return;
                    }
                    return;
                }
                list = (List) linkedHashMap.remove(list2);
                if (list != null) {
                    while (r5.hasNext()) {
                        gt5Var = (gt5) k3bVar.q;
                        vt5Var = (vt5) k3bVar.t;
                        if (ul8.I(v66Var)) {
                            gt5Var.j(dbb.u(v66Var));
                        } else {
                            ujcVarD0 = as4.d0(v66Var);
                            ayc.w(ujcVarD0);
                            if (v66Var.a >= 500) {
                                fobVar = fob.SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME;
                            } else if (ujcVarD0.q == wjc.UnsupportedError) {
                                fobVar = fob.SHOULD_NOT_CONSUME;
                            } else {
                                fobVar = fob.SHOULD_BE_MARKED_SYNCED;
                            }
                            vt5Var.g(ujcVarD0, fobVar, v66Var.a());
                        }
                    }
                    return;
                }
                return;
            default:
                if (!ul8.I(v66Var)) {
                    ujcVarD1 = as4.d0(v66Var);
                    ayc.w(ujcVarD1);
                }
                ((vt5) this.z).g(ujcVarD1, Integer.valueOf(v66Var.a), v66Var.a());
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x002d A[LOOP:0: B:15:0x0027->B:17:0x002d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void c(ujc ujcVar) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        switch (this.t) {
            case 0:
                vv0 vv0Var = (vv0) this.v;
                List list2 = (List) this.z;
                synchronized (vv0Var) {
                    synchronized (vv0Var) {
                        linkedHashMap = vv0Var.h;
                    }
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            ((vt5) ((k3b) it.next()).t).g(ujcVar, fob.SHOULD_NOT_CONSUME, null);
                        }
                        return;
                    }
                    return;
                }
                list = (List) linkedHashMap.remove(list2);
                if (list != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        ((vt5) ((k3b) it.next()).t).g(ujcVar, fob.SHOULD_NOT_CONSUME, null);
                    }
                    return;
                }
                return;
            default:
                ((gt5) this.y).j(ujcVar);
                return;
        }
    }

    public uv0(gy0 gy0Var, t tVar, Map map, String str, gt5 gt5Var, vt5 vt5Var) {
        super((byte) 1);
        this.v = gy0Var;
        this.w = tVar;
        this.x = map;
        this.u = str;
        this.y = gt5Var;
        this.z = vt5Var;
    }
}
