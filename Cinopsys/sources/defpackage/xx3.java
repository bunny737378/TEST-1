package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xx3 extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public up6 w;
    public boolean x;
    public int y;
    public byte z;

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((xx3) v((ja3) obj2, (up6) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        xx3 xx3Var = new xx3(2, ja3Var);
        xx3Var.A = obj;
        return xx3Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:? A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00fc, please report this as an issue */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        boolean zBooleanValue;
        int i;
        up6 up6VarD;
        up6 up6Var;
        String str;
        Throwable uh2Var;
        ff8 ff8Var;
        up6 up6Var2 = (up6) this.A;
        byte b = this.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                zBooleanValue = ((Boolean) up6Var2.N().getAttributes().b(gn6.c)).booleanValue();
                if (zBooleanValue) {
                    int i2 = up6Var2.e().q;
                    ln6 ln6VarN = up6Var2.N();
                    if (i2 >= 300) {
                        j23 attributes = ln6VarN.getAttributes();
                        al0 al0Var = yx3.a;
                        attributes.getClass();
                        al0Var.getClass();
                        if (!attributes.c().containsKey(al0Var)) {
                            this.A = up6Var2;
                            this.x = zBooleanValue;
                            this.y = i2;
                            this.z = (byte) 1;
                            Object objR = fcb.R(ln6VarN, this);
                            if (objR != jc3Var) {
                                i = i2;
                                obj = objR;
                            }
                            return jc3Var;
                        }
                    }
                } else {
                    ff8 ff8Var2 = yx3.b;
                    if (v7h.d0(ff8Var2)) {
                        ff8Var2.i("Skipping default response validation for " + up6Var2.N().c().y());
                        return woiVar;
                    }
                }
                return woiVar;
            }
            if (b != 1) {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.y;
                up6Var = this.w;
                try {
                    d26.N(obj);
                    str = (String) obj;
                } catch (si8 unused) {
                    str = "<body failed decoding>";
                }
                if (300 > i && i < 400) {
                    uh2Var = new ci2(up6Var, str, (byte) 1);
                } else if (400 > i && i < 500) {
                    uh2Var = new ci2(up6Var, str, (byte) 0);
                } else if (500 <= i || i >= 600) {
                    uh2Var = new uh2(up6Var, str);
                } else {
                    uh2Var = new ci2(up6Var, str, (byte) 2);
                }
                ff8Var = yx3.b;
                if (v7h.d0(ff8Var)) {
                    throw uh2Var;
                }
                ff8Var.f("Default response validation for " + up6Var2.N().c().y() + " failed with exception", uh2Var);
                throw uh2Var;
            }
            i = this.y;
            zBooleanValue = this.x;
            d26.N(obj);
            this.A = up6Var2;
            this.w = up6VarD;
            this.x = zBooleanValue;
            this.y = i;
            this.z = (byte) 2;
            Object objS = leg.S(up6VarD, g52.a, this);
            if (objS != jc3Var) {
                obj = objS;
                up6Var = up6VarD;
                str = (String) obj;
                if (300 > i) {
                    if (400 > i) {
                        if (500 <= i) {
                            uh2Var = new uh2(up6Var, str);
                        } else {
                            uh2Var = new uh2(up6Var, str);
                        }
                    } else if (500 <= i) {
                        uh2Var = new uh2(up6Var, str);
                    } else {
                        uh2Var = new uh2(up6Var, str);
                    }
                } else if (400 > i) {
                    if (500 <= i) {
                        uh2Var = new uh2(up6Var, str);
                    } else {
                        uh2Var = new uh2(up6Var, str);
                    }
                } else if (500 <= i) {
                    uh2Var = new uh2(up6Var, str);
                } else {
                    uh2Var = new uh2(up6Var, str);
                }
                ff8Var = yx3.b;
                if (v7h.d0(ff8Var)) {
                    throw uh2Var;
                }
                ff8Var.f("Default response validation for " + up6Var2.N().c().y() + " failed with exception", uh2Var);
                throw uh2Var;
            }
            return jc3Var;
        } catch (si8 unused2) {
            up6Var = up6VarD;
            str = "<body failed decoding>";
        }
        ln6 ln6Var = (ln6) obj;
        ln6Var.getAttributes().e(yx3.a, woiVar);
        up6VarD = ln6Var.d();
    }
}
