package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rsd {
    public static final qpb c = new qpb("recent_searches");
    public final eo3 a;
    public final yj b;

    public rsd(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 24);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        msd msdVar;
        if (la3Var instanceof msd) {
            msdVar = (msd) la3Var;
            int i = msdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                msdVar.x = i - Integer.MIN_VALUE;
            } else {
                msdVar = new msd(this, la3Var);
            }
        } else {
            msdVar = new msd(this, la3Var);
        }
        Object obj = msdVar.v;
        int i2 = msdVar.x;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        String string = xcg.y1(str).toString();
        if (!xcg.X0(string)) {
            rbc rbcVar = new rbc(string, ja3Var, (byte) 12);
            msdVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, msdVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        nsd nsdVar;
        if (la3Var instanceof nsd) {
            nsdVar = (nsd) la3Var;
            int i = nsdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nsdVar.x = i - Integer.MIN_VALUE;
            } else {
                nsdVar = new nsd(this, la3Var);
            }
        } else {
            nsdVar = new nsd(this, la3Var);
        }
        Object obj = nsdVar.v;
        int i2 = nsdVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9(2, ja3Var, (byte) 16);
            nsdVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, nsdVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, la3 la3Var) {
        osd osdVar;
        if (la3Var instanceof osd) {
            osdVar = (osd) la3Var;
            int i = osdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                osdVar.x = i - Integer.MIN_VALUE;
            } else {
                osdVar = new osd(this, la3Var);
            }
        } else {
            osdVar = new osd(this, la3Var);
        }
        Object obj = osdVar.v;
        int i2 = osdVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 13);
            osdVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, osdVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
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
