package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wlb {
    public final bm2 a;

    public wlb(bm2 bm2Var) {
        this.a = bm2Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, String str3, ja3 ja3Var) {
        vlb vlbVar;
        qo6 qo6Var;
        String str4;
        if (ja3Var instanceof vlb) {
            vlbVar = (vlb) ja3Var;
            int i = vlbVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vlbVar.z = i - Integer.MIN_VALUE;
            } else {
                vlbVar = new vlb(this, ja3Var);
            }
        } else {
            vlbVar = new vlb(this, ja3Var);
        }
        vlb vlbVar2 = vlbVar;
        Object objE = vlbVar2.x;
        int i2 = vlbVar2.z;
        if (i2 == 0) {
            d26.N(objE);
            qo6 qo6Var2 = qo6.b;
            ulb ulbVar = new ulb(str, str2, str3, (byte) 0);
            bm2 bm2Var = this.a;
            s69 s69Var = new s69(bm2Var, (byte) 14);
            vlbVar2.v = qo6Var2;
            vlbVar2.w = "library/search";
            vlbVar2.z = 1;
            objE = bm2Var.e(qo6Var2, "library/search", ulbVar, s69Var, vlbVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
            qo6Var = qo6Var2;
            str4 = "library/search";
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str4 = vlbVar2.w;
            qo6Var = vlbVar2.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        vm4.p(qo6Var, str4);
        return null;
    }
}
