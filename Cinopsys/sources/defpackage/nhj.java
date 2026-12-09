package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class nhj {
    public static final long g;
    public final n2k a;
    public final mlj b;
    public final xqj c;
    public final l6k d;
    public final ha7 e;
    public final ef8 f;

    static {
        xw2 xw2Var = uk4.t;
        g = bki.d0(5, yk4.SECONDS);
    }

    public nhj(n2k n2kVar, mlj mljVar, xqj xqjVar, l6k l6kVar, ha7 ha7Var) {
        n2kVar.getClass();
        mljVar.getClass();
        xqjVar.getClass();
        l6kVar.getClass();
        ha7Var.getClass();
        this.a = n2kVar;
        this.b = mljVar;
        this.c = xqjVar;
        this.d = l6kVar;
        this.e = ha7Var;
        this.f = new ef8("WetrakrDeltaSync");
    }

    public static boolean c(baj bajVar) {
        o37 o37VarB = bajVar.b();
        if (o37VarB == null) {
            return false;
        }
        String strA = bajVar.a();
        if (xcg.X0(strA)) {
            strA = null;
        }
        if (strA == null) {
            return true;
        }
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(strA);
        return o37VarE == null || o37VarE.compareTo(o37VarB) <= 0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(baj bajVar, o37 o37Var, int i, la3 la3Var) {
        jhj jhjVar;
        o37 o37VarB;
        o37 o37VarB2;
        baj bajVar2;
        int i2;
        long jA;
        if (la3Var instanceof jhj) {
            jhjVar = (jhj) la3Var;
            int i3 = jhjVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jhjVar.z = i3 - Integer.MIN_VALUE;
            } else {
                jhjVar = new jhj(this, la3Var);
            }
        } else {
            jhjVar = new jhj(this, la3Var);
        }
        Object obj = jhjVar.x;
        int i4 = jhjVar.z;
        woi woiVar = woi.a;
        l6k l6kVar = this.d;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            if (!c(bajVar) || (o37VarB2 = bajVar.b()) == null) {
                o37VarB = null;
            } else {
                xw2 xw2Var = uk4.t;
                o37VarB = o37VarB2.b(bki.d0(1, yk4.DAYS));
            }
            if (o37Var == null) {
                o37Var = o37VarB;
            } else if (o37VarB != null) {
                o37Var = (o37) pv2.m0(o37Var, o37VarB);
            }
            if (o37Var != null) {
                jhjVar.v = bajVar;
                jhjVar.w = i;
                jhjVar.z = 1;
                if (l6kVar.a(o37Var, jhjVar) != jc3Var) {
                }
            }
            return jc3Var;
        }
        if (i4 == 1) {
            i = jhjVar.w;
            bajVar = jhjVar.v;
            d26.N(obj);
        } else {
            if (i4 != 2) {
                if (i4 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = jhjVar.w;
            bajVar2 = jhjVar.v;
            d26.N(obj);
        }
        i = i2;
        bajVar = bajVar2;
        if (i == 0 && bajVar.b() != null) {
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
            jhjVar.v = null;
            jhjVar.w = i;
            jhjVar.z = 3;
            if (l6kVar.e(jA, jhjVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        if (!c(bajVar)) {
            if (i == 0) {
                gu3 gu3Var2 = gu3.a;
                jA = gu3.A();
                jhjVar.v = null;
                jhjVar.w = i;
                jhjVar.z = 3;
                if (l6kVar.e(jA, jhjVar) == jc3Var) {
                }
            }
            return woiVar;
        }
        String strA = bajVar.a();
        jhjVar.v = bajVar;
        jhjVar.w = i;
        jhjVar.z = 2;
        Object objT = l6kVar.t(skg.e0, strA, jhjVar);
        if (objT != jc3Var) {
            objT = woiVar;
        }
        if (objT != jc3Var) {
            bajVar2 = bajVar;
            i2 = i;
            i = i2;
            bajVar = bajVar2;
            if (i == 0) {
                gu3 gu3Var3 = gu3.a;
                jA = gu3.A();
                jhjVar.v = null;
                jhjVar.w = i;
                jhjVar.z = 3;
                if (l6kVar.e(jA, jhjVar) == jc3Var) {
                }
            }
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(o37 o37Var, la3 la3Var) {
        khj khjVar;
        if (la3Var instanceof khj) {
            khjVar = (khj) la3Var;
            int i = khjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                khjVar.y = i - Integer.MIN_VALUE;
            } else {
                khjVar = new khj(this, la3Var);
            }
        } else {
            khjVar = new khj(this, la3Var);
        }
        Object objL = khjVar.w;
        int i2 = khjVar.y;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objL);
            khjVar.v = o37Var;
            khjVar.y = 1;
            objL = this.d.l(khjVar);
            jc3 jc3Var = jc3.q;
            if (objL == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o37Var = khjVar.v;
            d26.N(objL);
        }
        o37 o37Var2 = (o37) objL;
        if (o37Var2 == null) {
            return Boolean.TRUE;
        }
        if (o37Var != null && o37Var.compareTo(o37Var2) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(baj bajVar, la3 la3Var) {
        lhj lhjVar;
        hhj hhjVar;
        if (la3Var instanceof lhj) {
            lhjVar = (lhj) la3Var;
            int i = lhjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lhjVar.x = i - Integer.MIN_VALUE;
            } else {
                lhjVar = new lhj(this, la3Var);
            }
        } else {
            lhjVar = new lhj(this, la3Var);
        }
        Object objE = lhjVar.v;
        int i2 = lhjVar.x;
        String str = "";
        try {
            if (i2 == 0) {
                d26.N(objE);
                lhjVar.x = 1;
                objE = e(bajVar, lhjVar);
                Object obj = jc3.q;
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            return (ihj) objE;
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                String strD = r1d.a(e.getClass()).d();
                if (strD != null) {
                    str = strD;
                }
            } else {
                str = message;
            }
            hhjVar = new hhj(str);
            return hhjVar;
        } catch (CancellationException e2) {
            throw e2;
        } catch (o9e e3) {
            hhjVar = new hhj(bjb.p("unreadable response: ", e3.getMessage()));
            return hhjVar;
        } catch (xvj e4) {
            String message2 = e4.getMessage();
            hhjVar = new hhj(message2 != null ? message2 : "");
            return hhjVar;
        } catch (Exception e5) {
            leg.g0(this.f.a, "Journal pass crashed", e5);
            return new hhj(cg5.m(r1d.a(e5.getClass()).d(), ": ", e5.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0500  */
    /* JADX WARN: Code duplicated, block: B:104:0x050a  */
    /* JADX WARN: Code duplicated, block: B:106:0x050f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0517  */
    /* JADX WARN: Code duplicated, block: B:112:0x051e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0526  */
    /* JADX WARN: Code duplicated, block: B:117:0x052f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0531 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0533  */
    /* JADX WARN: Code duplicated, block: B:121:0x053c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0557  */
    /* JADX WARN: Code duplicated, block: B:126:0x0565  */
    /* JADX WARN: Code duplicated, block: B:127:0x0572  */
    /* JADX WARN: Code duplicated, block: B:129:0x0577  */
    /* JADX WARN: Code duplicated, block: B:134:0x0588 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x058a  */
    /* JADX WARN: Code duplicated, block: B:136:0x058c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0597  */
    /* JADX WARN: Code duplicated, block: B:141:0x059b  */
    /* JADX WARN: Code duplicated, block: B:212:0x057a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x044d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x032f  */
    /* JADX WARN: Code duplicated, block: B:56:0x039f  */
    /* JADX WARN: Code duplicated, block: B:58:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x0435  */
    /* JADX WARN: Code duplicated, block: B:78:0x044a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:88:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:90:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:93:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:96:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:99:0x04fd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x04b0 -> B:83:0x04c4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.baj r35, defpackage.la3 r36) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 2258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhj.e(baj, la3):java.lang.Object");
    }
}
