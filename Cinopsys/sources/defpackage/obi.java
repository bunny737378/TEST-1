package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class obi {
    public static final rji i = new rji(300000);
    public final x9i a;
    public final zmh b;
    public final hhi c;
    public final nd3 d;
    public final ld8 e;
    public final ac3 f;
    public final wu4 g;
    public final ha7 h;

    public obi(x9i x9iVar, zmh zmhVar, hhi hhiVar, nd3 nd3Var, ld8 ld8Var, ac3 ac3Var, wu4 wu4Var, ha7 ha7Var) {
        x9iVar.getClass();
        zmhVar.getClass();
        hhiVar.getClass();
        nd3Var.getClass();
        ld8Var.getClass();
        ac3Var.getClass();
        wu4Var.getClass();
        ha7Var.getClass();
        this.a = x9iVar;
        this.b = zmhVar;
        this.c = hhiVar;
        this.d = nd3Var;
        this.e = ld8Var;
        this.f = ac3Var;
        this.g = wu4Var;
        this.h = ha7Var;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object A(String str, la3 la3Var) {
        lbi lbiVar;
        Double d;
        Object k3bVar;
        String str2 = str;
        if (la3Var instanceof lbi) {
            lbiVar = (lbi) la3Var;
            int i2 = lbiVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lbiVar.y = i2 - Integer.MIN_VALUE;
            } else {
                lbiVar = new lbi(this, la3Var);
            }
        } else {
            lbiVar = new lbi(this, la3Var);
        }
        lbi lbiVar2 = lbiVar;
        Object objE = lbiVar2.w;
        int i3 = lbiVar2.y;
        Double d2 = null;
        try {
            try {
                if (i3 == 0) {
                    d26.N(objE);
                    x9i x9iVar = this.a;
                    lbiVar2.v = str2;
                    lbiVar2.y = 1;
                    bm2 bm2Var = x9iVar.a;
                    objE = bm2Var.e(qo6.b, "shows/{id}/seasons", new sq3(str2, "full,episodes", (byte) 29), new t9i(bm2Var, (byte) 24), lbiVar2);
                    jc3 jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i3 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = lbiVar2.v;
                    d26.N(objE);
                }
                pbd pbdVar = (pbd) objE;
                boolean zA = pbdVar.a();
                int i4 = pbdVar.a;
                int i5 = 0;
                if (!zA) {
                    leg.X0(pbi.a.a, null, "getTraktEpisodeRatings failed for " + str2 + ": " + i4, false);
                    if (i4 == 404) {
                        return np4.q;
                    }
                    return null;
                }
                List list = (List) pbdVar.d;
                mp4 mp4Var = mp4.q;
                if (list == null) {
                    list = mp4Var;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((p8i) obj).g() > 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    p8i p8iVar = (p8i) obj2;
                    List<zwh> listC = p8iVar.c();
                    if (listC == null) {
                        listC = mp4Var;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (zwh zwhVar : listC) {
                        Double d3 = zwhVar.i;
                        if (d3 == null) {
                            d = d2;
                            k3bVar = d;
                        } else {
                            if (d3.doubleValue() <= 0.0d) {
                                d3 = d2;
                            }
                            if (d3 != null) {
                                d = d2;
                                try {
                                    k3bVar = new k3b(new k3b(new Integer(p8iVar.g()), new Integer(zwhVar.b)), new bw4(d3.doubleValue(), zwhVar.j));
                                } catch (Exception e) {
                                    e = e;
                                    ef8 ef8Var = pbi.a;
                                    ef8Var.getClass();
                                    leg.X0(ef8Var.a, e, "getTraktEpisodeRatings exception for " + str2, true);
                                    return d;
                                }
                            } else {
                                d = d2;
                                k3bVar = d;
                            }
                        }
                        if (k3bVar != null) {
                            arrayList3.add(k3bVar);
                        }
                        d2 = d;
                    }
                    vl2.x0(arrayList2, arrayList3);
                    d2 = d2;
                }
                d = d2;
                return jk8.b0(arrayList2);
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Exception e3) {
            e = e3;
            d = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110 A[LOOP:0: B:53:0x010a->B:55:0x0110, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
    
        if (r2 != r11) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a6, code lost:
    
        if (r2 == r11) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(int r17, defpackage.la3 r18, java.lang.Integer r19, java.lang.String r20, java.util.List r21) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obi.B(int, la3, java.lang.Integer, java.lang.String, java.util.List):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b A[Catch: Exception -> 0x0076, CancellationException -> 0x009d, TryCatch #2 {CancellationException -> 0x009d, blocks: (B:12:0x002a, B:22:0x0045, B:24:0x004b, B:26:0x0057, B:20:0x003d), top: B:46:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:48:0x0045->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x006e -> B:31:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object C(int r12, defpackage.la3 r13, java.lang.String r14, java.util.List r15) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.nbi
            if (r0 == 0) goto L13
            r0 = r13
            nbi r0 = (defpackage.nbi) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            nbi r0 = new nbi
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.y
            int r1 = r0.A
            r2 = 0
            woi r3 = defpackage.woi.a
            r4 = 1
            if (r1 == 0) goto L38
            if (r1 != r4) goto L32
            int r12 = r0.x
            java.util.Iterator r14 = r0.w
            java.lang.String r15 = r0.v
            defpackage.d26.N(r13)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L9d
            goto L71
        L2e:
            r0 = move-exception
            r11 = r0
            r14 = r15
            goto L7d
        L32:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r2
        L38:
            defpackage.d26.N(r13)
            if (r14 == 0) goto L75
            java.util.Iterator r13 = r15.iterator()     // Catch: java.lang.Exception -> L7b java.util.concurrent.CancellationException -> L9d
            r6 = r12
            r9 = r14
            r8 = r0
            r14 = r13
        L45:
            boolean r12 = r14.hasNext()     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            if (r12 == 0) goto L75
            java.lang.Object r12 = r14.next()     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            umh r12 = (defpackage.umh) r12     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            java.lang.String r10 = r12.i()     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            if (r10 == 0) goto L45
            wu4 r5 = r11.g     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            int r7 = r12.b()     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            r8.v = r9     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            r8.w = r14     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            r8.x = r6     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            r8.A = r4     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            java.lang.Object r12 = r5.J(r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L76 java.util.concurrent.CancellationException -> L9d
            jc3 r13 = defpackage.jc3.q
            if (r12 != r13) goto L6e
            return r13
        L6e:
            r12 = r6
            r0 = r8
            r15 = r9
        L71:
            r6 = r12
            r9 = r15
            r8 = r0
            goto L45
        L75:
            return r3
        L76:
            r0 = move-exception
            r11 = r0
            r12 = r6
            r14 = r9
            goto L7d
        L7b:
            r0 = move-exception
            r11 = r0
        L7d:
            ef8 r13 = defpackage.pbi.a()
            java.lang.String r11 = r11.getMessage()
            java.lang.String r15 = " S"
            java.lang.String r0 = ": "
            java.lang.String r1 = "persistTmdbStills failed for "
            java.lang.StringBuilder r12 = defpackage.b3.n(r1, r12, r14, r15, r0)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            java.lang.String r12 = r13.a
            r13 = 0
            defpackage.leg.X0(r12, r2, r11, r13)
            return r3
        L9d:
            r0 = move-exception
            r11 = r0
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obi.C(int, la3, java.lang.String, java.util.List):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i2, zwh zwhVar, la3 la3Var) {
        lai laiVar;
        if (la3Var instanceof lai) {
            laiVar = (lai) la3Var;
            int i3 = laiVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                laiVar.y = i3 - Integer.MIN_VALUE;
            } else {
                laiVar = new lai(this, la3Var);
            }
        } else {
            laiVar = new lai(this, la3Var);
        }
        Object objB = laiVar.w;
        int i4 = laiVar.y;
        if (i4 == 0) {
            d26.N(objB);
            int i5 = zwhVar.a;
            int i6 = zwhVar.b;
            laiVar.v = zwhVar;
            laiVar.y = 1;
            objB = this.c.b(i2, i5, i6, laiVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zwhVar = laiVar.v;
            d26.N(objB);
        }
        qx4 qx4Var = (qx4) objB;
        return qx4Var == null ? zwhVar : xuh.F(zwhVar, qx4Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i2, int i3, List list, la3 la3Var) {
        mai maiVar;
        if (la3Var instanceof mai) {
            maiVar = (mai) la3Var;
            int i4 = maiVar.y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                maiVar.y = i4 - Integer.MIN_VALUE;
            } else {
                maiVar = new mai(this, la3Var);
            }
        } else {
            maiVar = new mai(this, la3Var);
        }
        Object objE = maiVar.w;
        int i5 = maiVar.y;
        if (i5 == 0) {
            d26.N(objE);
            if (list.isEmpty()) {
                return list;
            }
            maiVar.v = list;
            maiVar.y = 1;
            objE = this.c.e(i2, i3, maiVar);
            Object obj = jc3.q;
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i5 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = maiVar.v;
            d26.N(objE);
        }
        Map map = (Map) objE;
        if (map == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (zwh zwhVarF : list) {
            qx4 qx4Var = (qx4) bjb.g(zwhVarF.b, map);
            if (qx4Var != null) {
                zwhVarF = xuh.F(zwhVarF, qx4Var);
            }
            arrayList.add(zwhVarF);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i2, p8i p8iVar, la3 la3Var) {
        nai naiVar;
        if (la3Var instanceof nai) {
            naiVar = (nai) la3Var;
            int i3 = naiVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                naiVar.y = i3 - Integer.MIN_VALUE;
            } else {
                naiVar = new nai(this, la3Var);
            }
        } else {
            naiVar = new nai(this, la3Var);
        }
        Object objF = naiVar.w;
        int i4 = naiVar.y;
        if (i4 == 0) {
            d26.N(objF);
            int iG = p8iVar.g();
            naiVar.v = p8iVar;
            naiVar.y = 1;
            objF = this.c.f(i2, iG, naiVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p8iVar = naiVar.v;
            d26.N(objF);
        }
        f0e f0eVar = (f0e) objF;
        return f0eVar == null ? p8iVar : xuh.I(p8iVar, f0eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(hai haiVar, la3 la3Var) {
        oai oaiVar;
        if (la3Var instanceof oai) {
            oaiVar = (oai) la3Var;
            int i2 = oaiVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oaiVar.y = i2 - Integer.MIN_VALUE;
            } else {
                oaiVar = new oai(this, la3Var);
            }
        } else {
            oaiVar = new oai(this, la3Var);
        }
        Object objT = oaiVar.w;
        int i3 = oaiVar.y;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(objT);
            Integer num = haiVar.c.d;
            if (num == null) {
                return haiVar;
            }
            int iIntValue = num.intValue();
            oaiVar.v = haiVar;
            oaiVar.y = 1;
            objT = i53.T(this.f, new jbi(this, iIntValue, ja3Var, b), oaiVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            haiVar = oaiVar.v;
            d26.N(objT);
        }
        cnh cnhVar = (cnh) objT;
        return cnhVar == null ? haiVar : xuh.J(haiVar, xuh.D(cnhVar));
    }

    public final String e() {
        String str = (String) this.d.b.q.getValue();
        if (str != null) {
            return str;
        }
        String upperCase = pp6.o(this.e.a).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, la3 la3Var) {
        pai paiVar;
        List list;
        if (la3Var instanceof pai) {
            paiVar = (pai) la3Var;
            int i2 = paiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                paiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                paiVar = new pai(this, la3Var);
            }
        } else {
            paiVar = new pai(this, la3Var);
        }
        Object objO = paiVar.v;
        int i3 = paiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objO);
                x9i x9iVar = this.a;
                paiVar.x = 1;
                objO = x9i.o(10, paiVar, x9iVar, str, "all");
                jc3 jc3Var = jc3.q;
                if (objO == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objO);
            }
            pbd pbdVar = (pbd) objO;
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        if (r13 == r9) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(int r11, int r12, defpackage.la3 r13, java.lang.Integer r14, java.lang.String r15) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.qai
            if (r0 == 0) goto L14
            r0 = r13
            qai r0 = (defpackage.qai) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.A = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            qai r0 = new qai
            r0.<init>(r10, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.y
            int r0 = r6.A
            r7 = 2
            r1 = 1
            r8 = 0
            jc3 r9 = defpackage.jc3.q
            if (r0 == 0) goto L3d
            if (r0 == r1) goto L33
            if (r0 != r7) goto L2d
            defpackage.d26.N(r13)     // Catch: java.lang.Exception -> L90
            goto L8d
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r8
        L33:
            int r12 = r6.x
            int r11 = r6.w
            java.lang.Integer r14 = r6.v
            defpackage.d26.N(r13)     // Catch: java.lang.Exception -> L90
            goto L62
        L3d:
            defpackage.d26.N(r13)
            x9i r13 = r10.a     // Catch: java.lang.Exception -> L90
            r6.v = r14     // Catch: java.lang.Exception -> L90
            r6.w = r11     // Catch: java.lang.Exception -> L90
            r6.x = r12     // Catch: java.lang.Exception -> L90
            r6.A = r1     // Catch: java.lang.Exception -> L90
            bm2 r1 = r13.a     // Catch: java.lang.Exception -> L90
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> L90
            java.lang.String r3 = "shows/{id}/seasons/{season}/episodes/{episode}"
            vmh r4 = new vmh     // Catch: java.lang.Exception -> L90
            r13 = 3
            r4.<init>(r15, r11, r12, r13)     // Catch: java.lang.Exception -> L90
            s9i r5 = new s9i     // Catch: java.lang.Exception -> L90
            r13 = 7
            r5.<init>(r1, r13)     // Catch: java.lang.Exception -> L90
            java.lang.Object r13 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L90
            if (r13 == r9) goto L8c
        L62:
            pbd r13 = (defpackage.pbd) r13     // Catch: java.lang.Exception -> L90
            boolean r15 = r13.a()     // Catch: java.lang.Exception -> L90
            if (r15 == 0) goto L90
            java.lang.Object r13 = r13.d     // Catch: java.lang.Exception -> L90
            zwh r13 = (defpackage.zwh) r13     // Catch: java.lang.Exception -> L90
            if (r13 == 0) goto L8f
            hhi r15 = r10.c     // Catch: java.lang.Exception -> L90
            boolean r15 = r15.i()     // Catch: java.lang.Exception -> L90
            if (r15 == 0) goto L8f
            if (r14 == 0) goto L8f
            int r14 = r14.intValue()     // Catch: java.lang.Exception -> L90
            r6.v = r8     // Catch: java.lang.Exception -> L90
            r6.w = r11     // Catch: java.lang.Exception -> L90
            r6.x = r12     // Catch: java.lang.Exception -> L90
            r6.A = r7     // Catch: java.lang.Exception -> L90
            java.lang.Object r13 = r10.a(r14, r13, r6)     // Catch: java.lang.Exception -> L90
            if (r13 != r9) goto L8d
        L8c:
            return r9
        L8d:
            zwh r13 = (defpackage.zwh) r13     // Catch: java.lang.Exception -> L90
        L8f:
            return r13
        L90:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obi.g(int, int, la3, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object h(String str, int i2, int i3, String str2, int i4, String str3, la3 la3Var) {
        rai raiVar;
        if (la3Var instanceof rai) {
            raiVar = (rai) la3Var;
            int i5 = raiVar.x;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                raiVar.x = i5 - Integer.MIN_VALUE;
            } else {
                raiVar = new rai(this, la3Var);
            }
        } else {
            raiVar = new rai(this, la3Var);
        }
        Object objE = raiVar.v;
        int i6 = raiVar.x;
        if (i6 == 0) {
            d26.N(objE);
            raiVar.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "shows/{id}/seasons/{season}/episodes/{episode}/comments/{sort}", new l9i(str, i2, i3, str2, i4, str3), new s9i(bm2Var, (byte) 8), raiVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i6 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r11 == r9) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r11, java.lang.Integer r12, java.lang.String r13) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.sai
            if (r0 == 0) goto L14
            r0 = r11
            sai r0 = (defpackage.sai) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.y = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            sai r0 = new sai
            r0.<init>(r10, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.w
            int r0 = r6.y
            r7 = 2
            r1 = 1
            r8 = 0
            jc3 r9 = defpackage.jc3.q
            if (r0 == 0) goto L39
            if (r0 == r1) goto L33
            if (r0 != r7) goto L2d
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L85
            goto L82
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r8
        L33:
            java.lang.Integer r12 = r6.v
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L85
            goto L5b
        L39:
            defpackage.d26.N(r11)
            x9i r11 = r10.a     // Catch: java.lang.Exception -> L85
            r6.v = r12     // Catch: java.lang.Exception -> L85
            r6.y = r1     // Catch: java.lang.Exception -> L85
            bm2 r1 = r11.a     // Catch: java.lang.Exception -> L85
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> L85
            java.lang.String r3 = "shows/{id}/next_episode"
            i9i r4 = new i9i     // Catch: java.lang.Exception -> L85
            r11 = 4
            r4.<init>(r13, r11)     // Catch: java.lang.Exception -> L85
            t9i r5 = new t9i     // Catch: java.lang.Exception -> L85
            r11 = 21
            r5.<init>(r1, r11)     // Catch: java.lang.Exception -> L85
            java.lang.Object r11 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L85
            if (r11 == r9) goto L81
        L5b:
            pbd r11 = (defpackage.pbd) r11     // Catch: java.lang.Exception -> L85
            boolean r13 = r11.a()     // Catch: java.lang.Exception -> L85
            if (r13 == 0) goto L85
            java.lang.Object r11 = r11.d     // Catch: java.lang.Exception -> L85
            zwh r11 = (defpackage.zwh) r11     // Catch: java.lang.Exception -> L85
            if (r11 == 0) goto L84
            hhi r13 = r10.c     // Catch: java.lang.Exception -> L85
            boolean r13 = r13.i()     // Catch: java.lang.Exception -> L85
            if (r13 == 0) goto L84
            if (r12 == 0) goto L84
            int r12 = r12.intValue()     // Catch: java.lang.Exception -> L85
            r6.v = r8     // Catch: java.lang.Exception -> L85
            r6.y = r7     // Catch: java.lang.Exception -> L85
            java.lang.Object r11 = r10.a(r12, r11, r6)     // Catch: java.lang.Exception -> L85
            if (r11 != r9) goto L82
        L81:
            return r9
        L82:
            zwh r11 = (defpackage.zwh) r11     // Catch: java.lang.Exception -> L85
        L84:
            return r11
        L85:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obi.i(la3, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, la3 la3Var) {
        tai taiVar;
        List list;
        if (la3Var instanceof tai) {
            taiVar = (tai) la3Var;
            int i2 = taiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                taiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                taiVar = new tai(this, la3Var);
            }
        } else {
            taiVar = new tai(this, la3Var);
        }
        Object objO = taiVar.v;
        int i3 = taiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objO);
                x9i x9iVar = this.a;
                taiVar.x = 1;
                objO = x9i.o(1, taiVar, x9iVar, str, "official");
                jc3 jc3Var = jc3.q;
                if (objO == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objO);
            }
            pbd pbdVar = (pbd) objO;
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        uai uaiVar;
        if (la3Var instanceof uai) {
            uaiVar = (uai) la3Var;
            int i2 = uaiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uaiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                uaiVar = new uai(this, la3Var);
            }
        } else {
            uaiVar = new uai(this, la3Var);
        }
        Object objP = uaiVar.v;
        int i3 = uaiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objP);
                x9i x9iVar = this.a;
                uaiVar.x = 1;
                objP = x9i.p(x9iVar, str, uaiVar);
                jc3 jc3Var = jc3.q;
                if (objP == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objP);
            }
            pbd pbdVar = (pbd) objP;
            if (pbdVar.a()) {
                return (lxh) pbdVar.d;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(int i2, la3 la3Var, String str) {
        vai vaiVar;
        List list;
        if (la3Var instanceof vai) {
            vaiVar = (vai) la3Var;
            int i3 = vaiVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vaiVar.x = i3 - Integer.MIN_VALUE;
            } else {
                vaiVar = new vai(this, la3Var);
            }
        } else {
            vaiVar = new vai(this, la3Var);
        }
        vai vaiVar2 = vaiVar;
        Object objE = vaiVar2.v;
        int i4 = vaiVar2.x;
        try {
            if (i4 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                vaiVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "shows/{id}/related", new un8(str, i2, (byte) 2), new t9i(bm2Var, (byte) 12), vaiVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(int i2, la3 la3Var, String str) {
        wai waiVar;
        String str2;
        int i3;
        if (la3Var instanceof wai) {
            waiVar = (wai) la3Var;
            int i4 = waiVar.z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                waiVar.z = i4 - Integer.MIN_VALUE;
            } else {
                waiVar = new wai(this, la3Var);
            }
        } else {
            waiVar = new wai(this, la3Var);
        }
        wai waiVar2 = waiVar;
        Object objM = waiVar2.x;
        int i5 = waiVar2.z;
        if (i5 == 0) {
            d26.N(objM);
            waiVar2.v = str;
            waiVar2.w = i2;
            waiVar2.z = 1;
            objM = x9i.m(this.a, str, i2, "newest", 1, null, waiVar2, 96);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
            str2 = str;
            i3 = i2;
        } else {
            if (i5 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = waiVar2.w;
            str2 = waiVar2.v;
            d26.N(objM);
        }
        pbd pbdVar = (pbd) objM;
        if (pbdVar.a()) {
            return new Integer(ayc.z(pbdVar).d);
        }
        ef8 ef8Var = pbi.a;
        StringBuilder sbS = tb2.s("getSeasonCommentCount: HTTP ", pbdVar.a, " for ", str2, "/S");
        sbS.append(i3);
        leg.X0(ef8Var.a, null, sbS.toString(), false);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object n(int i2, int i3, la3 la3Var, String str, String str2, String str3) {
        xai xaiVar;
        if (la3Var instanceof xai) {
            xaiVar = (xai) la3Var;
            int i4 = xaiVar.x;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xaiVar.x = i4 - Integer.MIN_VALUE;
            } else {
                xaiVar = new xai(this, la3Var);
            }
        } else {
            xaiVar = new xai(this, la3Var);
        }
        xai xaiVar2 = xaiVar;
        Object objM = xaiVar2.v;
        int i5 = xaiVar2.x;
        if (i5 == 0) {
            d26.N(objM);
            xaiVar2.x = 1;
            objM = x9i.m(this.a, str, i2, str2, i3, str3, xaiVar2, 48);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i5 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM);
        }
        pbd pbdVar = (pbd) objM;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object o(int i2, la3 la3Var, Integer num, String str) {
        yai yaiVar;
        if (la3Var instanceof yai) {
            yaiVar = (yai) la3Var;
            int i3 = yaiVar.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yaiVar.A = i3 - Integer.MIN_VALUE;
            } else {
                yaiVar = new yai(this, la3Var);
            }
        } else {
            yaiVar = new yai(this, la3Var);
        }
        yai yaiVar2 = yaiVar;
        Object objP = yaiVar2.y;
        int i4 = yaiVar2.A;
        Object obj = jc3.q;
        if (i4 == 0) {
            d26.N(objP);
            yaiVar2.v = str;
            yaiVar2.w = num;
            yaiVar2.x = i2;
            yaiVar2.A = 1;
            objP = p(i2, yaiVar2, str);
            if (objP != obj) {
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(objP);
                return objP;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = yaiVar2.x;
        num = yaiVar2.w;
        str = yaiVar2.v;
        d26.N(objP);
        int i5 = i2;
        String str2 = str;
        yaiVar2.v = null;
        yaiVar2.w = null;
        yaiVar2.x = i5;
        yaiVar2.A = 2;
        Object objB = B(i5, yaiVar2, num, str2, (List) objP);
        return objB == obj ? obj : objB;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object p(int i2, la3 la3Var, String str) {
        zai zaiVar;
        if (la3Var instanceof zai) {
            zaiVar = (zai) la3Var;
            int i3 = zaiVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zaiVar.x = i3 - Integer.MIN_VALUE;
            } else {
                zaiVar = new zai(this, la3Var);
            }
        } else {
            zaiVar = new zai(this, la3Var);
        }
        zai zaiVar2 = zaiVar;
        Object objE = zaiVar2.v;
        int i4 = zaiVar2.x;
        if (i4 == 0) {
            d26.N(objE);
            zaiVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "shows/{id}/seasons/{season}", new xn8(str, i2, (byte) 15), new t9i(bm2Var, (byte) 14), zaiVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r12 == r9) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(int r11, defpackage.la3 r12, java.lang.Integer r13, java.lang.String r14) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.abi
            if (r0 == 0) goto L14
            r0 = r12
            abi r0 = (defpackage.abi) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            abi r0 = new abi
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.x
            int r0 = r6.z
            r7 = 2
            r1 = 1
            r8 = 0
            jc3 r9 = defpackage.jc3.q
            if (r0 == 0) goto L3b
            if (r0 == r1) goto L33
            if (r0 != r7) goto L2d
            defpackage.d26.N(r12)
            goto L89
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r8
        L33:
            int r11 = r6.w
            java.lang.Integer r13 = r6.v
            defpackage.d26.N(r12)
            goto L60
        L3b:
            defpackage.d26.N(r12)
            r6.v = r13
            r6.w = r11
            r6.z = r1
            x9i r12 = r10.a
            bm2 r1 = r12.a
            qo6 r2 = defpackage.qo6.b
            xn8 r4 = new xn8
            r12 = 13
            r4.<init>(r14, r11, r12)
            t9i r5 = new t9i
            r12 = 16
            r5.<init>(r1, r12)
            java.lang.String r3 = "shows/{id}/seasons/{season}/info"
            java.lang.Object r12 = r1.e(r2, r3, r4, r5, r6)
            if (r12 == r9) goto L88
        L60:
            pbd r12 = (defpackage.pbd) r12
            boolean r14 = r12.a()
            if (r14 == 0) goto L92
            java.lang.Object r12 = r12.d
            p8i r12 = (defpackage.p8i) r12
            if (r12 == 0) goto L8c
            hhi r14 = r10.c
            boolean r14 = r14.i()
            if (r14 == 0) goto L8b
            if (r13 == 0) goto L8b
            int r13 = r13.intValue()
            r6.v = r8
            r6.w = r11
            r6.z = r7
            java.lang.Object r12 = r10.c(r13, r12, r6)
            if (r12 != r9) goto L89
        L88:
            return r9
        L89:
            p8i r12 = (defpackage.p8i) r12
        L8b:
            return r12
        L8c:
            java.lang.String r10 = "Season info response body is null"
            defpackage.ds.r(r10)
            return r8
        L92:
            defpackage.w46.g(r12)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obi.q(int, la3, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object r(String str, la3 la3Var) {
        bbi bbiVar;
        if (la3Var instanceof bbi) {
            bbiVar = (bbi) la3Var;
            int i2 = bbiVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bbiVar.y = i2 - Integer.MIN_VALUE;
            } else {
                bbiVar = new bbi(this, la3Var);
            }
        } else {
            bbiVar = new bbi(this, la3Var);
        }
        bbi bbiVar2 = bbiVar;
        Object objE = bbiVar2.w;
        int i3 = bbiVar2.y;
        mp4 mp4Var = mp4.q;
        try {
            if (i3 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                bbiVar2.v = str;
                bbiVar2.y = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "shows/{id}/seasons", new sq3(str, "full,episodes,images", (byte) 29), new t9i(bm2Var, (byte) 24), bbiVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = bbiVar2.v;
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (pbdVar.a()) {
                List list = (List) pbdVar.d;
                return list == null ? mp4Var : list;
            }
            leg.X0(pbi.a.a, null, "getSeasonsWithEpisodes failed for backendId=" + str + ": " + pbdVar.a + " " + pbdVar.b, false);
            return mp4Var;
        } catch (Exception e) {
            leg.g0(pbi.a.a, bjb.p("getSeasonsWithEpisodes exception for backendId=", str), e);
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(int i2, la3 la3Var, String str, String str2, String str3) {
        cbi cbiVar;
        if (la3Var instanceof cbi) {
            cbiVar = (cbi) la3Var;
            int i3 = cbiVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cbiVar.x = i3 - Integer.MIN_VALUE;
            } else {
                cbiVar = new cbi(this, la3Var);
            }
        } else {
            cbiVar = new cbi(this, la3Var);
        }
        Object objE = cbiVar.v;
        int i4 = cbiVar.x;
        if (i4 == 0) {
            d26.N(objE);
            cbiVar.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "shows/{id}/comments/{sort}", new yn8(str, str2, i2, str3, (byte) 5), new t9i(bm2Var, (byte) 17), cbiVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object t(String str, la3 la3Var) {
        dbi dbiVar;
        if (la3Var instanceof dbi) {
            dbiVar = (dbi) la3Var;
            int i2 = dbiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dbiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                dbiVar = new dbi(this, la3Var);
            }
        } else {
            dbiVar = new dbi(this, la3Var);
        }
        dbi dbiVar2 = dbiVar;
        Object objE = dbiVar2.v;
        int i3 = dbiVar2.x;
        if (i3 == 0) {
            d26.N(objE);
            dbiVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "shows/{id}/people", new i9i(str, (byte) 17), new t9i(bm2Var, (byte) 18), dbiVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            jwh jwhVar = (jwh) pbdVar.d;
            return jwhVar == null ? new jwh() : jwhVar;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r8 == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(java.lang.String r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.ebi
            if (r0 == 0) goto L13
            r0 = r8
            ebi r0 = (defpackage.ebi) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            ebi r0 = new ebi
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r8)
            goto L61
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L31:
            defpackage.d26.N(r8)
            goto L42
        L35:
            defpackage.d26.N(r8)
            r0.x = r3
            x9i r8 = r6.a
            java.lang.Object r8 = defpackage.x9i.n(r2, r0, r8, r7, r4)
            if (r8 == r5) goto L60
        L42:
            pbd r8 = (defpackage.pbd) r8
            boolean r7 = r8.a()
            if (r7 == 0) goto L6f
            java.lang.Object r7 = r8.d
            hai r7 = (defpackage.hai) r7
            if (r7 == 0) goto L69
            hhi r8 = r6.c
            boolean r8 = r8.i()
            if (r8 == 0) goto L64
            r0.x = r2
            java.lang.Object r8 = r6.d(r7, r0)
            if (r8 != r5) goto L61
        L60:
            return r5
        L61:
            r7 = r8
            hai r7 = (defpackage.hai) r7
        L64:
            cte r6 = defpackage.pbi.b(r7)
            return r6
        L69:
            java.lang.String r6 = "Response body is null"
            defpackage.ds.r(r6)
            return r4
        L6f:
            defpackage.w46.g(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obi.u(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(String str, la3 la3Var) {
        fbi fbiVar;
        if (la3Var instanceof fbi) {
            fbiVar = (fbi) la3Var;
            int i2 = fbiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fbiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                fbiVar = new fbi(this, la3Var);
            }
        } else {
            fbiVar = new fbi(this, la3Var);
        }
        Object objP = fbiVar.v;
        int i3 = fbiVar.x;
        if (i3 == 0) {
            d26.N(objP);
            fbiVar.x = 1;
            objP = x9i.p(this.a, str, fbiVar);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objP);
        }
        pbd pbdVar = (pbd) objP;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        lxh lxhVar = (lxh) pbdVar.d;
        if (lxhVar != null) {
            return lxhVar;
        }
        ds.r("Response body is null");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object w(String str, la3 la3Var) {
        gbi gbiVar;
        List list;
        if (la3Var instanceof gbi) {
            gbiVar = (gbi) la3Var;
            int i2 = gbiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gbiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                gbiVar = new gbi(this, la3Var);
            }
        } else {
            gbiVar = new gbi(this, la3Var);
        }
        gbi gbiVar2 = gbiVar;
        Object objE = gbiVar2.v;
        int i3 = gbiVar2.x;
        try {
            if (i3 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                gbiVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "shows/{id}/seasons", new i9i(str, (byte) 3), new t9i(bm2Var, (byte) 23), gbiVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(String str, la3 la3Var) {
        hbi hbiVar;
        if (la3Var instanceof hbi) {
            hbiVar = (hbi) la3Var;
            int i2 = hbiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hbiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                hbiVar = new hbi(this, la3Var);
            }
        } else {
            hbiVar = new hbi(this, la3Var);
        }
        Object objQ = hbiVar.v;
        int i3 = hbiVar.x;
        try {
            if (i3 == 0) {
                d26.N(objQ);
                x9i x9iVar = this.a;
                hbiVar.x = 1;
                objQ = x9iVar.q(str, hbiVar);
                jc3 jc3Var = jc3.q;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objQ);
            }
            pbd pbdVar = (pbd) objQ;
            h9i h9iVar = (h9i) pbdVar.d;
            if (h9iVar != null) {
                if (!pbdVar.a()) {
                    h9iVar = null;
                }
                if (h9iVar != null) {
                    return k2a.U(h9iVar);
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object y(String str, la3 la3Var) {
        ibi ibiVar;
        if (la3Var instanceof ibi) {
            ibiVar = (ibi) la3Var;
            int i2 = ibiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ibiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ibiVar = new ibi(this, la3Var);
            }
        } else {
            ibiVar = new ibi(this, la3Var);
        }
        ibi ibiVar2 = ibiVar;
        Object objE = ibiVar2.v;
        int i3 = ibiVar2.x;
        if (i3 == 0) {
            d26.N(objE);
            ibiVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "shows/{id}/videos", new i9i(str, (byte) 0), new t9i(bm2Var, (byte) 27), ibiVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(int i2, int i3, la3 la3Var) {
        kbi kbiVar;
        rmh rmhVar;
        if (la3Var instanceof kbi) {
            kbiVar = (kbi) la3Var;
            int i4 = kbiVar.z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kbiVar.z = i4 - Integer.MIN_VALUE;
            } else {
                kbiVar = new kbi(this, la3Var);
            }
        } else {
            kbiVar = new kbi(this, la3Var);
        }
        Object objI = kbiVar.x;
        int i5 = kbiVar.z;
        try {
            if (i5 == 0) {
                d26.N(objI);
                zmh zmhVar = this.b;
                kbiVar.v = i2;
                kbiVar.w = i3;
                kbiVar.z = 1;
                objI = zmhVar.i(i2, i3, kbiVar, null);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i5 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = kbiVar.w;
                i2 = kbiVar.v;
                d26.N(objI);
            }
            if (!((pbd) objI).a()) {
                objI = null;
            }
            pbd pbdVar = (pbd) objI;
            if (pbdVar == null || (rmhVar = (rmh) pbdVar.d) == null) {
                return null;
            }
            return rmhVar.a();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            leg.X0(pbi.a.a, null, bjb.i(i2, i3, "getTmdbSeasonEpisodes: TMDB season fetch failed for tmdbId=", " season="), false);
            return null;
        }
    }
}
