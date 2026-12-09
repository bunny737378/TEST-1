package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z37 {
    public final wv0 a;
    public final pe8 b;
    public final da3 c;
    public final v8e d;
    public final zsg e;
    public final Map f;
    public final gw0 g;
    public final ef8 h;
    public final v4a i;
    public boolean j;

    public z37(wv0 wv0Var, pe8 pe8Var, da3 da3Var, v8e v8eVar, zsg zsgVar, Map map, gw0 gw0Var) {
        wv0Var.getClass();
        da3Var.getClass();
        v8eVar.getClass();
        zsgVar.getClass();
        gw0Var.getClass();
        this.a = wv0Var;
        this.b = pe8Var;
        this.c = da3Var;
        this.d = v8eVar;
        this.e = zsgVar;
        this.f = map;
        this.g = gw0Var;
        this.h = new ef8("InstantSyncObserver");
        this.i = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        v37 v37Var;
        wv0 wv0Var;
        Object objJ0;
        if (la3Var instanceof v37) {
            v37Var = (v37) la3Var;
            int i = v37Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                v37Var.z = i - Integer.MIN_VALUE;
            } else {
                v37Var = new v37(this, la3Var);
            }
        } else {
            v37Var = new v37(this, la3Var);
        }
        Object objJ = v37Var.x;
        int i2 = v37Var.z;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objJ);
            Map map = this.f;
            wv0Var = this.a;
            et5 et5Var = (et5) map.get(wv0Var);
            y01 y01Var = et5Var != null ? (y01) et5Var.b() : null;
            if (y01Var == null) {
                leg.X0(this.h.a, null, "No orchestrator registered for active backend: " + wv0Var, false);
                return null;
            }
            v37Var.v = wv0Var;
            v37Var.z = 1;
            objJ = y01Var.j(v37Var);
            if (objJ != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj = v37Var.w;
            d26.N(objJ);
            return obj;
        }
        wv0Var = v37Var.v;
        d26.N(objJ);
        v37Var.v = null;
        v37Var.w = objJ;
        v37Var.z = 2;
        int i3 = ((elc) objJ).e;
        Object obj2 = woi.a;
        if (i3 > 0 && (objJ0 = this.e.j0(wv0Var, 3, v37Var)) == jc3Var) {
            obj2 = objJ0;
        }
        return obj2 == jc3Var ? jc3Var : objJ;
    }
}
