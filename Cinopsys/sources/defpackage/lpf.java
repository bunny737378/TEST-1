package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class lpf {
    public static final long h;
    public static final /* synthetic */ int i = 0;
    public final jhh a;
    public final ajh b;
    public final ate c;
    public final mv9 d;
    public final h4d e;
    public final yia f;
    public final ef8 g;

    static {
        xw2 xw2Var = uk4.t;
        h = uk4.d(bki.d0(7, yk4.DAYS));
    }

    public lpf(jhh jhhVar, ajh ajhVar, ate ateVar, mv9 mv9Var, h4d h4dVar, yia yiaVar) {
        jhhVar.getClass();
        ajhVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        h4dVar.getClass();
        yiaVar.getClass();
        this.a = jhhVar;
        this.b = ajhVar;
        this.c = ateVar;
        this.d = mv9Var;
        this.e = h4dVar;
        this.f = yiaVar;
        this.g = new ef8("SimklTmdbExtras");
    }

    public static Object b(bbd bbdVar, ih0 ih0Var, gt5 gt5Var, gt5 gt5Var2, la3 la3Var) {
        boolean z = bbdVar instanceof zad;
        woi woiVar = woi.a;
        if (z) {
            int iOrdinal = ((zad) bbdVar).a().ordinal();
            if (iOrdinal == 0) {
                ih0Var.c().addAndGet(1);
                return woiVar;
            }
            if (iOrdinal == 1) {
                ih0Var.h().addAndGet(1);
                return woiVar;
            }
            if (iOrdinal == 2) {
                ih0Var.d().addAndGet(1);
                return woiVar;
            }
            qp3.c();
            return null;
        }
        boolean zI = e77.i(bbdVar, yad.a);
        jc3 jc3Var = jc3.q;
        if (zI) {
            Object objJ = gt5Var.j(la3Var);
            if (objJ == jc3Var) {
                return objJ;
            }
        } else {
            if (!e77.i(bbdVar, abd.a)) {
                qp3.c();
                return null;
            }
            ih0Var.g().addAndGet(1);
            Object objJ2 = gt5Var2.j(la3Var);
            if (objJ2 == jc3Var) {
                return objJ2;
            }
        }
        return woiVar;
    }

    public static /* synthetic */ Object c(bbd bbdVar, ih0 ih0Var, gt5 gt5Var, la3 la3Var) {
        return b(bbdVar, ih0Var, gt5Var, new brd(), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final Object a(ih0 ih0Var, String str, gt5 gt5Var, la3 la3Var) {
        zof zofVar;
        if (la3Var instanceof zof) {
            zofVar = (zof) la3Var;
            int i2 = zofVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zofVar.z = i2 - Integer.MIN_VALUE;
            } else {
                zofVar = new zof(this, la3Var);
            }
        } else {
            zofVar = new zof(this, la3Var);
        }
        Object obj = zofVar.x;
        int i3 = zofVar.z;
        try {
            if (i3 == 0) {
                d26.N(obj);
                zofVar.v = ih0Var;
                zofVar.w = str;
                zofVar.z = 1;
                Object objJ = gt5Var.j(zofVar);
                jc3 jc3Var = jc3.q;
                this = objJ;
                ih0Var = jc3Var;
                if (objJ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = zofVar.w;
                ih0 ih0Var2 = zofVar.v;
                d26.N(obj);
                this = this;
                ih0Var = ih0Var2;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            ih0Var.g().addAndGet(1);
            leg.X0(this.g.a, null, cg5.n("extras item failed (", str, "): ", e2.getMessage()), false);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(la3 la3Var) {
        apf apfVar;
        long jA;
        long jA2;
        mv9 mv9Var;
        String str;
        String str2;
        if (la3Var instanceof apf) {
            apfVar = (apf) la3Var;
            int i2 = apfVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                apfVar.B = i2 - Integer.MIN_VALUE;
            } else {
                apfVar = new apf(this, la3Var);
            }
        } else {
            apfVar = new apf(this, la3Var);
        }
        Object objM0 = apfVar.z;
        int i3 = apfVar.B;
        byte b = 0;
        h4d h4dVar = this.e;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i3 != 0) {
            if (i3 == 1) {
                jA2 = apfVar.y;
                jA = apfVar.x;
                mv9Var = apfVar.w;
                str = apfVar.v;
                d26.N(objM0);
            } else {
                if (i3 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = apfVar.v;
                d26.N(objM0);
            }
            List list = (List) objM0;
            list.size();
            return new z25(ql2.D1(list), new cpf(this, str2, ja3Var, b));
        }
        d26.N(objM0);
        String strH = this.a.h();
        jA = gu3.A() - h4dVar.c();
        jA2 = gu3.A() - h4dVar.b();
        apfVar.v = strH;
        mv9Var = this.d;
        apfVar.w = mv9Var;
        apfVar.x = jA;
        apfVar.y = jA2;
        apfVar.B = 1;
        Object objV = bf3.v(this.f.j, apfVar);
        if (objV != jc3Var) {
            str = strH;
            objM0 = objV;
        }
        return jc3Var;
        long j = jA2;
        long j2 = jA;
        boolean zBooleanValue = ((Boolean) objM0).booleanValue();
        long jA3 = gu3.A() - h4dVar.a();
        apfVar.v = str;
        apfVar.w = null;
        apfVar.B = 2;
        objM0 = leg.M0(apfVar, new zu9(zBooleanValue, jA3, j, j2, null, (byte) 0), mv9Var.a, true, false);
        if (objM0 != jc3Var) {
            str2 = str;
            List list2 = (List) objM0;
            list2.size();
            return new z25(ql2.D1(list2), new cpf(this, str2, ja3Var, b));
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(la3 la3Var) {
        dpf dpfVar;
        long jA;
        long jA2;
        ate ateVar;
        String str;
        String str2;
        if (la3Var instanceof dpf) {
            dpfVar = (dpf) la3Var;
            int i2 = dpfVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dpfVar.B = i2 - Integer.MIN_VALUE;
            } else {
                dpfVar = new dpf(this, la3Var);
            }
        } else {
            dpfVar = new dpf(this, la3Var);
        }
        Object objM0 = dpfVar.z;
        int i3 = dpfVar.B;
        h4d h4dVar = this.e;
        ja3 ja3Var = null;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        if (i3 != 0) {
            if (i3 == 1) {
                jA2 = dpfVar.y;
                jA = dpfVar.x;
                ateVar = dpfVar.w;
                str = dpfVar.v;
                d26.N(objM0);
            } else {
                if (i3 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = dpfVar.v;
                d26.N(objM0);
            }
            List list = (List) objM0;
            list.size();
            return new z25(ql2.D1(list), new cpf(this, str2, ja3Var, b));
        }
        d26.N(objM0);
        String strH = this.a.h();
        jA = gu3.A() - h4dVar.c();
        jA2 = gu3.A() - h4dVar.b();
        dpfVar.v = strH;
        ateVar = this.c;
        dpfVar.w = ateVar;
        dpfVar.x = jA;
        dpfVar.y = jA2;
        dpfVar.B = 1;
        Object objV = bf3.v(this.f.j, dpfVar);
        if (objV != jc3Var) {
            str = strH;
            objM0 = objV;
        }
        return jc3Var;
        long j = jA2;
        long j2 = jA;
        boolean zBooleanValue = ((Boolean) objM0).booleanValue();
        long jA3 = gu3.A() - h4dVar.a();
        dpfVar.v = str;
        dpfVar.w = null;
        dpfVar.B = 2;
        objM0 = leg.M0(dpfVar, new zu9(zBooleanValue, jA3, j, j2, null, (byte) 1), ateVar.a, true, false);
        if (objM0 != jc3Var) {
            str2 = str;
            List list2 = (List) objM0;
            list2.size();
            return new z25(ql2.D1(list2), new cpf(this, str2, ja3Var, b));
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object f(String str, String str2, ih0 ih0Var, la3 la3Var) {
        epf epfVar;
        String str3;
        String str4;
        ih0 ih0Var2;
        p0a p0aVar;
        Object objC;
        String str5;
        if (la3Var instanceof epf) {
            epfVar = (epf) la3Var;
            int i2 = epfVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                epfVar.B = i2 - Integer.MIN_VALUE;
            } else {
                epfVar = new epf(this, la3Var);
            }
        } else {
            epfVar = new epf(this, la3Var);
        }
        epf epfVar2 = epfVar;
        Object obj = epfVar2.z;
        int i3 = epfVar2.B;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            epfVar2.v = str;
            epfVar2.w = str2;
            epfVar2.x = ih0Var;
            epfVar2.B = 1;
            Object objM0 = leg.M0(epfVar2, new kb8(str, ja3Var, (byte) 11), this.d.a, true, false);
            if (objM0 != jc3Var) {
                str3 = str;
                str4 = str2;
                ih0Var2 = ih0Var;
                obj = objM0;
            }
        }
        if (i3 == 1) {
            ih0Var2 = epfVar2.x;
            String str6 = epfVar2.w;
            String str7 = epfVar2.v;
            d26.N(obj);
            str4 = str6;
            str3 = str7;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p0a p0aVar2 = epfVar2.y;
            ih0 ih0Var3 = epfVar2.x;
            str5 = epfVar2.v;
            d26.N(obj);
            p0aVar = p0aVar2;
            ih0Var2 = ih0Var3;
            objC = obj;
        }
        bbd bbdVar = (bbd) objC;
        ih0 ih0Var4 = ih0Var2;
        bt4 bt4Var = new bt4(p0aVar, this, ih0Var4, str5, null, (byte) 8);
        epfVar2.v = null;
        epfVar2.w = null;
        epfVar2.x = null;
        epfVar2.y = null;
        epfVar2.B = 3;
        return c(bbdVar, ih0Var4, bt4Var, epfVar2) == jc3Var ? jc3Var : woiVar;
        p0aVar = (p0a) obj;
        if (p0aVar != null) {
            Integer numB = p0aVar.b();
            String strA = p0aVar.a();
            epfVar2.v = str3;
            epfVar2.w = null;
            epfVar2.x = ih0Var2;
            epfVar2.y = p0aVar;
            epfVar2.B = 2;
            objC = this.b.c(epfVar2, numB, str3, strA, str4);
            if (objC != jc3Var) {
                str5 = str3;
                bbd bbdVar2 = (bbd) objC;
                ih0 ih0Var5 = ih0Var2;
                bt4 bt4Var2 = new bt4(p0aVar, this, ih0Var5, str5, null, (byte) 8);
                epfVar2.v = null;
                epfVar2.w = null;
                epfVar2.x = null;
                epfVar2.y = null;
                epfVar2.B = 3;
                if (c(bbdVar2, ih0Var5, bt4Var2, epfVar2) == jc3Var) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object g(String str, String str2, ih0 ih0Var, la3 la3Var) {
        fpf fpfVar;
        String str3;
        String str4;
        ih0 ih0Var2;
        dze dzeVar;
        Object objD;
        String str5;
        if (la3Var instanceof fpf) {
            fpfVar = (fpf) la3Var;
            int i2 = fpfVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fpfVar.B = i2 - Integer.MIN_VALUE;
            } else {
                fpfVar = new fpf(this, la3Var);
            }
        } else {
            fpfVar = new fpf(this, la3Var);
        }
        fpf fpfVar2 = fpfVar;
        Object obj = fpfVar2.z;
        int i3 = fpfVar2.B;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            fpfVar2.v = str;
            fpfVar2.w = str2;
            fpfVar2.x = ih0Var;
            fpfVar2.B = 1;
            Object objM0 = leg.M0(fpfVar2, new sse(str, ja3Var, (byte) 0), this.c.a, true, false);
            if (objM0 != jc3Var) {
                str3 = str;
                str4 = str2;
                ih0Var2 = ih0Var;
                obj = objM0;
            }
        }
        if (i3 == 1) {
            ih0Var2 = fpfVar2.x;
            String str6 = fpfVar2.w;
            String str7 = fpfVar2.v;
            d26.N(obj);
            str4 = str6;
            str3 = str7;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dze dzeVar2 = fpfVar2.y;
            ih0 ih0Var3 = fpfVar2.x;
            str5 = fpfVar2.v;
            d26.N(obj);
            dzeVar = dzeVar2;
            ih0Var2 = ih0Var3;
            objD = obj;
        }
        bbd bbdVar = (bbd) objD;
        ih0 ih0Var4 = ih0Var2;
        bt4 bt4Var = new bt4(dzeVar, this, ih0Var4, str5, null, (byte) 9);
        fpfVar2.v = null;
        fpfVar2.w = null;
        fpfVar2.x = null;
        fpfVar2.y = null;
        fpfVar2.B = 3;
        return c(bbdVar, ih0Var4, bt4Var, fpfVar2) == jc3Var ? jc3Var : woiVar;
        dzeVar = (dze) obj;
        if (dzeVar != null) {
            Integer numB = dzeVar.b();
            Integer numC = dzeVar.c();
            String strA = dzeVar.a();
            fpfVar2.v = str3;
            fpfVar2.w = null;
            fpfVar2.x = ih0Var2;
            fpfVar2.y = dzeVar;
            fpfVar2.B = 2;
            objD = this.b.d(fpfVar2, numB, numC, str3, strA, str4);
            if (objD != jc3Var) {
                str5 = str3;
                bbd bbdVar2 = (bbd) objD;
                ih0 ih0Var5 = ih0Var2;
                bt4 bt4Var2 = new bt4(dzeVar, this, ih0Var5, str5, null, (byte) 9);
                fpfVar2.v = null;
                fpfVar2.w = null;
                fpfVar2.x = null;
                fpfVar2.y = null;
                fpfVar2.B = 3;
                if (c(bbdVar2, ih0Var5, bt4Var2, fpfVar2) == jc3Var) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (b(r7, r3, r0, r0, r4) == r10) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.v0a r12, java.lang.String r13, defpackage.ih0 r14, defpackage.la3 r15) {
        /*
            r11 = this;
            r0 = r15
            boolean r2 = r0 instanceof defpackage.gpf
            if (r2 == 0) goto L15
            r2 = r0
            gpf r2 = (defpackage.gpf) r2
            int r3 = r2.z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.z = r3
        L13:
            r4 = r2
            goto L1b
        L15:
            gpf r2 = new gpf
            r2.<init>(r11, r15)
            goto L13
        L1b:
            java.lang.Object r0 = r4.x
            int r2 = r4.z
            r9 = 2
            r3 = 1
            jc3 r10 = defpackage.jc3.q
            if (r2 == 0) goto L40
            if (r2 == r3) goto L34
            if (r2 != r9) goto L2d
            defpackage.d26.N(r0)
            goto L7e
        L2d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L34:
            ih0 r2 = r4.w
            v0a r3 = r4.v
            defpackage.d26.N(r0)
            r6 = r3
            r3 = r2
            r2 = r6
            r6 = r4
            goto L5f
        L40:
            defpackage.d26.N(r0)
            java.lang.String r6 = r12.a()
            java.lang.String r7 = r12.b()
            r4.v = r12
            r4.w = r14
            r4.z = r3
            ajh r3 = r11.b
            r5 = 0
            r8 = r13
            java.lang.Object r3 = r3.c(r4, r5, r6, r7, r8)
            r6 = r4
            if (r3 == r10) goto L7d
            r2 = r12
            r0 = r3
            r3 = r14
        L5f:
            r7 = r0
            bbd r7 = (defpackage.bbd) r7
            hpf r0 = new hpf
            r5 = 0
            r4 = 0
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r0
            hpf r0 = new hpf
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.v = r4
            r6.w = r4
            r6.z = r9
            java.lang.Object r0 = b(r7, r3, r8, r0, r6)
            if (r0 != r10) goto L7e
        L7d:
            return r10
        L7e:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpf.h(v0a, java.lang.String, ih0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        if (b(r7, r3, r0, r0, r4) == r11) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.y0f r13, java.lang.String r14, defpackage.ih0 r15, defpackage.la3 r16) {
        /*
            r12 = this;
            r0 = r16
            boolean r2 = r0 instanceof defpackage.ipf
            if (r2 == 0) goto L16
            r2 = r0
            ipf r2 = (defpackage.ipf) r2
            int r3 = r2.z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.z = r3
        L14:
            r4 = r2
            goto L1c
        L16:
            ipf r2 = new ipf
            r2.<init>(r12, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r4.x
            int r2 = r4.z
            r10 = 2
            r3 = 1
            jc3 r11 = defpackage.jc3.q
            if (r2 == 0) goto L41
            if (r2 == r3) goto L35
            if (r2 != r10) goto L2e
            defpackage.d26.N(r0)
            goto L84
        L2e:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L35:
            ih0 r2 = r4.w
            y0f r3 = r4.v
            defpackage.d26.N(r0)
            r6 = r3
            r3 = r2
            r2 = r6
            r6 = r4
            goto L65
        L41:
            defpackage.d26.N(r0)
            java.lang.String r7 = r13.a()
            java.lang.Integer r6 = r13.c()
            java.lang.String r8 = r13.b()
            r4.v = r13
            r2 = r15
            r4.w = r2
            r4.z = r3
            ajh r3 = r12.b
            r5 = 0
            r9 = r14
            java.lang.Object r3 = r3.d(r4, r5, r6, r7, r8, r9)
            r6 = r4
            if (r3 == r11) goto L83
            r0 = r3
            r3 = r2
            r2 = r13
        L65:
            r7 = r0
            bbd r7 = (defpackage.bbd) r7
            jpf r0 = new jpf
            r5 = 0
            r4 = 0
            r1 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r0
            jpf r0 = new jpf
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.v = r4
            r6.w = r4
            r6.z = r10
            java.lang.Object r0 = b(r7, r3, r8, r0, r6)
            if (r0 != r11) goto L84
        L83:
            return r11
        L84:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpf.i(y0f, java.lang.String, ih0, la3):java.lang.Object");
    }
}
