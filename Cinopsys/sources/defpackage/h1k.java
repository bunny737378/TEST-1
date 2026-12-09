package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h1k {
    public final rcj a;
    public final yy0 b;
    public final ate c;
    public final rud d;
    public final wu4 e;
    public final w1j f;
    public final ef8 g;
    public final i23 h;

    public h1k(rcj rcjVar, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, w1j w1jVar) {
        rcjVar.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        w1jVar.getClass();
        this.a = rcjVar;
        this.b = yy0Var;
        this.c = ateVar;
        this.d = rudVar;
        this.e = wu4Var;
        this.f = w1jVar;
        this.g = new ef8("WetrakrStructureSync");
        this.h = new i23();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r13 != r10) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r12, defpackage.la3 r13) {
        /*
            r11 = this;
            ef8 r0 = r11.g
            java.lang.String r0 = r0.a
            boolean r1 = r13 instanceof defpackage.a1k
            if (r1 == 0) goto L17
            r1 = r13
            a1k r1 = (defpackage.a1k) r1
            int r2 = r1.y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.y = r2
            goto L1c
        L17:
            a1k r1 = new a1k
            r1.<init>(r11, r13)
        L1c:
            java.lang.Object r13 = r1.w
            int r2 = r1.y
            r3 = 0
            woi r4 = defpackage.woi.a
            java.lang.String r5 = " not filled: "
            r6 = 2
            r7 = 1
            java.lang.String r8 = "Tree of "
            r9 = 0
            jc3 r10 = defpackage.jc3.q
            if (r2 == 0) goto L42
            if (r2 == r7) goto L3c
            if (r2 != r6) goto L36
            defpackage.d26.N(r13)
            return r4
        L36:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r9
        L3c:
            java.lang.String r12 = r1.v
            defpackage.d26.N(r13)     // Catch: defpackage.o9e -> L52 java.io.IOException -> L62 defpackage.xvj -> L6f
            goto L4f
        L42:
            defpackage.d26.N(r13)
            r1.v = r12     // Catch: defpackage.o9e -> L52 java.io.IOException -> L62 defpackage.xvj -> L6f
            r1.y = r7     // Catch: defpackage.o9e -> L52 java.io.IOException -> L62 defpackage.xvj -> L6f
            java.lang.Object r13 = r11.b(r12, r1)     // Catch: defpackage.o9e -> L52 java.io.IOException -> L62 defpackage.xvj -> L6f
            if (r13 == r10) goto L94
        L4f:
            x0k r13 = (defpackage.x0k) r13     // Catch: defpackage.o9e -> L52 java.io.IOException -> L62 defpackage.xvj -> L6f
            goto L7c
        L52:
            r13 = move-exception
            java.lang.String r13 = r13.getMessage()
            java.lang.String r2 = " unreadable: "
            java.lang.String r12 = defpackage.cg5.n(r8, r12, r2, r13)
            defpackage.leg.X0(r0, r9, r12, r3)
        L60:
            r13 = r9
            goto L7c
        L62:
            r13 = move-exception
            java.lang.String r13 = r13.getMessage()
            java.lang.String r12 = defpackage.cg5.n(r8, r12, r5, r13)
            defpackage.leg.X0(r0, r9, r12, r3)
            goto L60
        L6f:
            r13 = move-exception
            java.lang.String r13 = r13.getMessage()
            java.lang.String r12 = defpackage.cg5.n(r8, r12, r5, r13)
            defpackage.leg.X0(r0, r9, r12, r3)
            goto L60
        L7c:
            if (r13 == 0) goto L95
            z0k r12 = r13.b()
            r2k r13 = r13.a()
            vkj r13 = r13.e()
            r1.v = r9
            r1.y = r6
            java.lang.Object r11 = r11.f(r12, r13, r1)
            if (r11 != r10) goto L95
        L94:
            return r10
        L95:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1k.a(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(String str, la3 la3Var) throws xvj {
        b1k b1kVar;
        long j;
        String str2;
        r2k r2kVar;
        Long lD;
        z0k z0kVar;
        if (la3Var instanceof b1k) {
            b1kVar = (b1k) la3Var;
            int i = b1kVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                b1kVar.A = i - Integer.MIN_VALUE;
            } else {
                b1kVar = new b1k(this, la3Var);
            }
        } else {
            b1kVar = new b1k(this, la3Var);
        }
        b1k b1kVar2 = b1kVar;
        Object obj = b1kVar2.y;
        int i2 = b1kVar2.A;
        byte b = 2;
        Object obj2 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                j = b1kVar2.x;
                str2 = b1kVar2.v;
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r2kVar = b1kVar2.w;
                d26.N(obj);
            }
            z0kVar = (z0k) obj;
            if (z0kVar != null) {
                return new x0k(r2kVar, z0kVar);
            }
            return null;
        }
        d26.N(obj);
        Long lJ0 = edg.J0(str);
        if (lJ0 != null) {
            long jLongValue = lJ0.longValue();
            b1kVar2.v = str;
            b1kVar2.x = jLongValue;
            b1kVar2.A = 1;
            bm2 bm2Var = this.a.a;
            Object objE = bm2Var.e(qo6.b, tb2.m("shows/", jLongValue), new ryi((byte) 7), new qcj(bm2Var, b), b1kVar2);
            if (objE != obj2) {
                obj = objE;
                j = jLongValue;
                str2 = str;
            }
            return obj2;
        }
        return null;
        pbd pbdVar = (pbd) obj;
        if (pbdVar.a != 404) {
            if (!pbdVar.a()) {
                throw new xvj("HTTP " + pbdVar.a + " reading show " + j);
            }
            r2k r2kVar2 = (r2k) pbdVar.d;
            if (r2kVar2 != null) {
                if (!e77.i(r2kVar2.q(), "show") || (lD = r2kVar2.d()) == null || lD.longValue() != j) {
                    r2kVar2 = null;
                }
                if (r2kVar2 != null) {
                    List listM = r2kVar2.m();
                    if (listM == null) {
                        b1kVar2.v = null;
                        b1kVar2.w = r2kVar2;
                        b1kVar2.x = j;
                        b1kVar2.A = 2;
                        Object objD = d(str2, b1kVar2);
                        if (objD != obj2) {
                            r2k r2kVar3 = r2kVar2;
                            obj = objD;
                            r2kVar = r2kVar3;
                            z0kVar = (z0k) obj;
                            if (z0kVar != null) {
                                return new x0k(r2kVar, z0kVar);
                            }
                        }
                        return obj2;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listM) {
                        lzj lzjVar = (lzj) obj3;
                        if (lzjVar.d() != null && lzjVar.g() != null) {
                            arrayList.add(obj3);
                        }
                    }
                    int i3 = 10;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        lzj lzjVar2 = (lzj) obj4;
                        lzj lzjVarA = lzj.a(lzjVar2, new Long(j));
                        List listC = lzjVar2.c();
                        if (listC == null) {
                            listC = mp4.q;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj5 : listC) {
                            if (((lij) obj5).i() != null) {
                                arrayList3.add(obj5);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, i3));
                        int size2 = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj6 = arrayList3.get(i5);
                            i5++;
                            arrayList4.add(lij.a((lij) obj6, new Long(j), lzjVar2.g()));
                            arrayList = arrayList;
                        }
                        arrayList2.add(new y0k(lzjVarA, arrayList4));
                        arrayList = arrayList;
                        i3 = 10;
                    }
                    return new x0k(r2kVar2, new z0k(str2, arrayList2));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable c(long j, lzj lzjVar, la3 la3Var) {
        c1k c1kVar;
        Long lG;
        if (la3Var instanceof c1k) {
            c1kVar = (c1k) la3Var;
            int i = c1kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1kVar.z = i - Integer.MIN_VALUE;
            } else {
                c1kVar = new c1k(this, la3Var);
            }
        } else {
            c1kVar = new c1k(this, la3Var);
        }
        c1k c1kVar2 = c1kVar;
        Object objE = c1kVar2.x;
        int i2 = c1kVar2.z;
        mp4 mp4Var = mp4.q;
        if (i2 == 0) {
            d26.N(objE);
            Long lD = lzjVar.d();
            if (lD != null) {
                long jLongValue = lD.longValue();
                c1kVar2.w = lzjVar;
                c1kVar2.v = j;
                c1kVar2.z = 1;
                bm2 bm2Var = this.a.a;
                objE = bm2Var.e(qo6.b, bjb.k(jLongValue, "seasons/", "/episodes"), new ryi((byte) 8), new xdi(bm2Var, (byte) 29), c1kVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            }
            return mp4Var;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = c1kVar2.v;
        lzjVar = c1kVar2.w;
        d26.N(objE);
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a != 404) {
            if (!pbdVar.a()) {
                throw new xvj("HTTP " + pbdVar.a + " reading season " + lzjVar.d());
            }
            List list = (List) pbdVar.d;
            List list2 = mp4Var;
            if (list != null) {
                list2 = list;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                lij lijVar = (lij) obj;
                if (e77.i(lijVar.n(), "episode") && (lG = lijVar.g()) != null && lG.longValue() == j && e77.i(lijVar.k(), lzjVar.g()) && lijVar.i() != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return mp4Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        if (r1 == r8) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a1 -> B:29:0x00a4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r14, defpackage.la3 r15) throws defpackage.xvj {
        /*
            r13 = this;
            boolean r2 = r15 instanceof defpackage.d1k
            if (r2 == 0) goto L13
            r2 = r15
            d1k r2 = (defpackage.d1k) r2
            int r3 = r2.B
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L13
            int r3 = r3 - r4
            r2.B = r3
            goto L18
        L13:
            d1k r2 = new d1k
            r2.<init>(r13, r15)
        L18:
            java.lang.Object r1 = r2.z
            int r3 = r2.B
            r7 = 2
            r4 = 1
            r5 = 0
            jc3 r8 = defpackage.jc3.q
            if (r3 == 0) goto L49
            if (r3 == r4) goto L41
            if (r3 != r7) goto L3b
            long r3 = r2.y
            java.util.Iterator r0 = r2.x
            java.util.Collection r5 = r2.w
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.String r9 = r2.v
            defpackage.d26.N(r1)
            r10 = r2
            r2 = r3
            r11 = r5
            r12 = r9
            r9 = r0
            goto La4
        L3b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r5
        L41:
            long r3 = r2.y
            java.lang.String r0 = r2.v
            defpackage.d26.N(r1)
            goto L64
        L49:
            defpackage.d26.N(r1)
            java.lang.Long r1 = defpackage.edg.J0(r14)
            if (r1 == 0) goto Lb2
            long r9 = r1.longValue()
            r2.v = r14
            r2.y = r9
            r2.B = r4
            java.io.Serializable r1 = r13.e(r14, r2)
            if (r1 == r8) goto La3
            r0 = r14
            r3 = r9
        L64:
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Lb2
            r5 = 4
            java.util.ArrayList r1 = defpackage.ql2.D0(r1, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r1 = r1.iterator()
            r12 = r0
            r9 = r1
            r10 = r2
            r2 = r3
            r11 = r5
        L7b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r9.next()
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            av2 r0 = new av2
            r4 = 0
            r1 = 7
            r6 = r13
            r0.<init>(r1, r2, r4, r5, r6)
            r10.v = r12
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            r10.w = r1
            r10.x = r9
            r10.y = r2
            r10.B = r7
            java.lang.Object r1 = defpackage.bv3.q(r10, r0)
            if (r1 != r8) goto La4
        La3:
            return r8
        La4:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            defpackage.vl2.x0(r11, r1)
            goto L7b
        Laa:
            java.util.List r11 = (java.util.List) r11
            z0k r0 = new z0k
            r0.<init>(r12, r11)
            return r0
        Lb2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1k.d(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable e(String str, la3 la3Var) throws xvj {
        e1k e1kVar;
        long j;
        Long lF;
        if (la3Var instanceof e1k) {
            e1kVar = (e1k) la3Var;
            int i = e1kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                e1kVar.y = i - Integer.MIN_VALUE;
            } else {
                e1kVar = new e1k(this, la3Var);
            }
        } else {
            e1kVar = new e1k(this, la3Var);
        }
        e1k e1kVar2 = e1kVar;
        Object obj = e1kVar2.w;
        int i2 = e1kVar2.y;
        if (i2 == 0) {
            d26.N(obj);
            Long lJ0 = edg.J0(str);
            if (lJ0 != null) {
                long jLongValue = lJ0.longValue();
                e1kVar2.v = jLongValue;
                e1kVar2.y = 1;
                bm2 bm2Var = this.a.a;
                Object objE = bm2Var.e(qo6.b, bjb.k(jLongValue, "shows/", "/seasons"), tw.v, new qcj(bm2Var, (byte) 0), e1kVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
                obj = objE;
                j = jLongValue;
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = e1kVar2.v;
        d26.N(obj);
        pbd pbdVar = (pbd) obj;
        if (pbdVar.a != 404) {
            if (!pbdVar.a()) {
                throw new xvj("HTTP " + pbdVar.a + " reading seasons of " + j);
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                lzj lzjVar = (lzj) obj2;
                if (e77.i(lzjVar.h(), "season") && lzjVar.d() != null && lzjVar.g() != null && (lF = lzjVar.f()) != null && lF.longValue() == j) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(z0k z0kVar, vkj vkjVar, la3 la3Var) {
        f1k f1kVar;
        h1k h1kVar;
        z0k z0kVar2;
        if (la3Var instanceof f1k) {
            f1kVar = (f1k) la3Var;
            int i = f1kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                f1kVar.y = i - Integer.MIN_VALUE;
            } else {
                f1kVar = new f1k(this, la3Var);
            }
        } else {
            f1kVar = new f1k(this, la3Var);
        }
        Object objB = f1kVar.w;
        int i2 = f1kVar.y;
        if (i2 == 0) {
            d26.N(objB);
            List listA = z0kVar.a();
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((y0k) it.next()).a().isEmpty());
                Long lJ0 = edg.J0(z0kVar.b());
                if (lJ0 == null) {
                    return Boolean.FALSE;
                }
                cze czeVarT = bgd.T(lJ0.longValue(), vkjVar);
                wv0 wv0Var = wv0.x;
                h1kVar = this;
                f65 f65Var = new f65(h1kVar, czeVarT, z0kVar, null, (byte) 11);
                f1kVar.v = z0kVar;
                f1kVar.y = 1;
                objB = h1kVar.b.b(wv0Var, f65Var, f1kVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                z0kVar2 = z0kVar;
            }
            return Boolean.FALSE;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z0kVar2 = f1kVar.v;
        d26.N(objB);
        h1kVar = this;
        if (((Integer) objB) == null) {
            return Boolean.FALSE;
        }
        String strB = z0kVar2.b();
        gu3 gu3Var = gu3.a;
        h1kVar.h.g(strB, new Long(gu3.A()));
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0363  */
    /* JADX WARN: Code duplicated, block: B:121:0x036c  */
    /* JADX WARN: Code duplicated, block: B:136:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x010c  */
    /* JADX WARN: Code duplicated, block: B:30:0x011d  */
    /* JADX WARN: Code duplicated, block: B:32:0x012b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0134  */
    /* JADX WARN: Code duplicated, block: B:36:0x013f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
    /* JADX WARN: Code duplicated, block: B:40:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v23, types: [ja3, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [lij, y0k] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0363 -> B:120:0x036a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0379 -> B:124:0x0383). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.z0k r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1k.g(z0k, la3):java.lang.Object");
    }
}
