package defpackage;

import java.io.Serializable;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class pv0 extends v21 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ vv0 u;
    public final /* synthetic */ Serializable v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv0(vv0 vv0Var, qq4 qq4Var, String str, String str2) {
        super((byte) 1);
        this.t = (byte) 2;
        this.u = vv0Var;
        this.x = qq4Var;
        this.v = str;
        this.w = str2;
    }

    @Override // defpackage.v21
    public final v66 a() {
        byte b = this.t;
        Object obj = this.w;
        Serializable serializable = this.v;
        vv0 vv0Var = this.u;
        switch (b) {
            case 0:
                String str = (String) serializable;
                Map mapS = jk8.S(new k3b("app_user_id", str), new k3b("new_app_user_id", (String) obj));
                tq0 tq0Var = vv0Var.d;
                k90 k90Var = vv0Var.a;
                return tq0Var.h(k90Var.m, new hq4(str), mapS, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : k90Var.n, 0, false, (480 & 512) != 0 ? null : str);
            case 1:
                return vv0Var.d.h((URL) serializable, (nq4) obj, null, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : null, 0, false, (480 & 512) != 0 ? null : null);
            case 2:
                tq0 tq0Var2 = vv0Var.d;
                k90 k90Var2 = vv0Var.a;
                return tq0Var2.h(k90Var2.m, (qq4) this.x, null, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : k90Var2.n, 0, false, (480 & 512) != 0 ? null : (String) serializable);
            default:
                return vv0Var.d.h((URL) serializable, pq4.y, (LinkedHashMap) obj, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : vv0Var.a.n, 0, false, (480 & 512) != 0 ? null : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0179 A[LOOP:3: B:102:0x0173->B:104:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:130:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x014d A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void b(v66 v66Var) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        LinkedHashMap linkedHashMap2;
        List<k3b> list2;
        ut5 ut5Var;
        gt5 gt5Var;
        LinkedHashMap linkedHashMap3;
        List<k3b> list3;
        gt5 gt5Var2;
        gt5 gt5Var3;
        LinkedHashMap linkedHashMap4;
        List<k3b> list4;
        et5 et5Var;
        ut5 ut5Var2;
        int i;
        boolean z;
        byte b = this.t;
        v66Var.getClass();
        switch (b) {
            case 0:
                if (!ul8.I(v66Var)) {
                    ujc ujcVarD0 = as4.d0(v66Var);
                    ayc.w(ujcVarD0);
                    c(ujcVarD0);
                    return;
                }
                vv0 vv0Var = this.u;
                List list5 = (List) this.x;
                synchronized (vv0Var) {
                    synchronized (vv0Var) {
                        linkedHashMap = vv0Var.j;
                    }
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            ((et5) ((k3b) it.next()).q).b();
                        }
                        return;
                    }
                    return;
                }
                list = (List) linkedHashMap.remove(list5);
                if (list != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        ((et5) ((k3b) it.next()).q).b();
                    }
                    return;
                }
                return;
            case 1:
                vv0 vv0Var2 = this.u;
                v11 v11Var = (v11) this.x;
                synchronized (vv0Var2) {
                    synchronized (vv0Var2) {
                        linkedHashMap2 = vv0Var2.p;
                    }
                    if (list2 != null) {
                        for (k3b k3bVar : list2) {
                            ut5Var = (ut5) k3bVar.q;
                            gt5Var = (gt5) k3bVar.t;
                            if (ul8.I(v66Var)) {
                                try {
                                    o4d o4dVar = r4d.Companion;
                                    byte[] bArrV0 = edg.v0(v66Var.h);
                                    o4dVar.getClass();
                                    ut5Var.p((r4d) dc7.a.b(o4dVar.serializer(), edg.t0(bArrV0)), v66Var.e);
                                } catch (o9e e) {
                                    ujc ujcVarE0 = as4.e0(e);
                                    ayc.w(ujcVarE0);
                                    gt5Var.j(ujcVarE0);
                                }
                            } else {
                                ujc ujcVarD1 = as4.d0(v66Var);
                                ayc.w(ujcVarD1);
                                gt5Var.j(ujcVarD1);
                            }
                        }
                        return;
                    }
                    return;
                }
                list2 = (List) linkedHashMap2.remove(v11Var);
                if (list2 != null) {
                    while (r5.hasNext()) {
                        ut5Var = (ut5) k3bVar.q;
                        gt5Var = (gt5) k3bVar.t;
                        if (ul8.I(v66Var)) {
                            o4d o4dVar2 = r4d.Companion;
                            byte[] bArrV1 = edg.v0(v66Var.h);
                            o4dVar2.getClass();
                            ut5Var.p((r4d) dc7.a.b(o4dVar2.serializer(), edg.t0(bArrV1)), v66Var.e);
                        } else {
                            ujc ujcVarD2 = as4.d0(v66Var);
                            ayc.w(ujcVarD2);
                            gt5Var.j(ujcVarD2);
                        }
                    }
                    return;
                }
                return;
            case 2:
                vv0 vv0Var3 = this.u;
                String str = (String) this.w;
                synchronized (vv0Var3) {
                    synchronized (vv0Var3) {
                        linkedHashMap3 = vv0Var3.n;
                    }
                    if (list3 != null) {
                        for (k3b k3bVar2 : list3) {
                            gt5Var2 = (gt5) k3bVar2.q;
                            gt5Var3 = (gt5) k3bVar2.t;
                            if (ul8.I(v66Var)) {
                                try {
                                    hb7 hb7Var = vv0.q;
                                    String str2 = v66Var.h;
                                    hb7Var.getClass();
                                    gt5Var2.j((w8j) hb7Var.b(w8j.Companion.serializer(), str2));
                                } catch (o9e e2) {
                                    ujc ujcVarE1 = as4.e0(e2);
                                    ayc.w(ujcVarE1);
                                    gt5Var3.j(ujcVarE1);
                                } catch (IllegalArgumentException e3) {
                                    ujc ujcVarE2 = as4.e0(e3);
                                    ayc.w(ujcVarE2);
                                    gt5Var3.j(ujcVarE2);
                                }
                            } else {
                                ujc ujcVarD3 = as4.d0(v66Var);
                                ayc.w(ujcVarD3);
                                gt5Var3.j(ujcVarD3);
                            }
                        }
                        return;
                    }
                    return;
                }
                list3 = (List) linkedHashMap3.remove(str);
                if (list3 != null) {
                    while (r5.hasNext()) {
                        gt5Var2 = (gt5) k3bVar2.q;
                        gt5Var3 = (gt5) k3bVar2.t;
                        if (ul8.I(v66Var)) {
                            hb7 hb7Var2 = vv0.q;
                            String str3 = v66Var.h;
                            hb7Var2.getClass();
                            gt5Var2.j((w8j) hb7Var2.b(w8j.Companion.serializer(), str3));
                        } else {
                            ujc ujcVarD4 = as4.d0(v66Var);
                            ayc.w(ujcVarD4);
                            gt5Var3.j(ujcVarD4);
                        }
                    }
                    return;
                }
                return;
            default:
                vv0 vv0Var4 = this.u;
                yz4 yz4Var = (yz4) this.x;
                synchronized (vv0Var4) {
                    synchronized (vv0Var4) {
                        linkedHashMap4 = vv0Var4.l;
                    }
                    if (list4 != null) {
                        for (k3b k3bVar3 : list4) {
                            et5Var = (et5) k3bVar3.q;
                            ut5Var2 = (ut5) k3bVar3.t;
                            if (ul8.I(v66Var)) {
                                et5Var.b();
                            } else {
                                ujc ujcVarD5 = as4.d0(v66Var);
                                i = v66Var.a;
                                if (200 <= i || (i >= 400 && (i >= 500 || i == 404))) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                ut5Var2.p(ujcVarD5, Boolean.valueOf(z));
                            }
                        }
                        return;
                    }
                    return;
                }
                list4 = (List) linkedHashMap4.remove(yz4Var.a());
                if (list4 != null) {
                    while (r5.hasNext()) {
                        et5Var = (et5) k3bVar3.q;
                        ut5Var2 = (ut5) k3bVar3.t;
                        if (ul8.I(v66Var)) {
                            et5Var.b();
                        } else {
                            ujc ujcVarD6 = as4.d0(v66Var);
                            i = v66Var.a;
                            if (200 <= i) {
                                z = false;
                            } else {
                                z = false;
                            }
                            ut5Var2.p(ujcVarD6, Boolean.valueOf(z));
                        }
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0027 A[LOOP:0: B:13:0x0021->B:15:0x0027, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d A[LOOP:1: B:33:0x0057->B:35:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091 A[LOOP:2: B:53:0x008b->B:55:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c5 A[LOOP:3: B:73:0x00bf->B:75:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void c(ujc ujcVar) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        LinkedHashMap linkedHashMap2;
        List list2;
        Iterator it2;
        LinkedHashMap linkedHashMap3;
        List list3;
        Iterator it3;
        LinkedHashMap linkedHashMap4;
        List list4;
        Iterator it4;
        switch (this.t) {
            case 0:
                vv0 vv0Var = this.u;
                List list5 = (List) this.x;
                synchronized (vv0Var) {
                    synchronized (vv0Var) {
                        linkedHashMap = vv0Var.j;
                    }
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            ((gt5) ((k3b) it.next()).t).j(ujcVar);
                        }
                        return;
                    }
                    return;
                }
                list = (List) linkedHashMap.remove(list5);
                if (list != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        ((gt5) ((k3b) it.next()).t).j(ujcVar);
                    }
                    return;
                }
                return;
            case 1:
                vv0 vv0Var2 = this.u;
                v11 v11Var = (v11) this.x;
                synchronized (vv0Var2) {
                    synchronized (vv0Var2) {
                        linkedHashMap2 = vv0Var2.p;
                    }
                    if (list2 != null) {
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((gt5) ((k3b) it2.next()).t).j(ujcVar);
                        }
                        return;
                    }
                    return;
                }
                list2 = (List) linkedHashMap2.remove(v11Var);
                if (list2 != null) {
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((gt5) ((k3b) it2.next()).t).j(ujcVar);
                    }
                    return;
                }
                return;
            case 2:
                vv0 vv0Var3 = this.u;
                String str = (String) this.w;
                synchronized (vv0Var3) {
                    synchronized (vv0Var3) {
                        linkedHashMap3 = vv0Var3.n;
                    }
                    if (list3 != null) {
                        it3 = list3.iterator();
                        while (it3.hasNext()) {
                            ((gt5) ((k3b) it3.next()).t).j(ujcVar);
                        }
                        return;
                    }
                    return;
                }
                list3 = (List) linkedHashMap3.remove(str);
                if (list3 != null) {
                    it3 = list3.iterator();
                    while (it3.hasNext()) {
                        ((gt5) ((k3b) it3.next()).t).j(ujcVar);
                    }
                    return;
                }
                return;
            default:
                vv0 vv0Var4 = this.u;
                yz4 yz4Var = (yz4) this.x;
                synchronized (vv0Var4) {
                    synchronized (vv0Var4) {
                        linkedHashMap4 = vv0Var4.l;
                    }
                    if (list4 != null) {
                        it4 = list4.iterator();
                        while (it4.hasNext()) {
                            ((ut5) ((k3b) it4.next()).t).p(ujcVar, Boolean.FALSE);
                        }
                        return;
                    }
                    return;
                }
                list4 = (List) linkedHashMap4.remove(yz4Var.a());
                if (list4 != null) {
                    it4 = list4.iterator();
                    while (it4.hasNext()) {
                        ((ut5) ((k3b) it4.next()).t).p(ujcVar, Boolean.FALSE);
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv0(vv0 vv0Var, URL url, Object obj, Object obj2, byte b) {
        super((byte) 1);
        this.t = b;
        this.u = vv0Var;
        this.v = url;
        this.w = obj;
        this.x = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv0(String str, String str2, vv0 vv0Var, List list) {
        super((byte) 1);
        this.t = (byte) 0;
        this.v = str;
        this.w = str2;
        this.u = vv0Var;
        this.x = list;
    }
}
