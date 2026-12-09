package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class rv0 extends v21 {
    public final /* synthetic */ vv0 t;
    public final /* synthetic */ String u;

    public rv0(vv0 vv0Var, String str) {
        super((byte) 1);
        this.t = vv0Var;
        this.u = str;
    }

    @Override // defpackage.v21
    public final v66 a() {
        vv0 vv0Var = this.t;
        tq0 tq0Var = vv0Var.d;
        k90 k90Var = vv0Var.a;
        return tq0Var.h(k90Var.m, lq4.w, null, null, (Map) vv0Var.e.w, false, (480 & 64) != 0 ? mp4.q : k90Var.n, 0, false, (480 & 512) != 0 ? null : null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c A[SYNTHETIC] */
    @Override // defpackage.v21
    public final void b(v66 v66Var) {
        LinkedHashMap linkedHashMap;
        List<k3b> list;
        gt5 gt5Var;
        gt5 gt5Var2;
        v66Var.getClass();
        vv0 vv0Var = this.t;
        String str = this.u;
        synchronized (vv0Var) {
            synchronized (vv0Var) {
                linkedHashMap = vv0Var.m;
            }
            if (list != null) {
                for (k3b k3bVar : list) {
                    gt5Var = (gt5) k3bVar.q;
                    gt5Var2 = (gt5) k3bVar.t;
                    if (ul8.I(v66Var)) {
                        try {
                            JSONObject jSONObjectA = v66Var.a();
                            jSONObjectA.getClass();
                            ltb ltbVarA0 = aab.a0(jSONObjectA, false);
                            gt5Var.j(new ltb(ltbVarA0.a, s06.S(v66Var), ltbVarA0.c));
                        } catch (JSONException e) {
                            ujc ujcVarE0 = as4.e0(e);
                            ayc.w(ujcVarE0);
                            gt5Var2.j(ujcVarE0);
                        }
                    } else {
                        ujc ujcVarD0 = as4.d0(v66Var);
                        ayc.w(ujcVarD0);
                        gt5Var2.j(ujcVarD0);
                    }
                }
            }
        }
        list = (List) linkedHashMap.remove(str);
        if (list != null) {
            while (r6.hasNext()) {
                gt5Var = (gt5) k3bVar.q;
                gt5Var2 = (gt5) k3bVar.t;
                if (ul8.I(v66Var)) {
                    JSONObject jSONObjectA2 = v66Var.a();
                    jSONObjectA2.getClass();
                    ltb ltbVarA1 = aab.a0(jSONObjectA2, false);
                    gt5Var.j(new ltb(ltbVarA1.a, s06.S(v66Var), ltbVarA1.c));
                } else {
                    ujc ujcVarD1 = as4.d0(v66Var);
                    ayc.w(ujcVarD1);
                    gt5Var2.j(ujcVarD1);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    /* JADX WARN: Code duplicated, block: B:13:0x001c A[LOOP:0: B:11:0x0016->B:13:0x001c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:14:0x002a A[ORIG_RETURN, RETURN] */
    @Override // defpackage.v21
    public final void c(ujc ujcVar) {
        LinkedHashMap linkedHashMap;
        List list;
        Iterator it;
        vv0 vv0Var = this.t;
        String str = this.u;
        synchronized (vv0Var) {
            synchronized (vv0Var) {
                linkedHashMap = vv0Var.m;
            }
            if (list != null) {
                it = list.iterator();
                while (it.hasNext()) {
                    ((gt5) ((k3b) it.next()).t).j(ujcVar);
                }
            }
        }
        list = (List) linkedHashMap.remove(str);
        if (list != null) {
            it = list.iterator();
            while (it.hasNext()) {
                ((gt5) ((k3b) it.next()).t).j(ujcVar);
            }
        }
    }
}
