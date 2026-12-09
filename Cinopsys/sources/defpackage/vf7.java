package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vf7 {
    public final ri2 a;
    public final n5g b;
    public final cd9 c;
    public final hg7 d;
    public final hhi e;
    public final wfb f;
    public final wfb g;
    public final il2 h;
    public final n5g i;
    public final oyc j;
    public p4g k;
    public p4g l;
    public p4g m;
    public int n;

    public vf7(ri2 ri2Var, n5g n5gVar, cd9 cd9Var, hg7 hg7Var, hhi hhiVar, wfb wfbVar, wfb wfbVar2, il2 il2Var) {
        this.a = ri2Var;
        this.b = n5gVar;
        this.c = cd9Var;
        this.d = hg7Var;
        this.e = hhiVar;
        this.f = wfbVar;
        this.g = wfbVar2;
        this.h = il2Var;
        n5g n5gVarA = o5g.a(Boolean.FALSE);
        this.i = n5gVarA;
        this.j = rn3.s(n5gVarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ArrayList arrayList, boolean z, la3 la3Var) {
        sf7 sf7Var;
        ba0 ba0VarS;
        wfb wfbVar;
        o1d o1dVar;
        gt5 gt5Var;
        if (la3Var instanceof sf7) {
            sf7Var = (sf7) la3Var;
            int i = sf7Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                sf7Var.z = i - Integer.MIN_VALUE;
            } else {
                sf7Var = new sf7(this, la3Var);
            }
        } else {
            sf7Var = new sf7(this, la3Var);
        }
        Object obj = sf7Var.x;
        int i2 = sf7Var.z;
        if (i2 == 0) {
            d26.N(obj);
            cd9 cd9Var = this.c;
            if (z) {
                ba0VarS = cd9.r(2, cd9Var, arrayList, null);
                wfbVar = this.f;
            } else {
                ba0VarS = cd9.s(2, cd9Var, arrayList, null);
                wfbVar = this.g;
            }
            ba0 ba0Var = ba0VarS;
            wfb wfbVar2 = wfbVar;
            o1d o1dVar2 = new o1d();
            o1dVar2.q = new LinkedHashMap();
            ly0 ly0Var = new ly0((Object) o1dVar2, (Object) wfbVar2, (byte) 15);
            sf7Var.v = wfbVar2;
            sf7Var.w = o1dVar2;
            sf7Var.z = 1;
            Object objA = ba0Var.a(ly0Var, sf7Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            o1dVar = o1dVar2;
            gt5Var = wfbVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o1dVar = sf7Var.w;
            gt5 gt5Var2 = (gt5) sf7Var.v;
            d26.N(obj);
            gt5Var = gt5Var2;
        }
        if (!((Map) o1dVar.q).isEmpty()) {
            gt5Var.j(o1dVar.q);
        }
        return woi.a;
    }

    public final void b() {
        i53.A(this.a, null, null, new l26(this, null, (byte) 7), 3);
    }
}
