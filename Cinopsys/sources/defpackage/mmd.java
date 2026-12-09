package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mmd {
    public final tkd a;
    public final ha7 b;
    public final x9i c;
    public final ac3 d;

    public mmd(tkd tkdVar, ha7 ha7Var, x9i x9iVar, ac3 ac3Var) {
        tkdVar.getClass();
        ha7Var.getClass();
        x9iVar.getClass();
        ac3Var.getClass();
        this.a = tkdVar;
        this.b = ha7Var;
        this.c = x9iVar;
        this.d = ac3Var;
        new ef8("SavedFilterRepository");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, omd omdVar, la3 la3Var) {
        imd imdVar;
        yld yldVar;
        if (la3Var instanceof imd) {
            imdVar = (imd) la3Var;
            int i = imdVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                imdVar.y = i - Integer.MIN_VALUE;
            } else {
                imdVar = new imd(this, la3Var);
            }
        } else {
            imdVar = new imd(this, la3Var);
        }
        Object obj = imdVar.w;
        int i2 = imdVar.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            String string = bn1.Y().toString();
            String strA = omdVar.b().a();
            String strA2 = gmd.a(omdVar);
            String strB = gmd.b(omdVar);
            gu3 gu3Var = gu3.a;
            yld yldVar2 = new yld(string, str, strA, strA2, strB, gu3.B());
            imdVar.v = yldVar2;
            imdVar.y = 1;
            tkd tkdVar = this.a;
            Object objM0 = leg.M0(imdVar, new oza((byte) 22, ja3Var, (Object) tkdVar, (Object) yldVar2), tkdVar.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
            yldVar = yldVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yldVar = imdVar.v;
            d26.N(obj);
        }
        yldVar.getClass();
        return yldVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        jmd jmdVar;
        if (la3Var instanceof jmd) {
            jmdVar = (jmd) la3Var;
            int i = jmdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jmdVar.x = i - Integer.MIN_VALUE;
            } else {
                jmdVar = new jmd(this, la3Var);
            }
        } else {
            jmdVar = new jmd(this, la3Var);
        }
        Object obj = jmdVar.v;
        int i2 = jmdVar.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        if (i2 == 0) {
            d26.N(obj);
            jmdVar.x = 1;
            Object objM0 = leg.M0(jmdVar, new rbc(str, ja3Var, (byte) 10), this.a.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r14 == r11) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mmd.c(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(String str, String str2, omd omdVar, la3 la3Var) {
        lmd lmdVar;
        omd omdVar2;
        String str3;
        String str4;
        Object objA;
        String str5 = str;
        if (la3Var instanceof lmd) {
            lmdVar = (lmd) la3Var;
            int i = lmdVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                lmdVar.A = i - Integer.MIN_VALUE;
            } else {
                lmdVar = new lmd(this, la3Var);
            }
        } else {
            lmdVar = new lmd(this, la3Var);
        }
        Object obj = lmdVar.y;
        int i2 = lmdVar.A;
        tkd tkdVar = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            lmdVar.v = str5;
            lmdVar.w = str2;
            omdVar2 = omdVar;
            lmdVar.x = omdVar2;
            lmdVar.A = 1;
            Object objA2 = tkdVar.a(str5, lmdVar);
            if (objA2 != jc3Var) {
                str3 = str2;
                obj = objA2;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            omd omdVar3 = lmdVar.x;
            String str6 = lmdVar.w;
            String str7 = lmdVar.v;
            d26.N(obj);
            str3 = str6;
            omdVar2 = omdVar3;
            str5 = str7;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str4 = lmdVar.v;
            d26.N(obj);
        }
        lmdVar.v = null;
        lmdVar.w = null;
        lmdVar.x = null;
        lmdVar.A = 3;
        objA = tkdVar.a(str4, lmdVar);
        if (objA != jc3Var) {
            return jc3Var;
        }
        return objA;
        if (((yld) obj) == null) {
            return null;
        }
        String strA = omdVar2.b().a();
        String strA2 = gmd.a(omdVar2);
        String strB = gmd.b(omdVar2);
        gu3 gu3Var = gu3.a;
        String strB2 = gu3.B();
        lmdVar.v = str5;
        lmdVar.w = null;
        lmdVar.x = null;
        lmdVar.A = 2;
        String str8 = str5;
        if (leg.M0(lmdVar, new skd(str3, strA, strA2, strB, strB2, str8, null), tkdVar.a, false, true) != jc3Var) {
            str4 = str8;
            lmdVar.v = null;
            lmdVar.w = null;
            lmdVar.x = null;
            lmdVar.A = 3;
            objA = tkdVar.a(str4, lmdVar);
            if (objA != jc3Var) {
                return objA;
            }
        }
        return jc3Var;
    }
}
