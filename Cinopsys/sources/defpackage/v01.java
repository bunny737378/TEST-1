package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v01 implements jgc {
    public final da0 A;
    public final /* synthetic */ byte q = 0;
    public final n37 t;
    public final hj8 u;
    public final ne4 v;
    public final ne4 w;
    public final ne4 x;
    public final ne4 y;
    public final ne4 z;

    public v01(n37 n37Var, da0 da0Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, hj8 hj8Var, ne4 ne4Var5) {
        this.t = n37Var;
        this.A = da0Var;
        this.v = ne4Var;
        this.w = ne4Var2;
        this.x = ne4Var3;
        this.y = ne4Var4;
        this.u = hj8Var;
        this.z = ne4Var5;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        da0 da0Var = this.A;
        ne4 ne4Var = this.z;
        ne4 ne4Var2 = this.y;
        ne4 ne4Var3 = this.x;
        ne4 ne4Var4 = this.w;
        ne4 ne4Var5 = this.v;
        hj8 hj8Var = this.u;
        n37 n37Var = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) n37Var.q;
                uw0 uw0Var = (uw0) da0Var.b();
                ew0 ew0Var = (ew0) ne4Var5.getValue();
                ur7 ur7Var = (ur7) ne4Var4.getValue();
                k01 k01Var = (k01) ne4Var3.getValue();
                gbb gbbVar = (gbb) ne4Var2.getValue();
                Map map = (Map) hj8Var.b();
                hc3 hc3Var = (hc3) ne4Var.getValue();
                wv0Var.getClass();
                uw0Var.getClass();
                ew0Var.getClass();
                ur7Var.getClass();
                k01Var.getClass();
                gbbVar.getClass();
                hc3Var.getClass();
                return new x01(wv0Var, uw0Var, ew0Var, ur7Var, k01Var, gbbVar, map, hc3Var);
            default:
                wv0 wv0Var2 = (wv0) n37Var.q;
                Map map2 = (Map) hj8Var.b();
                kfa kfaVar = (kfa) ne4Var5.getValue();
                k65 k65Var = (k65) ne4Var4.getValue();
                zsg zsgVar = (zsg) ne4Var3.getValue();
                yia yiaVar = (yia) ne4Var2.getValue();
                gw0 gw0Var = (gw0) ne4Var.getValue();
                jbb jbbVar = (jbb) da0Var.b();
                wv0Var2.getClass();
                kfaVar.getClass();
                k65Var.getClass();
                zsgVar.getClass();
                yiaVar.getClass();
                gw0Var.getClass();
                jbbVar.getClass();
                return new vgb(wv0Var2, map2, kfaVar, k65Var, zsgVar, yiaVar, gw0Var, jbbVar);
        }
    }

    public v01(n37 n37Var, hj8 hj8Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, ne4 ne4Var5, da0 da0Var) {
        this.t = n37Var;
        this.u = hj8Var;
        this.v = ne4Var;
        this.w = ne4Var2;
        this.x = ne4Var3;
        this.y = ne4Var4;
        this.z = ne4Var5;
        this.A = da0Var;
    }
}
