package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qxf {
    public final rvf a;
    public final utg b;
    public final ha7 c;
    public final x9i d;
    public final ac3 e;

    public qxf(rvf rvfVar, utg utgVar, ha7 ha7Var, x9i x9iVar, ac3 ac3Var) {
        rvfVar.getClass();
        utgVar.getClass();
        ha7Var.getClass();
        x9iVar.getClass();
        ac3Var.getClass();
        this.a = rvfVar;
        this.b = utgVar;
        this.c = ha7Var;
        this.d = x9iVar;
        this.e = ac3Var;
        new ef8("SmartListRepository");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r14 == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qxf.a(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        pxf pxfVar;
        if (la3Var instanceof pxf) {
            pxfVar = (pxf) la3Var;
            int i = pxfVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                pxfVar.y = i - Integer.MIN_VALUE;
            } else {
                pxfVar = new pxf(this, la3Var);
            }
        } else {
            pxfVar = new pxf(this, la3Var);
        }
        Object objM0 = pxfVar.w;
        int i2 = pxfVar.y;
        rvf rvfVar = this.a;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            pxfVar.v = str;
            pxfVar.y = 1;
            objM0 = leg.M0(pxfVar, new sse(str, ja3Var, (byte) 13), rvfVar.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str = pxfVar.v;
            d26.N(objM0);
        } else if (i2 == 2) {
            str = pxfVar.v;
            d26.N(objM0);
            pxfVar.v = str;
            pxfVar.y = 3;
            if (leg.M0(pxfVar, new bu4(str, ja3Var, (byte) 7), this.b.a, false, true) != jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        return woiVar;
        jwf jwfVar = (jwf) objM0;
        if (jwfVar == null || jwfVar.a() != null) {
            return woiVar;
        }
        pxfVar.v = str;
        pxfVar.y = 2;
        Object objM1 = leg.M0(pxfVar, new sse(str, ja3Var, (byte) 12), rvfVar.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        if (objM1 != jc3Var) {
            pxfVar.v = str;
            pxfVar.y = 3;
            if (leg.M0(pxfVar, new bu4(str, ja3Var, (byte) 7), this.b.a, false, true) != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }
}
