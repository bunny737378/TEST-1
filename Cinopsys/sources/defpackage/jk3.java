package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface jk3 {
    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x0116  */
    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    static Object a(jk3 jk3Var, wh9 wh9Var, int i, String str, String str2, long j, la3 la3Var) {
        hk3 hk3Var;
        String str3;
        jk3 jk3Var2;
        wh9 wh9Var2;
        String str4;
        long j2;
        String strB;
        rk3 rk3Var;
        qk3 qk3Var;
        jk3 jk3Var3;
        String str5;
        wh9 wh9Var3;
        qk3 qk3Var2;
        long j3;
        int i2;
        String str6;
        wh9 wh9Var4;
        Object objM0;
        int i3;
        long j4;
        jk3 jk3Var4;
        wh9 wh9Var5;
        String str7;
        Object objH;
        int i4 = i;
        if (la3Var instanceof hk3) {
            hk3Var = (hk3) la3Var;
            int i5 = hk3Var.D;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hk3Var.D = i5 - Integer.MIN_VALUE;
            } else {
                hk3Var = new hk3(jk3Var, la3Var);
            }
        } else {
            hk3Var = new hk3(jk3Var, la3Var);
        }
        Object obj = hk3Var.B;
        int i6 = hk3Var.D;
        jc3 jc3Var = jc3.q;
        if (i6 != 0) {
            if (i6 == 1) {
                j2 = hk3Var.A;
                i4 = hk3Var.z;
                str3 = hk3Var.y;
                str4 = hk3Var.x;
                wh9Var2 = hk3Var.w;
                jk3Var2 = hk3Var.v;
                d26.N(obj);
            } else {
                if (i6 == 2) {
                    j2 = hk3Var.A;
                    i4 = hk3Var.z;
                    str3 = hk3Var.y;
                    str5 = hk3Var.x;
                    wh9Var3 = hk3Var.w;
                    jk3Var3 = hk3Var.v;
                    d26.N(obj);
                    String str8 = str3;
                    hk3Var.v = jk3Var3;
                    hk3Var.w = wh9Var3;
                    hk3Var.x = str5;
                    hk3Var.y = null;
                    hk3Var.z = i4;
                    hk3Var.A = j2;
                    hk3Var.D = 3;
                    qk3Var2 = (qk3) jk3Var3;
                    j3 = j2;
                    i2 = i4;
                    str6 = str5;
                    wh9Var4 = wh9Var3;
                    objM0 = leg.M0(hk3Var, new nk3((byte) 0, i2, j3, null, qk3Var2, wh9Var4, str8, str6), qk3Var2.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woi.a;
                    }
                    if (objM0 != jc3Var) {
                        i3 = i2;
                        j4 = j3;
                        jk3Var4 = qk3Var2;
                        wh9Var5 = wh9Var4;
                        str7 = str6;
                    }
                    return jc3Var;
                }
                if (i6 != 3) {
                    if (i6 == 4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = hk3Var.A;
                i3 = hk3Var.z;
                str7 = hk3Var.x;
                wh9Var5 = hk3Var.w;
                jk3Var4 = hk3Var.v;
                d26.N(obj);
            }
            hk3Var.v = null;
            hk3Var.w = null;
            hk3Var.x = null;
            hk3Var.y = null;
            hk3Var.z = i3;
            hk3Var.A = j4;
            hk3Var.D = 4;
            objH = ((qk3) jk3Var4).h(wh9Var5, i3, str7, hk3Var);
            if (objH == jc3Var) {
                return jc3Var;
            }
            return objH;
        }
        d26.N(obj);
        if (str.length() == 0) {
            str4 = str;
            str3 = str2;
            jk3Var2 = jk3Var;
            wh9Var2 = wh9Var;
            strB = null;
            j2 = j;
            rk3Var = new rk3(i4, j2, wh9Var2, str4, strB, str3);
            hk3Var.v = jk3Var2;
            hk3Var.w = wh9Var2;
            hk3Var.x = str4;
            hk3Var.y = str3;
            hk3Var.z = i4;
            hk3Var.A = j2;
            hk3Var.D = 2;
            qk3Var = (qk3) jk3Var2;
            if (qk3Var.i(rk3Var, hk3Var) != jc3Var) {
                wh9 wh9Var6 = wh9Var2;
                jk3Var3 = qk3Var;
                str5 = str4;
                wh9Var3 = wh9Var6;
                String str9 = str3;
                hk3Var.v = jk3Var3;
                hk3Var.w = wh9Var3;
                hk3Var.x = str5;
                hk3Var.y = null;
                hk3Var.z = i4;
                hk3Var.A = j2;
                hk3Var.D = 3;
                qk3Var2 = (qk3) jk3Var3;
                j3 = j2;
                i2 = i4;
                str6 = str5;
                wh9Var4 = wh9Var3;
                objM0 = leg.M0(hk3Var, new nk3((byte) 0, i2, j3, null, qk3Var2, wh9Var4, str9, str6), qk3Var2.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woi.a;
                }
                if (objM0 != jc3Var) {
                    i3 = i2;
                    j4 = j3;
                    jk3Var4 = qk3Var2;
                    wh9Var5 = wh9Var4;
                    str7 = str6;
                    hk3Var.v = null;
                    hk3Var.w = null;
                    hk3Var.x = null;
                    hk3Var.y = null;
                    hk3Var.z = i3;
                    hk3Var.A = j4;
                    hk3Var.D = 4;
                    objH = ((qk3) jk3Var4).h(wh9Var5, i3, str7, hk3Var);
                    if (objH == jc3Var) {
                        return objH;
                    }
                }
            }
        } else {
            hk3Var.v = jk3Var;
            hk3Var.w = wh9Var;
            hk3Var.x = str;
            str3 = str2;
            hk3Var.y = str3;
            hk3Var.z = i4;
            hk3Var.A = j;
            hk3Var.D = 1;
            qk3 qk3Var3 = (qk3) jk3Var;
            Object objH2 = qk3Var3.h(wh9Var, i4, "", hk3Var);
            if (objH2 != jc3Var) {
                jk3Var2 = qk3Var3;
                wh9Var2 = wh9Var;
                str4 = str;
                j2 = j;
                obj = objH2;
            }
        }
        return jc3Var;
        rk3 rk3Var2 = (rk3) obj;
        strB = rk3Var2 != null ? rk3Var2.b() : null;
        rk3Var = new rk3(i4, j2, wh9Var2, str4, strB, str3);
        hk3Var.v = jk3Var2;
        hk3Var.w = wh9Var2;
        hk3Var.x = str4;
        hk3Var.y = str3;
        hk3Var.z = i4;
        hk3Var.A = j2;
        hk3Var.D = 2;
        qk3Var = (qk3) jk3Var2;
        if (qk3Var.i(rk3Var, hk3Var) != jc3Var) {
            wh9 wh9Var7 = wh9Var2;
            jk3Var3 = qk3Var;
            str5 = str4;
            wh9Var3 = wh9Var7;
            String str10 = str3;
            hk3Var.v = jk3Var3;
            hk3Var.w = wh9Var3;
            hk3Var.x = str5;
            hk3Var.y = null;
            hk3Var.z = i4;
            hk3Var.A = j2;
            hk3Var.D = 3;
            qk3Var2 = (qk3) jk3Var3;
            j3 = j2;
            i2 = i4;
            str6 = str5;
            wh9Var4 = wh9Var3;
            objM0 = leg.M0(hk3Var, new nk3((byte) 0, i2, j3, null, qk3Var2, wh9Var4, str10, str6), qk3Var2.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woi.a;
            }
            if (objM0 != jc3Var) {
                i3 = i2;
                j4 = j3;
                jk3Var4 = qk3Var2;
                wh9Var5 = wh9Var4;
                str7 = str6;
                hk3Var.v = null;
                hk3Var.w = null;
                hk3Var.x = null;
                hk3Var.y = null;
                hk3Var.z = i3;
                hk3Var.A = j4;
                hk3Var.D = 4;
                objH = ((qk3) jk3Var4).h(wh9Var5, i3, str7, hk3Var);
                if (objH == jc3Var) {
                    return objH;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x0116  */
    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    static Object b(jk3 jk3Var, wh9 wh9Var, int i, String str, String str2, long j, la3 la3Var) {
        ik3 ik3Var;
        String str3;
        jk3 jk3Var2;
        wh9 wh9Var2;
        String str4;
        long j2;
        String strA;
        rk3 rk3Var;
        qk3 qk3Var;
        jk3 jk3Var3;
        String str5;
        wh9 wh9Var3;
        qk3 qk3Var2;
        long j3;
        int i2;
        String str6;
        wh9 wh9Var4;
        Object objM0;
        int i3;
        long j4;
        jk3 jk3Var4;
        wh9 wh9Var5;
        String str7;
        Object objH;
        int i4 = i;
        if (la3Var instanceof ik3) {
            ik3Var = (ik3) la3Var;
            int i5 = ik3Var.D;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ik3Var.D = i5 - Integer.MIN_VALUE;
            } else {
                ik3Var = new ik3(jk3Var, la3Var);
            }
        } else {
            ik3Var = new ik3(jk3Var, la3Var);
        }
        Object obj = ik3Var.B;
        int i6 = ik3Var.D;
        jc3 jc3Var = jc3.q;
        if (i6 != 0) {
            if (i6 == 1) {
                j2 = ik3Var.A;
                i4 = ik3Var.z;
                str3 = ik3Var.y;
                str4 = ik3Var.x;
                wh9Var2 = ik3Var.w;
                jk3Var2 = ik3Var.v;
                d26.N(obj);
            } else {
                if (i6 == 2) {
                    j2 = ik3Var.A;
                    i4 = ik3Var.z;
                    str3 = ik3Var.y;
                    str5 = ik3Var.x;
                    wh9Var3 = ik3Var.w;
                    jk3Var3 = ik3Var.v;
                    d26.N(obj);
                    String str8 = str3;
                    ik3Var.v = jk3Var3;
                    ik3Var.w = wh9Var3;
                    ik3Var.x = str5;
                    ik3Var.y = null;
                    ik3Var.z = i4;
                    ik3Var.A = j2;
                    ik3Var.D = 3;
                    qk3Var2 = (qk3) jk3Var3;
                    j3 = j2;
                    i2 = i4;
                    str6 = str5;
                    wh9Var4 = wh9Var3;
                    objM0 = leg.M0(ik3Var, new nk3((byte) 1, i2, j3, null, qk3Var2, wh9Var4, str8, str6), qk3Var2.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woi.a;
                    }
                    if (objM0 != jc3Var) {
                        i3 = i2;
                        j4 = j3;
                        jk3Var4 = qk3Var2;
                        wh9Var5 = wh9Var4;
                        str7 = str6;
                    }
                    return jc3Var;
                }
                if (i6 != 3) {
                    if (i6 == 4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = ik3Var.A;
                i3 = ik3Var.z;
                str7 = ik3Var.x;
                wh9Var5 = ik3Var.w;
                jk3Var4 = ik3Var.v;
                d26.N(obj);
            }
            ik3Var.v = null;
            ik3Var.w = null;
            ik3Var.x = null;
            ik3Var.y = null;
            ik3Var.z = i3;
            ik3Var.A = j4;
            ik3Var.D = 4;
            objH = ((qk3) jk3Var4).h(wh9Var5, i3, str7, ik3Var);
            if (objH == jc3Var) {
                return jc3Var;
            }
            return objH;
        }
        d26.N(obj);
        if (str.length() == 0) {
            str4 = str;
            str3 = str2;
            jk3Var2 = jk3Var;
            wh9Var2 = wh9Var;
            strA = null;
            j2 = j;
            rk3Var = new rk3(i4, j2, wh9Var2, str4, str3, strA);
            ik3Var.v = jk3Var2;
            ik3Var.w = wh9Var2;
            ik3Var.x = str4;
            ik3Var.y = str3;
            ik3Var.z = i4;
            ik3Var.A = j2;
            ik3Var.D = 2;
            qk3Var = (qk3) jk3Var2;
            if (qk3Var.i(rk3Var, ik3Var) != jc3Var) {
                wh9 wh9Var6 = wh9Var2;
                jk3Var3 = qk3Var;
                str5 = str4;
                wh9Var3 = wh9Var6;
                String str9 = str3;
                ik3Var.v = jk3Var3;
                ik3Var.w = wh9Var3;
                ik3Var.x = str5;
                ik3Var.y = null;
                ik3Var.z = i4;
                ik3Var.A = j2;
                ik3Var.D = 3;
                qk3Var2 = (qk3) jk3Var3;
                j3 = j2;
                i2 = i4;
                str6 = str5;
                wh9Var4 = wh9Var3;
                objM0 = leg.M0(ik3Var, new nk3((byte) 1, i2, j3, null, qk3Var2, wh9Var4, str9, str6), qk3Var2.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woi.a;
                }
                if (objM0 != jc3Var) {
                    i3 = i2;
                    j4 = j3;
                    jk3Var4 = qk3Var2;
                    wh9Var5 = wh9Var4;
                    str7 = str6;
                    ik3Var.v = null;
                    ik3Var.w = null;
                    ik3Var.x = null;
                    ik3Var.y = null;
                    ik3Var.z = i3;
                    ik3Var.A = j4;
                    ik3Var.D = 4;
                    objH = ((qk3) jk3Var4).h(wh9Var5, i3, str7, ik3Var);
                    if (objH == jc3Var) {
                        return objH;
                    }
                }
            }
        } else {
            ik3Var.v = jk3Var;
            ik3Var.w = wh9Var;
            ik3Var.x = str;
            str3 = str2;
            ik3Var.y = str3;
            ik3Var.z = i4;
            ik3Var.A = j;
            ik3Var.D = 1;
            qk3 qk3Var3 = (qk3) jk3Var;
            Object objH2 = qk3Var3.h(wh9Var, i4, "", ik3Var);
            if (objH2 != jc3Var) {
                jk3Var2 = qk3Var3;
                wh9Var2 = wh9Var;
                str4 = str;
                j2 = j;
                obj = objH2;
            }
        }
        return jc3Var;
        rk3 rk3Var2 = (rk3) obj;
        strA = rk3Var2 != null ? rk3Var2.a() : null;
        rk3Var = new rk3(i4, j2, wh9Var2, str4, str3, strA);
        ik3Var.v = jk3Var2;
        ik3Var.w = wh9Var2;
        ik3Var.x = str4;
        ik3Var.y = str3;
        ik3Var.z = i4;
        ik3Var.A = j2;
        ik3Var.D = 2;
        qk3Var = (qk3) jk3Var2;
        if (qk3Var.i(rk3Var, ik3Var) != jc3Var) {
            wh9 wh9Var7 = wh9Var2;
            jk3Var3 = qk3Var;
            str5 = str4;
            wh9Var3 = wh9Var7;
            String str10 = str3;
            ik3Var.v = jk3Var3;
            ik3Var.w = wh9Var3;
            ik3Var.x = str5;
            ik3Var.y = null;
            ik3Var.z = i4;
            ik3Var.A = j2;
            ik3Var.D = 3;
            qk3Var2 = (qk3) jk3Var3;
            j3 = j2;
            i2 = i4;
            str6 = str5;
            wh9Var4 = wh9Var3;
            objM0 = leg.M0(ik3Var, new nk3((byte) 1, i2, j3, null, qk3Var2, wh9Var4, str10, str6), qk3Var2.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woi.a;
            }
            if (objM0 != jc3Var) {
                i3 = i2;
                j4 = j3;
                jk3Var4 = qk3Var2;
                wh9Var5 = wh9Var4;
                str7 = str6;
                ik3Var.v = null;
                ik3Var.w = null;
                ik3Var.x = null;
                ik3Var.y = null;
                ik3Var.z = i3;
                ik3Var.A = j4;
                ik3Var.D = 4;
                objH = ((qk3) jk3Var4).h(wh9Var5, i3, str7, ik3Var);
                if (objH == jc3Var) {
                    return objH;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    static Object c(jk3 jk3Var, wh9 wh9Var, int i, String str, long j, la3 la3Var) {
        ek3 ek3Var;
        wh9 wh9Var2;
        String str2;
        long j2;
        jk3 jk3Var2;
        int i2;
        if (la3Var instanceof ek3) {
            ek3Var = (ek3) la3Var;
            int i3 = ek3Var.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ek3Var.C = i3 - Integer.MIN_VALUE;
            } else {
                ek3Var = new ek3(jk3Var, la3Var);
            }
        } else {
            ek3Var = new ek3(jk3Var, la3Var);
        }
        Object obj = ek3Var.A;
        int i4 = ek3Var.C;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            ek3Var.v = jk3Var;
            ek3Var.w = wh9Var;
            ek3Var.x = str;
            ek3Var.y = i;
            ek3Var.z = j;
            ek3Var.C = 1;
            qk3 qk3Var = (qk3) jk3Var;
            Object objM0 = leg.M0(ek3Var, new ok3((byte) 1, i, j, null, qk3Var, wh9Var, str), qk3Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                wh9Var2 = wh9Var;
                str2 = str;
                j2 = j;
                jk3Var2 = jk3Var;
                i2 = i;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = ek3Var.z;
        i2 = ek3Var.y;
        str2 = ek3Var.x;
        wh9Var2 = ek3Var.w;
        jk3Var2 = ek3Var.v;
        d26.N(obj);
        ek3Var.v = null;
        ek3Var.w = null;
        ek3Var.x = null;
        ek3Var.y = i2;
        ek3Var.z = j2;
        ek3Var.C = 2;
        qk3 qk3Var2 = (qk3) jk3Var2;
        Object objM1 = leg.M0(ek3Var, new lk3(qk3Var2, wh9Var2, i2, str2, null, (byte) 0), qk3Var2.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        return objM1 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    static Object d(jk3 jk3Var, wh9 wh9Var, int i, String str, long j, la3 la3Var) {
        fk3 fk3Var;
        wh9 wh9Var2;
        int i2;
        String str2;
        long j2;
        jk3 jk3Var2;
        if (la3Var instanceof fk3) {
            fk3Var = (fk3) la3Var;
            int i3 = fk3Var.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fk3Var.C = i3 - Integer.MIN_VALUE;
            } else {
                fk3Var = new fk3(jk3Var, la3Var);
            }
        } else {
            fk3Var = new fk3(jk3Var, la3Var);
        }
        Object obj = fk3Var.A;
        int i4 = fk3Var.C;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                j2 = fk3Var.z;
                i2 = fk3Var.y;
                str2 = fk3Var.x;
                wh9Var2 = fk3Var.w;
                jk3Var2 = fk3Var.v;
                d26.N(obj);
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        }
        d26.N(obj);
        fk3Var.v = jk3Var;
        fk3Var.w = wh9Var;
        fk3Var.x = str;
        fk3Var.y = i;
        fk3Var.z = j;
        fk3Var.C = 1;
        qk3 qk3Var = (qk3) jk3Var;
        Object objM0 = leg.M0(fk3Var, new nk3((byte) 1, i, j, null, qk3Var, wh9Var, null, str), qk3Var.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        if (objM0 != jc3Var) {
            wh9Var2 = wh9Var;
            i2 = i;
            str2 = str;
            j2 = j;
            jk3Var2 = qk3Var;
        }
        fk3Var.v = null;
        fk3Var.w = null;
        fk3Var.x = null;
        fk3Var.y = i2;
        fk3Var.z = j2;
        fk3Var.C = 2;
        qk3 qk3Var2 = (qk3) jk3Var2;
        Object objM1 = leg.M0(fk3Var, new lk3(qk3Var2, wh9Var2, i2, str2, null, (byte) 1), qk3Var2.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        return objM1 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    static Object e(jk3 jk3Var, wh9 wh9Var, int i, String str, long j, la3 la3Var) {
        ck3 ck3Var;
        wh9 wh9Var2;
        String str2;
        long j2;
        jk3 jk3Var2;
        int i2;
        if (la3Var instanceof ck3) {
            ck3Var = (ck3) la3Var;
            int i3 = ck3Var.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ck3Var.C = i3 - Integer.MIN_VALUE;
            } else {
                ck3Var = new ck3(jk3Var, la3Var);
            }
        } else {
            ck3Var = new ck3(jk3Var, la3Var);
        }
        Object obj = ck3Var.A;
        int i4 = ck3Var.C;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            ck3Var.v = jk3Var;
            ck3Var.w = wh9Var;
            ck3Var.x = str;
            ck3Var.y = i;
            ck3Var.z = j;
            ck3Var.C = 1;
            qk3 qk3Var = (qk3) jk3Var;
            Object objM0 = leg.M0(ck3Var, new ok3((byte) 0, i, j, null, qk3Var, wh9Var, str), qk3Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                wh9Var2 = wh9Var;
                str2 = str;
                j2 = j;
                jk3Var2 = jk3Var;
                i2 = i;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = ck3Var.z;
        i2 = ck3Var.y;
        str2 = ck3Var.x;
        wh9Var2 = ck3Var.w;
        jk3Var2 = ck3Var.v;
        d26.N(obj);
        ck3Var.v = null;
        ck3Var.w = null;
        ck3Var.x = null;
        ck3Var.y = i2;
        ck3Var.z = j2;
        ck3Var.C = 2;
        qk3 qk3Var2 = (qk3) jk3Var2;
        Object objM1 = leg.M0(ck3Var, new lk3(qk3Var2, wh9Var2, i2, str2, null, (byte) 0), qk3Var2.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        return objM1 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    static Object f(jk3 jk3Var, wh9 wh9Var, int i, String str, long j, la3 la3Var) {
        dk3 dk3Var;
        wh9 wh9Var2;
        int i2;
        String str2;
        long j2;
        jk3 jk3Var2;
        if (la3Var instanceof dk3) {
            dk3Var = (dk3) la3Var;
            int i3 = dk3Var.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dk3Var.C = i3 - Integer.MIN_VALUE;
            } else {
                dk3Var = new dk3(jk3Var, la3Var);
            }
        } else {
            dk3Var = new dk3(jk3Var, la3Var);
        }
        Object obj = dk3Var.A;
        int i4 = dk3Var.C;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                j2 = dk3Var.z;
                i2 = dk3Var.y;
                str2 = dk3Var.x;
                wh9Var2 = dk3Var.w;
                jk3Var2 = dk3Var.v;
                d26.N(obj);
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        }
        d26.N(obj);
        dk3Var.v = jk3Var;
        dk3Var.w = wh9Var;
        dk3Var.x = str;
        dk3Var.y = i;
        dk3Var.z = j;
        dk3Var.C = 1;
        qk3 qk3Var = (qk3) jk3Var;
        Object objM0 = leg.M0(dk3Var, new nk3((byte) 0, i, j, null, qk3Var, wh9Var, null, str), qk3Var.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        if (objM0 != jc3Var) {
            wh9Var2 = wh9Var;
            i2 = i;
            str2 = str;
            j2 = j;
            jk3Var2 = qk3Var;
        }
        dk3Var.v = null;
        dk3Var.w = null;
        dk3Var.x = null;
        dk3Var.y = i2;
        dk3Var.z = j2;
        dk3Var.C = 2;
        qk3 qk3Var2 = (qk3) jk3Var2;
        Object objM1 = leg.M0(dk3Var, new lk3(qk3Var2, wh9Var2, i2, str2, null, (byte) 1), qk3Var2.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        return objM1 == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x007d A[REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b4 -> B:21:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0146 -> B:48:0x0148). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0150 -> B:21:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    static java.lang.Object g(defpackage.jk3 r25, java.util.ArrayList r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk3.g(jk3, java.util.ArrayList, la3):java.lang.Object");
    }
}
