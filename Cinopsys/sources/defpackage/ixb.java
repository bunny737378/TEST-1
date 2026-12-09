package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ixb {
    public final wv0 a;
    public final z6c b;
    public final cd9 c;
    public final l0f d;
    public final vc8 e;
    public final mv9 f;
    public final ate g;
    public final wu4 h;
    public final ok2 i;
    public final qb9 j;
    public final gui k;
    public final zi8 l;
    public final ew0 m;
    public final l5g n;
    public final rg5 o;
    public final f42 p;
    public final ph5 q;
    public final f42 r;
    public final c83 s;

    public ixb(wv0 wv0Var, z6c z6cVar, cd9 cd9Var, l0f l0fVar, vc8 vc8Var, mv9 mv9Var, ate ateVar, wu4 wu4Var, ok2 ok2Var, qb9 qb9Var, gui guiVar, zi8 zi8Var, ew0 ew0Var) {
        wv0Var.getClass();
        z6cVar.getClass();
        cd9Var.getClass();
        l0fVar.getClass();
        vc8Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        wu4Var.getClass();
        ok2Var.getClass();
        qb9Var.getClass();
        guiVar.getClass();
        ew0Var.getClass();
        this.a = wv0Var;
        this.b = z6cVar;
        this.c = cd9Var;
        this.d = l0fVar;
        this.e = vc8Var;
        this.f = mv9Var;
        this.g = ateVar;
        this.h = wu4Var;
        this.i = ok2Var;
        this.j = qb9Var;
        this.k = guiVar;
        this.l = zi8Var;
        this.m = ew0Var;
        l5g l5gVarC = ew0Var.c(wv0Var);
        this.n = l5gVarC;
        ja3 ja3Var = null;
        byte b = 7;
        rg5 rg5VarA0 = leg.a0(new ph5(new ba0(new ij0(this, ja3Var, b), (byte) 11), this, (byte) 6));
        this.o = rg5VarA0;
        byte b2 = 0;
        f42 f42VarB = di5.b(rg5VarA0, new fxb(ja3Var, this, b2));
        this.p = f42VarB;
        byte b3 = 1;
        this.q = bv3.p(di5.b(new ba0(wv0Var, b), new fxb(ja3Var, this, b3)), f42VarB, l5gVarC, new pi8(4, ja3Var, b3));
        this.r = di5.b(new ba0(wv0Var, b), new fxb(ja3Var, this, (byte) 2));
        this.s = new c83(vc8Var.e, l5gVarC, new pwb(3, ja3Var, b2), b3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        qwb qwbVar;
        if (la3Var instanceof qwb) {
            qwbVar = (qwb) la3Var;
            int i = qwbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qwbVar.x = i - Integer.MIN_VALUE;
            } else {
                qwbVar = new qwb(this, la3Var);
            }
        } else {
            qwbVar = new qwb(this, la3Var);
        }
        Object obj = qwbVar.v;
        int i2 = qwbVar.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        xyb xybVarF = f();
        qwbVar.x = 1;
        Object objR = xybVarF.r(str, qwbVar);
        jc3 jc3Var = jc3.q;
        return objR == jc3Var ? jc3Var : objR;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb A[PHI: r0
      0x00eb: PHI (r0v13 java.lang.String) = (r0v12 java.lang.String), (r0v17 java.lang.String) binds: [B:49:0x00e3, B:51:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(ja3 ja3Var) {
        rwb rwbVar;
        nui nuiVar;
        Object objV;
        Object objV2;
        nui nuiVar2;
        Object objV3;
        nui nuiVar3;
        String str;
        Object objV4;
        nui nuiVar4;
        String strB;
        String str2;
        String strD;
        String str3;
        String str4;
        String strA;
        if (ja3Var instanceof rwb) {
            rwbVar = (rwb) ja3Var;
            int i = rwbVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                rwbVar.z = i - Integer.MIN_VALUE;
            } else {
                rwbVar = new rwb(this, ja3Var);
            }
        } else {
            rwbVar = new rwb(this, ja3Var);
        }
        Object objU = rwbVar.x;
        int i2 = rwbVar.z;
        vc8 vc8Var = this.e;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objU);
            xyb xybVarF = f();
            rwbVar.z = 1;
            objU = xybVarF.u(rwbVar);
            if (objU != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    nuiVar3 = (nui) rwbVar.w;
                    d26.N(objU);
                    return q6e.X(nuiVar3, (rui) objU);
                }
                if (i2 == 4) {
                    nuiVar2 = rwbVar.v;
                    d26.N(objU);
                    str = (String) objU;
                    cc8 cc8Var = vc8Var.f;
                    rwbVar.v = nuiVar2;
                    rwbVar.w = str;
                    rwbVar.z = 5;
                    objV4 = bf3.v(cc8Var, rwbVar);
                    if (objV4 != jc3Var) {
                        nuiVar4 = nuiVar2;
                        strB = str;
                        objU = objV4;
                    }
                    return jc3Var;
                }
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                strB = (String) rwbVar.w;
                nuiVar4 = rwbVar.v;
                d26.N(objU);
                str2 = (String) objU;
                if (strB != null && str2 == null) {
                    return nuiVar4;
                }
                if (nuiVar4 != null) {
                    strD = nuiVar4.d();
                } else {
                    strD = null;
                }
                if (strB != null) {
                    str3 = strB;
                } else if (nuiVar4 != null) {
                    strB = nuiVar4.b();
                    str3 = strB;
                } else {
                    str3 = null;
                }
                if (str2 == null) {
                    if (nuiVar4 != null) {
                        strA = nuiVar4.a();
                    } else {
                        str4 = null;
                    }
                    return new nui(strD, str3, str4, nuiVar4 != null ? nuiVar4.e() : null, (String) null, (String) null, (String) null, false, 496);
                }
                strA = ck7.I(str2);
                str4 = strA;
                return new nui(strD, str3, str4, nuiVar4 != null ? nuiVar4.e() : null, (String) null, (String) null, (String) null, false, 496);
            }
            nui nuiVar5 = rwbVar.v;
            d26.N(objU);
            objV = objU;
            nuiVar = nuiVar5;
            if (((Boolean) objV).booleanValue()) {
                pc8 pc8Var = vc8Var.e;
                rwbVar.v = nuiVar;
                rwbVar.z = 4;
                objV2 = bf3.v(pc8Var, rwbVar);
                if (objV2 != jc3Var) {
                    nui nuiVar6 = nuiVar;
                    objU = objV2;
                    nuiVar2 = nuiVar6;
                    str = (String) objU;
                    cc8 cc8Var2 = vc8Var.f;
                    rwbVar.v = nuiVar2;
                    rwbVar.w = str;
                    rwbVar.z = 5;
                    objV4 = bf3.v(cc8Var2, rwbVar);
                    if (objV4 != jc3Var) {
                        nuiVar4 = nuiVar2;
                        strB = str;
                        objU = objV4;
                        str2 = (String) objU;
                        if (strB != null) {
                        }
                        if (nuiVar4 != null) {
                            strD = nuiVar4.d();
                        } else {
                            strD = null;
                        }
                        if (strB != null) {
                            str3 = strB;
                        } else if (nuiVar4 != null) {
                            strB = nuiVar4.b();
                            str3 = strB;
                        } else {
                            str3 = null;
                        }
                        if (str2 == null) {
                            if (nuiVar4 != null) {
                                strA = nuiVar4.a();
                            } else {
                                str4 = null;
                            }
                            return new nui(strD, str3, str4, nuiVar4 != null ? nuiVar4.e() : null, (String) null, (String) null, (String) null, false, 496);
                        }
                        strA = ck7.I(str2);
                        str4 = strA;
                        return new nui(strD, str3, str4, nuiVar4 != null ? nuiVar4.e() : null, (String) null, (String) null, (String) null, false, 496);
                    }
                }
            } else {
                if (nuiVar != null) {
                    return null;
                }
                c83 c83VarA = this.k.a();
                rwbVar.v = null;
                rwbVar.w = nuiVar;
                rwbVar.z = 3;
                objV3 = bf3.v(c83VarA, rwbVar);
                if (objV3 != jc3Var) {
                    nui nuiVar7 = nuiVar;
                    objU = objV3;
                    nuiVar3 = nuiVar7;
                    return q6e.X(nuiVar3, (rui) objU);
                }
            }
            return jc3Var;
        }
        d26.N(objU);
        nuiVar = (nui) objU;
        rwbVar.v = nuiVar;
        rwbVar.z = 2;
        objV = bf3.v(this.n, rwbVar);
        if (objV != jc3Var) {
            if (((Boolean) objV).booleanValue()) {
                pc8 pc8Var2 = vc8Var.e;
                rwbVar.v = nuiVar;
                rwbVar.z = 4;
                objV2 = bf3.v(pc8Var2, rwbVar);
                if (objV2 != jc3Var) {
                    nui nuiVar8 = nuiVar;
                    objU = objV2;
                    nuiVar2 = nuiVar8;
                    str = (String) objU;
                    cc8 cc8Var3 = vc8Var.f;
                    rwbVar.v = nuiVar2;
                    rwbVar.w = str;
                    rwbVar.z = 5;
                    objV4 = bf3.v(cc8Var3, rwbVar);
                    if (objV4 != jc3Var) {
                        nuiVar4 = nuiVar2;
                        strB = str;
                        objU = objV4;
                        str2 = (String) objU;
                        if (strB != null) {
                        }
                        if (nuiVar4 != null) {
                            strD = nuiVar4.d();
                        } else {
                            strD = null;
                        }
                        if (strB != null) {
                            str3 = strB;
                        } else if (nuiVar4 != null) {
                            strB = nuiVar4.b();
                            str3 = strB;
                        } else {
                            str3 = null;
                        }
                        if (str2 == null) {
                            if (nuiVar4 != null) {
                                strA = nuiVar4.a();
                            } else {
                                str4 = null;
                            }
                            return new nui(strD, str3, str4, nuiVar4 != null ? nuiVar4.e() : null, (String) null, (String) null, (String) null, false, 496);
                        }
                        strA = ck7.I(str2);
                        str4 = strA;
                        return new nui(strD, str3, str4, nuiVar4 != null ? nuiVar4.e() : null, (String) null, (String) null, (String) null, false, 496);
                    }
                }
            } else {
                if (nuiVar != null) {
                    return null;
                }
                c83 c83VarA2 = this.k.a();
                rwbVar.v = null;
                rwbVar.w = nuiVar;
                rwbVar.z = 3;
                objV3 = bf3.v(c83VarA2, rwbVar);
                if (objV3 != jc3Var) {
                    nui nuiVar9 = nuiVar;
                    objU = objV3;
                    nuiVar3 = nuiVar9;
                    return q6e.X(nuiVar3, (rui) objU);
                }
            }
        }
        return jc3Var;
    }

    public final cxb c(boolean z) {
        z6c z6cVar = this.b;
        return new cxb(di5.b(new ba0(z6cVar.a, (byte) 7), new y6c(null, z6cVar, (byte) 2)), z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(la3 la3Var) {
        dxb dxbVar;
        Object objI;
        nui nuiVar;
        if (la3Var instanceof dxb) {
            dxbVar = (dxb) la3Var;
            int i = dxbVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxbVar.y = i - Integer.MIN_VALUE;
            } else {
                dxbVar = new dxb(this, la3Var);
            }
        } else {
            dxbVar = new dxb(this, la3Var);
        }
        Object obj = dxbVar.w;
        int i2 = dxbVar.y;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            xyb xybVarF = f();
            dxbVar.y = 1;
            objI = xybVarF.i(dxbVar);
            if (objI != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(obj);
            objI = ((dcd) obj).q;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nuiVar = dxbVar.v;
            d26.N(obj);
        }
        return q6e.X(nuiVar, (rui) obj);
        if (objI instanceof acd) {
            return objI;
        }
        nui nuiVar2 = (nui) objI;
        c83 c83VarA = this.k.a();
        dxbVar.v = nuiVar2;
        dxbVar.y = 2;
        Object objV = bf3.v(c83VarA, dxbVar);
        if (objV != jc3Var) {
            obj = objV;
            nuiVar = nuiVar2;
            return q6e.X(nuiVar, (rui) obj);
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        exb exbVar;
        if (la3Var instanceof exb) {
            exbVar = (exb) la3Var;
            int i = exbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                exbVar.x = i - Integer.MIN_VALUE;
            } else {
                exbVar = new exb(this, la3Var);
            }
        } else {
            exbVar = new exb(this, la3Var);
        }
        Object obj = exbVar.v;
        int i2 = exbVar.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        xyb xybVarF = f();
        exbVar.x = 1;
        Object objP = xybVarF.p(str, exbVar);
        jc3 jc3Var = jc3.q;
        return objP == jc3Var ? jc3Var : objP;
    }

    public final xyb f() {
        zi8 zi8Var = this.l;
        wv0 wv0Var = this.a;
        xyb xybVar = (xyb) zi8Var.get(wv0Var);
        if (xybVar != null) {
            return xybVar;
        }
        qp3.i("No ProfileSource bound for active backend ", wv0Var);
        return null;
    }
}
