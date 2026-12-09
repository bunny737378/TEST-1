package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hp5 {
    public static final hp5 a = new hp5();
    public static final ef8 b = new ef8("ForcedSeedGate");

    public static Object c(zsg zsgVar, wv0 wv0Var, nug nugVar) {
        Object objB0 = zsgVar.b0(wv0Var, false, nugVar);
        return objB0 == jc3.q ? objB0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (r9.B(r10, r0) == r7) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.zsg r9, defpackage.wv0 r10, defpackage.yo5 r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp5.a(zsg, wv0, yo5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(zsg zsgVar, wv0 wv0Var, y01 y01Var, la3 la3Var) {
        gp5 gp5Var;
        zsg zsgVar2;
        wv0 wv0Var2;
        zo5 zo5Var;
        Object objA;
        if (la3Var instanceof gp5) {
            gp5Var = (gp5) la3Var;
            int i = gp5Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                gp5Var.A = i - Integer.MIN_VALUE;
            } else {
                gp5Var = new gp5(this, la3Var);
            }
        } else {
            gp5Var = new gp5(this, la3Var);
        }
        Object objV = gp5Var.y;
        int i2 = gp5Var.A;
        cp5 cp5Var = cp5.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            gp5Var.v = zsgVar;
            gp5Var.w = wv0Var;
            gp5Var.x = y01Var;
            gp5Var.A = 1;
            objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 8), gp5Var);
            if (objV != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            y01Var = gp5Var.x;
            wv0Var = gp5Var.w;
            zsgVar = gp5Var.v;
            d26.N(objV);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objV);
                    return cp5Var;
                }
                if (i2 == 4) {
                    d26.N(objV);
                    return objV;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wv0Var2 = gp5Var.w;
            zsgVar2 = gp5Var.v;
            d26.N(objV);
        }
        zo5Var = (zo5) objV;
        if (e77.i(zo5Var, xo5.a)) {
            gp5Var.v = null;
            gp5Var.w = null;
            gp5Var.x = null;
            gp5Var.A = 3;
            if (zsgVar2.b0(wv0Var2, false, gp5Var) != obj) {
                return cp5Var;
            }
        } else {
            if (zo5Var instanceof yo5) {
                qp3.c();
                return null;
            }
            gp5Var.v = null;
            gp5Var.w = null;
            gp5Var.x = null;
            gp5Var.A = 4;
            objA = a(zsgVar2, wv0Var2, (yo5) zo5Var, gp5Var);
            if (objA == obj) {
                return objA;
            }
        }
        return obj;
        if (((Boolean) objV).booleanValue()) {
            gp5Var.v = zsgVar;
            gp5Var.w = wv0Var;
            gp5Var.x = null;
            gp5Var.A = 2;
            objV = y01Var.k(gp5Var);
            if (objV != obj) {
                wv0 wv0Var3 = wv0Var;
                zsgVar2 = zsgVar;
                wv0Var2 = wv0Var3;
                zo5Var = (zo5) objV;
                if (e77.i(zo5Var, xo5.a)) {
                    gp5Var.v = null;
                    gp5Var.w = null;
                    gp5Var.x = null;
                    gp5Var.A = 3;
                    if (zsgVar2.b0(wv0Var2, false, gp5Var) != obj) {
                    }
                } else {
                    if (zo5Var instanceof yo5) {
                        qp3.c();
                        return null;
                    }
                    gp5Var.v = null;
                    gp5Var.w = null;
                    gp5Var.x = null;
                    gp5Var.A = 4;
                    objA = a(zsgVar2, wv0Var2, (yo5) zo5Var, gp5Var);
                    if (objA == obj) {
                        return objA;
                    }
                }
            }
            return obj;
        }
        return cp5Var;
    }
}
