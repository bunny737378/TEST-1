package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wm5 implements jgc {
    public final /* synthetic */ byte q;
    public final jgc t;
    public final jgc u;
    public final jgc v;
    public final jgc w;
    public final jgc x;

    public wm5(da0 da0Var, da0 da0Var2, da0 da0Var3, da0 da0Var4, da0 da0Var5) {
        this.q = (byte) 3;
        this.w = da0Var;
        this.v = da0Var2;
        this.t = da0Var3;
        this.x = da0Var4;
        this.u = da0Var5;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jgc jgcVar = this.u;
        jgc jgcVar2 = this.x;
        jgc jgcVar3 = this.t;
        jgc jgcVar4 = this.v;
        jgc jgcVar5 = this.w;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) ((n37) jgcVar4).q;
                yia yiaVar = (yia) ((ne4) jgcVar3).getValue();
                jbb jbbVar = (jbb) ((da0) jgcVar5).b();
                Map map = (Map) ((hj8) jgcVar2).b();
                cja cjaVar = (cja) ((da0) jgcVar).b();
                wv0Var.getClass();
                yiaVar.getClass();
                jbbVar.getClass();
                cjaVar.getClass();
                return new zm5(wv0Var, yiaVar, jbbVar, map, cjaVar);
            case 1:
                csb csbVar = (csb) ((ne4) jgcVar3).getValue();
                l0f l0fVar = (l0f) ((ne4) jgcVar4).getValue();
                o72 o72Var = (o72) ((ne4) jgcVar5).getValue();
                yia yiaVar2 = (yia) ((ne4) jgcVar2).getValue();
                cja cjaVar2 = (cja) ((da0) jgcVar).b();
                csbVar.getClass();
                l0fVar.getClass();
                o72Var.getClass();
                yiaVar2.getClass();
                cjaVar2.getClass();
                return new rja(csbVar, l0fVar, o72Var, yiaVar2, cjaVar2);
            case 2:
                a6a a6aVar = (a6a) ((ne4) jgcVar3).getValue();
                l0f l0fVar2 = (l0f) ((ne4) jgcVar4).getValue();
                q6c q6cVar = (q6c) ((ne4) jgcVar5).getValue();
                zj zjVar = (zj) ((ne4) jgcVar2).getValue();
                jwb jwbVar = (jwb) ((ne4) jgcVar).getValue();
                a6aVar.getClass();
                l0fVar2.getClass();
                q6cVar.getClass();
                zjVar.getClass();
                jwbVar.getClass();
                return new e1e(a6aVar, l0fVar2, q6cVar, zjVar, jwbVar);
            default:
                mv9 mv9Var = (mv9) ((da0) jgcVar5).b();
                wu4 wu4Var = (wu4) ((da0) jgcVar4).b();
                ate ateVar = (ate) ((da0) jgcVar3).b();
                w1j w1jVar = (w1j) ((da0) jgcVar2).b();
                ac3 ac3Var = (ac3) ((da0) jgcVar).b();
                mv9Var.getClass();
                wu4Var.getClass();
                ateVar.getClass();
                w1jVar.getClass();
                ac3Var.getClass();
                return new p8g(mv9Var, wu4Var, ateVar, w1jVar, ac3Var);
        }
    }

    public /* synthetic */ wm5(ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, jgc jgcVar, byte b) {
        this.q = b;
        this.t = ne4Var;
        this.v = ne4Var2;
        this.w = ne4Var3;
        this.x = ne4Var4;
        this.u = jgcVar;
    }

    public wm5(n37 n37Var, ne4 ne4Var, da0 da0Var, hj8 hj8Var, da0 da0Var2) {
        this.q = (byte) 0;
        this.v = n37Var;
        this.t = ne4Var;
        this.w = da0Var;
        this.x = hj8Var;
        this.u = da0Var2;
    }
}
