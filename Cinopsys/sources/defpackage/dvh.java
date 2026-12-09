package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dvh implements xq2 {
    public final b2i q;
    public final obi t;
    public final wuh u;
    public final i9a v;
    public final rg5 w;
    public final f42 x;
    public final rg5 y;

    public dvh(b2i b2iVar, obi obiVar, wuh wuhVar, i9a i9aVar) {
        b2iVar.getClass();
        obiVar.getClass();
        wuhVar.getClass();
        i9aVar.getClass();
        this.q = b2iVar;
        this.t = obiVar;
        this.u = wuhVar;
        this.v = i9aVar;
        this.w = wuhVar.o;
        this.x = wuhVar.q;
        this.y = wuhVar.p;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ad, code lost:
    
        if (r7 == r1) goto L38;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(defpackage.mr2 r6, defpackage.ja3 r7) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dvh.A(mr2, ja3):java.lang.Object");
    }

    @Override // defpackage.xq2
    public final boolean E() {
        return true;
    }

    @Override // defpackage.xq2
    public final boolean H() {
        return true;
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return this.y;
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return this.u.l(ythVar.d(), str, z, null, iiVar);
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return this.u.o(ythVar.d(), str, z, null, false, ojgVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) {
        bvh bvhVar;
        if (ja3Var instanceof bvh) {
            bvhVar = (bvh) ja3Var;
            int i = bvhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvhVar.x = i - Integer.MIN_VALUE;
            } else {
                bvhVar = new bvh(this, (la3) ja3Var);
            }
        } else {
            bvhVar = new bvh(this, (la3) ja3Var);
        }
        Object objK = bvhVar.v;
        int i2 = bvhVar.x;
        if (i2 == 0) {
            d26.N(objK);
            bvhVar.x = 1;
            objK = this.u.k(j, iycVar, bvhVar);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objK);
        }
        return Boolean.valueOf(objK instanceof nq2);
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return this.x;
    }

    @Override // defpackage.xq2
    public final Object T(yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return this.u.o(ythVar.d(), str, z, euhVar, !e77.i(euhVar, ythVar.c()), (la3) ja3Var);
    }

    @Override // defpackage.xq2
    public final boolean Y() {
        this.v.getClass();
        return !xcg.X0("tSV0EBLAAZzb38nmM9zsSRahH9BTCDKQa67HpwTJEB92oFLOunJCkoLCsTO9Gwdv");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) {
        cvh cvhVar;
        if (ja3Var instanceof cvh) {
            cvhVar = (cvh) ja3Var;
            int i = cvhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvhVar.x = i - Integer.MIN_VALUE;
            } else {
                cvhVar = new cvh(this, (la3) ja3Var);
            }
        } else {
            cvhVar = new cvh(this, (la3) ja3Var);
        }
        Object objN = cvhVar.v;
        int i2 = cvhVar.x;
        if (i2 == 0) {
            d26.N(objN);
            cvhVar.x = 1;
            objN = this.u.n(j, cvhVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objN);
        }
        return Boolean.valueOf(objN instanceof nq2);
    }

    @Override // defpackage.xq2
    public final Object b0(yth ythVar, ja3 ja3Var) {
        return this.u.b(ythVar.d(), (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x0110  */
    /* JADX WARN: Code duplicated, block: B:46:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r10v2, types: [euh, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [euh, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // defpackage.xq2
    public final Object d(mr2 mr2Var, String str, boolean z, euh euhVar, ja3 ja3Var) {
        yuh yuhVar;
        String str2;
        boolean z2;
        euh euhVar2;
        ?? r10;
        Integer num;
        Object objA;
        ?? r11;
        Integer num2;
        Object objA2;
        if (ja3Var instanceof yuh) {
            yuhVar = (yuh) ja3Var;
            int i = yuhVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                yuhVar.A = i - Integer.MIN_VALUE;
            } else {
                yuhVar = new yuh(this, (la3) ja3Var);
            }
        } else {
            yuhVar = new yuh(this, (la3) ja3Var);
        }
        yuh yuhVar2 = yuhVar;
        Object objE = yuhVar2.y;
        int i2 = yuhVar2.A;
        wuh wuhVar = this.u;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objE);
                if (mr2Var instanceof ir2) {
                    String strA = ((ir2) mr2Var).a();
                    yuhVar2.v = null;
                    yuhVar2.w = null;
                    yuhVar2.x = z;
                    yuhVar2.A = 1;
                    wuhVar.getClass();
                    Object objA3 = wuhVar.a(new rp2(strA), str, z, euhVar, yuhVar2);
                    if (objA3 != jc3Var) {
                        return objA3;
                    }
                } else {
                    str2 = str;
                    Object obj = null;
                    z2 = z;
                    euhVar2 = euhVar;
                    if (mr2Var instanceof kr2) {
                        String strA2 = ((kr2) mr2Var).a();
                        yuhVar2.v = null;
                        yuhVar2.w = null;
                        yuhVar2.x = z2;
                        yuhVar2.A = 2;
                        wuhVar.getClass();
                        Object objA4 = wuhVar.a(new tp2(strA2), str2, z2, euhVar2, yuhVar2);
                        if (objA4 != jc3Var) {
                            return objA4;
                        }
                    } else if (mr2Var instanceof jr2) {
                        jr2 jr2Var = (jr2) mr2Var;
                        String strC = jr2Var.c();
                        int iB = jr2Var.b();
                        yuhVar2.v = str2;
                        yuhVar2.w = euhVar2;
                        yuhVar2.x = z2;
                        yuhVar2.A = 3;
                        objE = wuhVar.h(iB, yuhVar2, strC);
                        r10 = obj;
                        if (objE != jc3Var) {
                            num = (Integer) objE;
                            if (num != null) {
                                return new mq2("comment_error_not_found");
                            }
                            String strValueOf = String.valueOf(num.intValue());
                            yuhVar2.v = r10;
                            yuhVar2.w = r10;
                            yuhVar2.x = z2;
                            yuhVar2.A = 4;
                            wuhVar.getClass();
                            objA = wuhVar.a(new sp2(strValueOf), str2, z2, euhVar2, yuhVar2);
                            if (objA != jc3Var) {
                                return objA;
                            }
                        }
                    } else if (mr2Var instanceof hr2) {
                        hr2 hr2Var = (hr2) mr2Var;
                        String strD = hr2Var.d();
                        int iC = hr2Var.c();
                        int iB2 = hr2Var.b();
                        yuhVar2.v = str2;
                        yuhVar2.w = euhVar2;
                        yuhVar2.x = z2;
                        yuhVar2.A = 5;
                        objE = wuhVar.e(iC, iB2, yuhVar2, strD);
                        r11 = obj;
                        if (objE != jc3Var) {
                            num2 = (Integer) objE;
                            if (num2 != null) {
                                return new mq2("comment_error_not_found");
                            }
                            String strValueOf2 = String.valueOf(num2.intValue());
                            yuhVar2.v = r11;
                            yuhVar2.w = r11;
                            yuhVar2.x = z2;
                            yuhVar2.A = 6;
                            wuhVar.getClass();
                            objA2 = wuhVar.a(new pp2(strValueOf2), str2, z2, euhVar2, yuhVar2);
                            if (objA2 != jc3Var) {
                                return objA2;
                            }
                        }
                    } else {
                        if (!(mr2Var instanceof lr2)) {
                            qp3.c();
                            return null;
                        }
                        lr2 lr2Var = (lr2) mr2Var;
                        qp2 qp2Var = new qp2(lr2Var.a(), lr2Var.b());
                        yuhVar2.v = null;
                        yuhVar2.w = null;
                        yuhVar2.x = z2;
                        yuhVar2.A = 7;
                        Object objA5 = this.u.a(qp2Var, str2, z2, euhVar2, yuhVar2);
                        if (objA5 != jc3Var) {
                            return objA5;
                        }
                    }
                }
                return jc3Var;
            case 1:
            case 2:
            case 4:
            case 6:
            case 7:
                d26.N(objE);
                return objE;
            case 3:
                boolean z3 = yuhVar2.x;
                euh euhVar3 = yuhVar2.w;
                String str3 = yuhVar2.v;
                d26.N(objE);
                str2 = str3;
                r10 = 0;
                z2 = z3;
                euhVar2 = euhVar3;
                num = (Integer) objE;
                if (num != null) {
                    return new mq2("comment_error_not_found");
                }
                String strValueOf3 = String.valueOf(num.intValue());
                yuhVar2.v = r10;
                yuhVar2.w = r10;
                yuhVar2.x = z2;
                yuhVar2.A = 4;
                wuhVar.getClass();
                objA = wuhVar.a(new sp2(strValueOf3), str2, z2, euhVar2, yuhVar2);
                if (objA != jc3Var) {
                    return objA;
                }
                return jc3Var;
            case 5:
                boolean z4 = yuhVar2.x;
                euh euhVar4 = yuhVar2.w;
                String str4 = yuhVar2.v;
                d26.N(objE);
                str2 = str4;
                r11 = 0;
                z2 = z4;
                euhVar2 = euhVar4;
                num2 = (Integer) objE;
                if (num2 != null) {
                    return new mq2("comment_error_not_found");
                }
                String strValueOf4 = String.valueOf(num2.intValue());
                yuhVar2.v = r11;
                yuhVar2.w = r11;
                yuhVar2.x = z2;
                yuhVar2.A = 6;
                wuhVar.getClass();
                objA2 = wuhVar.a(new pp2(strValueOf4), str2, z2, euhVar2, yuhVar2);
                if (objA2 != jc3Var) {
                    return objA2;
                }
                return jc3Var;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    @Override // defpackage.xq2
    public final Object f(yth ythVar, String str, boolean z, euh euhVar, ii iiVar) {
        return this.u.l(ythVar.d(), str, z, euhVar, iiVar);
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        return d(mr2Var, str, z, null, iiVar);
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        return this.u.g(j, vu2Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (r15 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r15 != r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        if (r15 != r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r15 != r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ea, code lost:
    
        if (r15 == r0) goto L47;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.mr2 r11, java.lang.String r12, int r13, java.lang.String r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dvh.r(mr2, java.lang.String, int, java.lang.String, la3):java.lang.Object");
    }

    @Override // defpackage.xq2
    public final Object s(long j, la3 la3Var) {
        return this.u.d(j, 1, la3Var);
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return this.w;
    }
}
