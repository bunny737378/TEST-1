package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class whc {
    public static final pq6 b = new pq6(new hl7(9), new x5a(28), 29);
    public final yz a;

    public whc(yz yzVar) {
        this.a = yzVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(la3 la3Var) {
        uhc uhcVar;
        if (la3Var instanceof uhc) {
            uhcVar = (uhc) la3Var;
            int i = uhcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uhcVar.x = i - Integer.MIN_VALUE;
            } else {
                uhcVar = new uhc(this, la3Var);
            }
        } else {
            uhcVar = new uhc(this, la3Var);
        }
        uhc uhcVar2 = uhcVar;
        Object obj = uhcVar2.v;
        int i2 = uhcVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            Float f = new Float(0.0f);
            uhcVar2.x = 1;
            Object objA = yz.a(this.a, f, null, null, null, uhcVar2, 14);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(la3 la3Var) {
        vhc vhcVar;
        if (la3Var instanceof vhc) {
            vhcVar = (vhc) la3Var;
            int i = vhcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vhcVar.x = i - Integer.MIN_VALUE;
            } else {
                vhcVar = new vhc(this, la3Var);
            }
        } else {
            vhcVar = new vhc(this, la3Var);
        }
        vhc vhcVar2 = vhcVar;
        Object obj = vhcVar2.v;
        int i2 = vhcVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            Float f = new Float(1.0f);
            vhcVar2.x = 1;
            Object objA = yz.a(this.a, f, null, null, null, vhcVar2, 14);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
