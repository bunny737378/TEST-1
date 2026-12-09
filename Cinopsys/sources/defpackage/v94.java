package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v94 implements jgc {
    public final /* synthetic */ byte q;
    public final ne4 t;
    public final ne4 u;
    public final ne4 v;
    public final ne4 w;
    public final jgc x;
    public final jgc y;

    public v94(n37 n37Var, hj8 hj8Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4) {
        this.q = (byte) 0;
        this.x = n37Var;
        this.y = hj8Var;
        this.t = ne4Var;
        this.u = ne4Var2;
        this.v = ne4Var3;
        this.w = ne4Var4;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jgc jgcVar = this.y;
        jgc jgcVar2 = this.x;
        ne4 ne4Var = this.w;
        ne4 ne4Var2 = this.v;
        ne4 ne4Var3 = this.u;
        ne4 ne4Var4 = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) ((n37) jgcVar2).q;
                Map map = (Map) ((hj8) jgcVar).b();
                gw0 gw0Var = (gw0) ne4Var4.getValue();
                q6c q6cVar = (q6c) ne4Var3.getValue();
                tw1 tw1Var = (tw1) ne4Var2.getValue();
                nd3 nd3Var = (nd3) ne4Var.getValue();
                wv0Var.getClass();
                gw0Var.getClass();
                q6cVar.getClass();
                tw1Var.getClass();
                nd3Var.getClass();
                return new ea4(wv0Var, map, gw0Var, q6cVar, tw1Var, nd3Var);
            case 1:
                ew0 ew0Var = (ew0) ne4Var4.getValue();
                p41 p41Var = (p41) ne4Var3.getValue();
                zsg zsgVar = (zsg) ne4Var2.getValue();
                hn9 hn9Var = (hn9) ne4Var.getValue();
                uqi uqiVar = (uqi) ((ne4) jgcVar2).getValue();
                nck nckVar = (nck) ((da0) jgcVar).b();
                ew0Var.getClass();
                p41Var.getClass();
                zsgVar.getClass();
                hn9Var.getClass();
                uqiVar.getClass();
                nckVar.getClass();
                return new ip9(ew0Var, p41Var, zsgVar, hn9Var, uqiVar, nckVar);
            default:
                s77 s77Var = (s77) ne4Var4.getValue();
                zsg zsgVar2 = (zsg) ne4Var3.getValue();
                ew0 ew0Var2 = (ew0) ne4Var2.getValue();
                gbb gbbVar = (gbb) ne4Var.getValue();
                nck nckVar2 = (nck) ((da0) jgcVar2).b();
                cja cjaVar = (cja) ((da0) jgcVar).b();
                s77Var.getClass();
                zsgVar2.getClass();
                ew0Var2.getClass();
                gbbVar.getClass();
                nckVar2.getClass();
                cjaVar.getClass();
                return new ih0(s77Var, zsgVar2, ew0Var2, gbbVar, nckVar2, cjaVar);
        }
    }

    public /* synthetic */ v94(ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, jgc jgcVar, jgc jgcVar2, byte b) {
        this.q = b;
        this.t = ne4Var;
        this.u = ne4Var2;
        this.v = ne4Var3;
        this.w = ne4Var4;
        this.x = jgcVar;
        this.y = jgcVar2;
    }
}
