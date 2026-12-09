package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class wvj implements xyb {
    public static final Set h = ze0.f1(new String[]{"PRIVATE", "FRIENDS_ONLY"});
    public static final Set i = ze0.f1(new Integer[]{400, 404});
    public final mbj a;
    public final tzj b;
    public final vdj c;
    public final rji d;
    public final rji e;
    public final rg5 f;
    public final rg5 g;

    public wvj(mbj mbjVar, tzj tzjVar, vdj vdjVar) {
        mbjVar.getClass();
        tzjVar.getClass();
        vdjVar.getClass();
        this.a = mbjVar;
        this.b = tzjVar;
        this.c = vdjVar;
        ov0 ov0Var = wv0.Companion;
        this.d = new rji(8, 30000L);
        this.e = new rji(4, 60000L);
        this.f = mbjVar.j;
        this.g = mbjVar.l;
    }

    public static void B(pbd pbdVar) {
        int i2 = pbdVar.a;
        if (i2 != 403 || !ql2.E0(h, wij.b(pbdVar).a())) {
            throw new IOException(bjb.C(i2, "HTTP "));
        }
        throw new dyb();
    }

    public static rvb C(r2k r2kVar) {
        qh9 qh9VarU = bgd.U(r2kVar, "US");
        if (qh9VarU == null) {
            return null;
        }
        Map map = qh9VarU.j;
        String str = qh9VarU.a;
        String str2 = qh9VarU.c;
        Integer num = qh9VarU.d;
        String str3 = qh9VarU.f;
        String str4 = qh9VarU.g;
        String str5 = qh9VarU.e;
        Integer num2 = qh9VarU.k;
        String str6 = (String) map.get(zs6.v);
        return new rvb(str, str2, num, str3, str4, str5, num2, null, str6 != null ? edg.G0(10, str6) : null, (String) map.get(zs6.u), qh9VarU.q, e77.i(r2kVar.q(), "show"), false, false, qh9VarU.m, qh9VarU.n, 12288);
    }

    public static long D(String str) throws svb {
        Long lJ0 = edg.J0(str);
        if (lJ0 != null) {
            return lJ0.longValue();
        }
        throw new svb();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x(wvj wvjVar, long j, int i2, String str, la3 la3Var) {
        jvj jvjVar;
        if (la3Var instanceof jvj) {
            jvjVar = (jvj) la3Var;
            int i3 = jvjVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jvjVar.x = i3 - Integer.MIN_VALUE;
            } else {
                jvjVar = new jvj(la3Var);
            }
        } else {
            jvjVar = new jvj(la3Var);
        }
        Object objA = jvjVar.w;
        int i4 = jvjVar.x;
        if (i4 == 0) {
            d26.N(objA);
            jvjVar.v = i2;
            jvjVar.x = 1;
            objA = wvjVar.A(j, jvjVar, str);
            Object obj = jc3.q;
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = jvjVar.v;
            d26.N(objA);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) objA) {
            if (((bvj) obj2).c() == i2) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int iA = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList.get(i5);
            i5++;
            iA += ((bvj) obj3).a();
        }
        return new Integer(iA);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable A(long j, la3 la3Var, String str) {
        uvj uvjVar;
        bvj bvjVar;
        if (la3Var instanceof uvj) {
            uvjVar = (uvj) la3Var;
            int i2 = uvjVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uvjVar.y = i2 - Integer.MIN_VALUE;
            } else {
                uvjVar = new uvj(this, la3Var);
            }
        } else {
            uvjVar = new uvj(this, la3Var);
        }
        Object objB = uvjVar.w;
        int i3 = uvjVar.y;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(objB);
            Long l = new Long(j);
            rvj rvjVar = new rvj(this, j, ja3Var, (byte) 1);
            uvjVar.v = str;
            uvjVar.y = 1;
            objB = this.e.b(l, false, rvjVar, uvjVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = uvjVar.v;
            d26.N(objB);
        }
        Map map = (Map) objB;
        List<Map> listY1 = e77.i(str, "all") ? ql2.y1(map.values()) : bn1.P(map.get(str));
        ArrayList arrayList = new ArrayList();
        for (Map map2 : listY1) {
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : map2.entrySet()) {
                String str2 = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                Double dP0 = ddg.p0(str2);
                if (dP0 == null) {
                    bvjVar = null;
                } else {
                    if (dP0.doubleValue() <= 0.0d) {
                        dP0 = null;
                    }
                    if (dP0 != null) {
                        bvjVar = new bvj(zsk.u(ul8.Q(dP0.doubleValue()), 1, 10), iIntValue, str2);
                    } else {
                        bvjVar = null;
                    }
                }
                if (bvjVar != null) {
                    arrayList2.add(bvjVar);
                }
            }
            vl2.x0(arrayList, arrayList2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(int i2, int i3, la3 la3Var, String str, String str2, String str3) throws svb {
        vvj vvjVar;
        if (la3Var instanceof vvj) {
            vvjVar = (vvj) la3Var;
            int i4 = vvjVar.x;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vvjVar.x = i4 - Integer.MIN_VALUE;
            } else {
                vvjVar = new vvj(this, la3Var);
            }
        } else {
            vvjVar = new vvj(this, la3Var);
        }
        Object objE = vvjVar.v;
        int i5 = vvjVar.x;
        if (i5 == 0) {
            d26.N(objE);
            long jD = D(str);
            vvjVar.x = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, tb2.q(ee6.j(jD, "users/", "/tracking/", str2), "/", str3), new k9i((byte) 13, i2, i3, (Object) str3), new drj(bm2Var, (byte) 24), vvjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i5 != 1) {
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
        B(pbdVar);
        throw null;
    }

    @Override // defpackage.xyb
    public final Object a(String str, xta xtaVar) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    public final Object b(int i2, int i3, la3 la3Var, String str) throws svb {
        fvj fvjVar;
        int i4;
        if (la3Var instanceof fvj) {
            fvjVar = (fvj) la3Var;
            int i5 = fvjVar.z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                fvjVar.z = i5 - Integer.MIN_VALUE;
            } else {
                fvjVar = new fvj(this, la3Var);
            }
        } else {
            fvjVar = new fvj(this, la3Var);
        }
        fvj fvjVar2 = fvjVar;
        Object objE = fvjVar2.x;
        int i6 = fvjVar2.z;
        if (i6 == 0) {
            d26.N(objE);
            long jD = D(str);
            fvjVar2.v = i2;
            fvjVar2.w = i3;
            fvjVar2.z = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, bjb.k(jD, "users/", "/lists"), new bwj((byte) 5, false), new drj(bm2Var, (byte) 21), fvjVar2);
            jc3 jc3Var = jc3.q;
            i4 = i3;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i6 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = fvjVar2.w;
            i2 = fvjVar2.v;
            d26.N(objE);
            i4 = i7;
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            B(pbdVar);
            throw null;
        }
        Iterable iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ka4 ka4VarR = bgd.r((kmj) it.next());
            if (ka4VarR != null) {
                arrayList.add(ka4VarR);
            }
        }
        return new z2b(arrayList, new b3b(i2, i4, 1, arrayList.size()));
    }

    @Override // defpackage.xyb
    public final Object c(String str, ja3 ja3Var) {
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    public final Object d(String str, tyb tybVar, boolean z, int i2, int i3, ja3 ja3Var) throws svb {
        kvj kvjVar;
        String str2;
        int i4;
        if (ja3Var instanceof kvj) {
            kvjVar = (kvj) ja3Var;
            int i5 = kvjVar.y;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                kvjVar.y = i5 - Integer.MIN_VALUE;
            } else {
                kvjVar = new kvj(this, (la3) ja3Var);
            }
        } else {
            kvjVar = new kvj(this, (la3) ja3Var);
        }
        kvj kvjVar2 = kvjVar;
        Object objE = kvjVar2.w;
        int i6 = kvjVar2.y;
        if (i6 == 0) {
            d26.N(objE);
            int iOrdinal = tybVar.ordinal();
            if (iOrdinal == 0) {
                str2 = "watched";
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        return new are();
                    }
                    qp3.c();
                    return null;
                }
                str2 = "planning";
            }
            String str3 = str2;
            String str4 = z ? "shows" : "movies";
            kvjVar2.v = i3;
            kvjVar2.y = 1;
            objE = E(i2, i3, kvjVar2, str, str3, str4);
            Object obj = jc3.q;
            if (objE == obj) {
                return obj;
            }
            i4 = i3;
        } else {
            if (i6 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = kvjVar2.v;
            d26.N(objE);
            i4 = i7;
        }
        List list = (List) objE;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rvb rvbVarC = C((r2k) it.next());
            if (rvbVarC != null) {
                arrayList.add(rvbVarC);
            }
        }
        return new are(arrayList, list.size() >= i4);
    }

    @Override // defpackage.xyb
    public final rg5 e() {
        return this.g;
    }

    @Override // defpackage.xyb
    public final Object f(int i2, String str, String str2, int i3, ja3 ja3Var) {
        return new xe6();
    }

    @Override // defpackage.xyb
    public final Object g(int i2, String str, String str2, int i3, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    public final Object h(int i2, int i3, la3 la3Var, String str, String str2, String str3) throws svb {
        cvj cvjVar;
        Boolean bool;
        int i4;
        Integer numG0;
        Integer numG1;
        if (la3Var instanceof cvj) {
            cvjVar = (cvj) la3Var;
            int i5 = cvjVar.z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cvjVar.z = i5 - Integer.MIN_VALUE;
            } else {
                cvjVar = new cvj(this, la3Var);
            }
        } else {
            cvjVar = new cvj(this, la3Var);
        }
        cvj cvjVar2 = cvjVar;
        Object objE = cvjVar2.x;
        int i6 = cvjVar2.z;
        int iIntValue = 1;
        if (i6 == 0) {
            d26.N(objE);
            long jD = D(str);
            if (e77.i(str2, "reviews")) {
                bool = Boolean.TRUE;
            } else {
                bool = e77.i(str2, "shouts") ? Boolean.FALSE : null;
            }
            cvjVar2.v = i2;
            cvjVar2.w = i3;
            cvjVar2.z = 1;
            bm2 bm2Var = this.c.a;
            objE = bm2Var.e(qo6.b, b3.l(jD, "users/", "/comments/", str3), new k9i((byte) 14, i2, i3, (Object) bool), new qcj(bm2Var, (byte) 15), cvjVar2);
            jc3 jc3Var = jc3.q;
            i4 = i3;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i6 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = cvjVar2.w;
            i2 = cvjVar2.v;
            d26.N(objE);
            i4 = i7;
        }
        pbd pbdVar = (pbd) objE;
        boolean zA = pbdVar.a();
        ubd ubdVar = pbdVar.c;
        if (!zA) {
            B(pbdVar);
            throw null;
        }
        List list = (List) pbdVar.d;
        if (list == null) {
            list = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qti qtiVarV = qqh.v((ddj) it.next());
            if (qtiVarV != null) {
                arrayList.add(qtiVarV);
            }
        }
        String strA = ubdVar.a("X-Pagination-Page-Count");
        if (strA != null && (numG1 = edg.G0(10, strA)) != null) {
            iIntValue = numG1.intValue();
        }
        String strA2 = ubdVar.a("X-Pagination-Item-Count");
        return new z2b(arrayList, new b3b(i2, i4, iIntValue, (strA2 == null || (numG0 = edg.G0(10, strA2)) == null) ? list.size() : numG0.intValue()));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        if (r9 != r7) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.svj
            if (r0 == 0) goto L13
            r0 = r9
            svj r0 = (defpackage.svj) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            svj r0 = new svj
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L4a
            if (r1 == r5) goto L46
            if (r1 == r4) goto L40
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            nui r8 = r0.v
            defpackage.d26.N(r9)
            goto La0
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r6
        L3a:
            nui r1 = r0.v
            defpackage.d26.N(r9)
            goto L94
        L40:
            nui r1 = r0.v
            defpackage.d26.N(r9)     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> La8
            goto L7d
        L46:
            defpackage.d26.N(r9)
            goto L55
        L4a:
            defpackage.d26.N(r9)
            r0.y = r5
            java.lang.Object r9 = r8.u(r0)
            if (r9 == r7) goto L9e
        L55:
            r1 = r9
            nui r1 = (defpackage.nui) r1
            if (r1 != 0) goto L67
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Not signed in"
            r8.<init>(r9)
            acd r9 = new acd
            r9.<init>(r8)
            return r9
        L67:
            java.lang.String r9 = r1.d()
            java.lang.String r5 = r1.c()
            if (r5 != 0) goto Laa
            if (r9 == 0) goto Laa
            r0.v = r1     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> La8
            r0.y = r4     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> La8
            java.lang.Object r9 = r8.z(r9, r0)     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> La8
            if (r9 == r7) goto L9e
        L7d:
            t4k r9 = (defpackage.t4k) r9     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> La8
            java.lang.String r9 = r9.e()     // Catch: java.lang.Exception -> L84 java.util.concurrent.CancellationException -> La8
            goto L85
        L84:
            r9 = r6
        L85:
            if (r9 == 0) goto La7
            r0.v = r1
            r0.y = r3
            mbj r3 = r8.a
            r4 = 0
            java.lang.Object r9 = r3.f(r0, r9, r6, r4)
            if (r9 == r7) goto L9e
        L94:
            r0.v = r1
            r0.y = r2
            java.lang.Object r9 = r8.u(r0)
            if (r9 != r7) goto L9f
        L9e:
            return r7
        L9f:
            r8 = r1
        La0:
            nui r9 = (defpackage.nui) r9
            if (r9 != 0) goto La6
            r1 = r8
            goto La7
        La6:
            r1 = r9
        La7:
            return r1
        La8:
            r8 = move-exception
            throw r8
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wvj.i(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r13 == r10) goto L21;
     */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.String r12, defpackage.ja3 r13) throws defpackage.svb {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wvj.j(java.lang.String, ja3):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:57:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:97:0x0297  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.xyb
    public final Object k(int i2, int i3, la3 la3Var, String str, String str2) throws svb {
        pvj pvjVar;
        String str3;
        Iterator it;
        char c;
        mui muiVar;
        mui muiVar2;
        if (la3Var instanceof pvj) {
            pvjVar = (pvj) la3Var;
            int i4 = pvjVar.x;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pvjVar.x = i4 - Integer.MIN_VALUE;
            } else {
                pvjVar = new pvj(this, la3Var);
            }
        } else {
            pvjVar = new pvj(this, la3Var);
        }
        Object objE = pvjVar.v;
        int i5 = pvjVar.x;
        char c2 = 1;
        mui muiVar3 = null;
        if (i5 == 0) {
            d26.N(objE);
            if (str == null) {
                return new xe6();
            }
            if (str2 != null) {
                str3 = "movies";
                switch (str2.hashCode()) {
                    case -1544438277:
                        if (!str2.equals("episode")) {
                            str3 = "all";
                        } else {
                            str3 = "episodes";
                        }
                        break;
                    case -1068259517:
                        if (!str2.equals("movies")) {
                            str3 = "all";
                        }
                        break;
                    case -632946216:
                        if (!str2.equals("episodes")) {
                            str3 = "all";
                        } else {
                            str3 = "episodes";
                        }
                        break;
                    case 104087344:
                        if (!str2.equals("movie")) {
                            str3 = "all";
                        }
                        break;
                    case 109413654:
                        if (!str2.equals("shows")) {
                            str3 = "all";
                        } else {
                            str3 = "episodes";
                        }
                        break;
                    default:
                        str3 = "all";
                        break;
                }
            } else {
                str3 = "all";
            }
            long jD = D(str);
            pvjVar.x = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, b3.l(jD, "users/", "/tracking/watched/", str3), new k9i((byte) 12, i2, i3, (Object) str3), new drj(bm2Var, (byte) 25), pvjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i5 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            B(pbdVar);
            throw null;
        }
        Iterable iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            r2k r2kVar = (r2k) it2.next();
            Long lD = r2kVar.d();
            if (lD != null) {
                long jLongValue = lD.longValue();
                String strS = r2kVar.s();
                if (strS != null) {
                    ryi ryiVar = new ryi((byte) 26);
                    String strQ = r2kVar.q();
                    if (e77.i(strQ, "episode")) {
                        sxj sxjVarN = r2kVar.n();
                        if (sxjVarN == null) {
                            it = it2;
                            c = c2;
                            muiVar = muiVar3;
                        } else {
                            Long lB = sxjVarN.b();
                            if (lB == null) {
                                lB = r2kVar.f();
                            }
                            if (lB != null) {
                                c = c2;
                                int iLongValue = (int) lB.longValue();
                                Integer numL = r2kVar.l();
                                if (numL != null) {
                                    int iIntValue = numL.intValue();
                                    Integer numH = r2kVar.h();
                                    if (numH != null) {
                                        int iIntValue2 = numH.intValue();
                                        long j = (jLongValue << c) + 1;
                                        String strE = sxjVarN.e();
                                        String str4 = strE == null ? "" : strE;
                                        vkj vkjVarC = sxjVarN.c();
                                        it = it2;
                                        hai haiVar = new hai(str4, null, new yyh(iLongValue, 118, vkjVarC != null ? vkjVarC.b() : null, null, null), null, null, null, null, new bzh(124, (List) ryiVar.j(bgd.f(sxjVarN.a())), (List) ryiVar.j(bgd.M(sxjVarN.d())), null), null, null, 267386874);
                                        String strP = r2kVar.p();
                                        Integer numValueOf = Integer.valueOf((int) jLongValue);
                                        vkj vkjVarE = r2kVar.e();
                                        muiVar2 = new mui(j, strS, "watch", "episode", null, new ixh(iIntValue, iIntValue2, strP, new fxh(6, numValueOf, vkjVarE != null ? vkjVarE.b() : null), new bzh(63, null, null, (List) ryiVar.j(bgd.f(r2kVar.o())))), haiVar, tb2.m("episode-", jLongValue), 16);
                                        muiVar = muiVar2;
                                    }
                                }
                                it = it2;
                            } else {
                                it = it2;
                                c = c2;
                            }
                            muiVar = null;
                        }
                    } else {
                        it = it2;
                        c = c2;
                        if (e77.i(strQ, "movie")) {
                            long j2 = jLongValue << c;
                            String strP2 = r2kVar.p();
                            String str5 = strP2 == null ? "" : strP2;
                            String strQ2 = bgd.q(r2kVar.k());
                            Integer numG0 = strQ2 != null ? edg.G0(10, xcg.x1(4, strQ2)) : null;
                            int i6 = (int) jLongValue;
                            vkj vkjVarE2 = r2kVar.e();
                            muiVar2 = new mui(j2, strS, "watch", "movie", new l1i(str5, numG0, new yyh(i6, 118, vkjVarE2 != null ? vkjVarE2.b() : null, null, null), null, null, null, null, new bzh(124, (List) ryiVar.j(bgd.f(r2kVar.b())), (List) ryiVar.j(bgd.M(r2kVar.i())), null), null, 133169144), null, null, tb2.m("movie-", jLongValue), 96);
                            muiVar = muiVar2;
                        } else {
                            muiVar = null;
                        }
                    }
                } else {
                    it = it2;
                    c = c2;
                    muiVar = muiVar3;
                }
            } else {
                it = it2;
                c = c2;
                muiVar = null;
            }
            if (muiVar != null) {
                arrayList.add(muiVar);
            }
            it2 = it;
            c2 = c;
            muiVar3 = null;
        }
        return new xe6(arrayList, ayc.z(pbdVar).b());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xyb
    public final Object l(String str, String str2, String str3, la3 la3Var) throws svb {
        dvj dvjVar;
        k3b k3bVar;
        String str4;
        int i2;
        Integer numG0;
        if (la3Var instanceof dvj) {
            dvjVar = (dvj) la3Var;
            int i3 = dvjVar.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dvjVar.A = i3 - Integer.MIN_VALUE;
            } else {
                dvjVar = new dvj(this, la3Var);
            }
        } else {
            dvjVar = new dvj(this, la3Var);
        }
        dvj dvjVar2 = dvjVar;
        Object obj = dvjVar2.y;
        int i4 = dvjVar2.A;
        String str5 = null;
        if (i4 == 0) {
            d26.N(obj);
            if (str3 != null) {
                List listL1 = xcg.l1(str3, new char[]{':'}, 6);
                Object obj2 = listL1.get(0);
                String str6 = (String) ql2.N0(1, listL1);
                k3bVar = new k3b(obj2, new Integer((str6 == null || (numG0 = edg.G0(10, str6)) == null) ? 1 : numG0.intValue()));
            } else {
                k3bVar = new k3b(e77.i(str2, "shows") ? "shows" : "movies", new Integer(1));
            }
            String str7 = (String) k3bVar.q;
            int iIntValue = ((Number) k3bVar.t).intValue();
            long jD = D(str);
            dvjVar2.v = str2;
            dvjVar2.w = str7;
            dvjVar2.x = iIntValue;
            dvjVar2.A = 1;
            bm2 bm2Var = this.b.a;
            byte b = 17;
            Object objE = bm2Var.e(qo6.b, b3.l(jD, "users/", "/favorites/", str7), new xn8(iIntValue, str7, b), new drj(bm2Var, b), dvjVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
            str4 = str7;
            obj = objE;
            i2 = iIntValue;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = dvjVar2.x;
            str4 = dvjVar2.w;
            str2 = dvjVar2.v;
            d26.N(obj);
        }
        pbd pbdVar = (pbd) obj;
        if (!pbdVar.a()) {
            B(pbdVar);
            throw null;
        }
        if (ayc.z(pbdVar).b()) {
            str5 = str4 + ":" + (i2 + 1);
        } else if (e77.i(str2, "all") && e77.i(str4, "movies")) {
            str5 = "shows:1";
        }
        Iterable iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            rvb rvbVarC = C((r2k) it.next());
            if (rvbVarC != null) {
                arrayList.add(rvbVarC);
            }
        }
        return new esa(arrayList, str5);
    }

    @Override // defpackage.xyb
    public final Object m(int i2, String str, String str2, int i3, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // defpackage.xyb
    public final Object n(String str, ja3 ja3Var) {
        lvj lvjVar;
        z4k z4kVar;
        int i2;
        boolean z;
        h3j h3jVar;
        int i3;
        boolean z2;
        Integer numA;
        Integer numF;
        Integer numD;
        Long lE;
        Long lC;
        Long lB;
        i5k i5kVarC;
        String str2 = str;
        if (ja3Var instanceof lvj) {
            lvjVar = (lvj) ja3Var;
            int i4 = lvjVar.E;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lvjVar.E = i4 - Integer.MIN_VALUE;
            } else {
                lvjVar = new lvj(this, (la3) ja3Var);
            }
        } else {
            lvjVar = new lvj(this, (la3) ja3Var);
        }
        Object objZ = lvjVar.C;
        int i5 = lvjVar.E;
        Object obj = jc3.q;
        try {
            if (i5 == 0) {
                d26.N(objZ);
                lvjVar.v = str2;
                lvjVar.E = 1;
                objZ = z(str2, lvjVar);
                if (objZ != obj) {
                }
                return obj;
            }
            if (i5 == 1) {
                str2 = lvjVar.v;
                d26.N(objZ);
            } else {
                if (i5 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z3 = lvjVar.B;
                boolean z4 = lvjVar.A;
                int i6 = lvjVar.z;
                int i7 = lvjVar.y;
                h3j h3jVar2 = lvjVar.x;
                z4kVar = lvjVar.w;
                d26.N(objZ);
                z = z3;
                z2 = z4;
                i3 = i6;
                i2 = i7;
                h3jVar = h3jVar2;
            }
            return new uui(h3jVar, i2, i3, 0, (stc) objZ, z2, z, z4kVar.c(), 8);
            t4k t4kVar = (t4k) objZ;
            e4k e4kVarA = t4kVar.a();
            l5k l5kVarA = (e4kVarA == null || (i5kVarC = e4kVarA.c()) == null) ? null : i5kVarC.a();
            z4k z4kVarI = t4kVar.i();
            if (z4kVarI != null) {
                int iLongValue = (l5kVarA == null || (lB = l5kVarA.b()) == null) ? 0 : (int) lB.longValue();
                int iLongValue2 = (l5kVarA == null || (lC = l5kVarA.c()) == null) ? 0 : (int) lC.longValue();
                int iLongValue3 = (l5kVarA == null || (lE = l5kVarA.e()) == null) ? 0 : (int) lE.longValue();
                int iIntValue = (l5kVarA == null || (numD = l5kVarA.d()) == null) ? 0 : numD.intValue();
                Integer numD2 = z4kVarI.d();
                h3j h3jVar3 = new h3j(iLongValue, iLongValue2, iLongValue3, iIntValue, numD2 != null ? numD2.intValue() : 0, (l5kVarA == null || (numF = l5kVarA.f()) == null) ? 0 : numF.intValue(), (l5kVarA == null || (numA = l5kVarA.a()) == null) ? 0 : numA.intValue());
                Integer numA2 = z4kVarI.a();
                int iIntValue2 = numA2 != null ? numA2.intValue() : 0;
                Integer numB = z4kVarI.b();
                int iIntValue3 = numB != null ? numB.intValue() : 0;
                boolean z5 = z4kVarI.a() != null;
                boolean z6 = z4kVarI.b() != null;
                lvjVar.v = null;
                lvjVar.w = z4kVarI;
                lvjVar.x = h3jVar3;
                lvjVar.y = iIntValue2;
                lvjVar.z = iIntValue3;
                lvjVar.A = z5;
                lvjVar.B = z6;
                lvjVar.E = 2;
                Object objY = y(str2, lvjVar);
                if (objY != obj) {
                    z4kVar = z4kVarI;
                    i2 = iIntValue2;
                    z = z6;
                    h3jVar = h3jVar3;
                    i3 = iIntValue3;
                    z2 = z5;
                    objZ = objY;
                    return new uui(h3jVar, i2, i3, 0, (stc) objZ, z2, z, z4kVar.c(), 8);
                }
                return obj;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r13 == r10) goto L21;
     */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.String r12, defpackage.ja3 r13) throws defpackage.svb {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.nvj
            if (r0 == 0) goto L14
            r0 = r13
            nvj r0 = (defpackage.nvj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r4 = r0
            goto L1c
        L14:
            nvj r0 = new nvj
            la3 r13 = (defpackage.la3) r13
            r0.<init>(r11, r13)
            goto L12
        L1c:
            java.lang.Object r13 = r4.x
            int r0 = r4.z
            r1 = 1
            r8 = 0
            r9 = 2
            jc3 r10 = defpackage.jc3.q
            if (r0 == 0) goto L3f
            if (r0 == r1) goto L37
            if (r0 != r9) goto L31
            java.util.List r11 = r4.w
            defpackage.d26.N(r13)
            goto L6c
        L31:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r8
        L37:
            java.lang.String r12 = r4.v
            defpackage.d26.N(r13)
            r1 = r11
            r5 = r12
            goto L55
        L3f:
            defpackage.d26.N(r13)
            r4.v = r12
            r4.z = r1
            r2 = 1
            r3 = 12
            java.lang.String r6 = "planning"
            java.lang.String r7 = "movies"
            r1 = r11
            r5 = r12
            java.lang.Object r13 = r1.E(r2, r3, r4, r5, r6, r7)
            if (r13 == r10) goto L6b
        L55:
            r11 = r13
            java.util.List r11 = (java.util.List) r11
            r4.v = r8
            r4.w = r11
            r4.z = r9
            r2 = 1
            r3 = 12
            java.lang.String r6 = "planning"
            java.lang.String r7 = "shows"
            java.lang.Object r13 = r1.E(r2, r3, r4, r5, r6, r7)
            if (r13 != r10) goto L6c
        L6b:
            return r10
        L6c:
            java.util.List r13 = (java.util.List) r13
            java.util.ArrayList r11 = defpackage.ql2.f1(r13, r11)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            int r13 = r11.size()
            r0 = 0
        L7c:
            if (r0 >= r13) goto L90
            java.lang.Object r1 = r11.get(r0)
            int r0 = r0 + 1
            r2k r1 = (defpackage.r2k) r1
            rvb r1 = C(r1)
            if (r1 == 0) goto L7c
            r12.add(r1)
            goto L7c
        L90:
            y7j r11 = new y7j
            r11.<init>(r9, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wvj.o(java.lang.String, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.xyb
    public final Object p(String str, ja3 ja3Var) {
        tvj tvjVar;
        if (ja3Var instanceof tvj) {
            tvjVar = (tvj) ja3Var;
            int i2 = tvjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tvjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                tvjVar = new tvj(this, (la3) ja3Var);
            }
        } else {
            tvjVar = new tvj(this, (la3) ja3Var);
        }
        Object objF = tvjVar.v;
        int i3 = tvjVar.x;
        try {
            if (i3 == 0) {
                d26.N(objF);
                tzj tzjVar = this.b;
                tvjVar.x = 1;
                objF = tzjVar.f(str, tvjVar);
                jc3 jc3Var = jc3.q;
                if (objF == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objF);
            }
            pbd pbdVar = (pbd) objF;
            if (!pbdVar.a()) {
                throw new IOException("user search failed: HTTP " + pbdVar.a);
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                sui suiVarR = qqh.r((h4k) it.next());
                if (suiVarR != null) {
                    arrayList.add(suiVarR);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    public final Object q(int i2, int i3, ja3 ja3Var, String str) throws svb {
        evj evjVar;
        int i4;
        Integer numG0;
        Integer numG1;
        if (ja3Var instanceof evj) {
            evjVar = (evj) ja3Var;
            int i5 = evjVar.z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                evjVar.z = i5 - Integer.MIN_VALUE;
            } else {
                evjVar = new evj(this, (la3) ja3Var);
            }
        } else {
            evjVar = new evj(this, (la3) ja3Var);
        }
        evj evjVar2 = evjVar;
        Object objE = evjVar2.x;
        int i6 = evjVar2.z;
        int iIntValue = 1;
        if (i6 == 0) {
            d26.N(objE);
            long jD = D(str);
            evjVar2.v = i2;
            evjVar2.w = i3;
            evjVar2.z = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, bjb.k(jD, "users/", "/likes/lists"), new r9i(i2, i3, (byte) 2), new drj(bm2Var, (byte) 20), evjVar2);
            jc3 jc3Var = jc3.q;
            i4 = i3;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i6 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = evjVar2.w;
            i2 = evjVar2.v;
            d26.N(objE);
            i4 = i7;
        }
        pbd pbdVar = (pbd) objE;
        boolean zA = pbdVar.a();
        ubd ubdVar = pbdVar.c;
        if (!zA) {
            B(pbdVar);
            throw null;
        }
        Iterable iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            kmj kmjVarA = ((bmj) it.next()).a();
            ka4 ka4VarR = kmjVarA != null ? bgd.r(kmjVarA) : null;
            if (ka4VarR != null) {
                arrayList.add(ka4VarR);
            }
        }
        String strA = ubdVar.a("X-Pagination-Page-Count");
        if (strA != null && (numG1 = edg.G0(10, strA)) != null) {
            iIntValue = numG1.intValue();
        }
        String strA2 = ubdVar.a("X-Pagination-Item-Count");
        return new z2b(arrayList, new b3b(i2, i4, iIntValue, (strA2 == null || (numG0 = edg.G0(10, strA2)) == null) ? arrayList.size() : numG0.intValue()));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xyb
    public final Object r(String str, ja3 ja3Var) {
        gvj gvjVar;
        utb utbVar;
        zyb zybVar;
        String strA;
        String strA2;
        String string;
        String strA3;
        String string2;
        if (ja3Var instanceof gvj) {
            gvjVar = (gvj) ja3Var;
            int i2 = gvjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gvjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                gvjVar = new gvj(this, (la3) ja3Var);
            }
        } else {
            gvjVar = new gvj(this, (la3) ja3Var);
        }
        Object objZ = gvjVar.v;
        int i3 = gvjVar.x;
        try {
            if (i3 == 0) {
                d26.N(objZ);
                gvjVar.x = 1;
                objZ = z(str, gvjVar);
                Object obj = jc3.q;
                if (objZ == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objZ);
            }
            t4k t4kVar = (t4k) objZ;
            sui suiVarS = qqh.s(new w4k(t4kVar.b(), t4kVar.d(), t4kVar.c(), t4kVar.h()));
            if (suiVarS == null) {
                throw new svb();
            }
            e4k e4kVarA = t4kVar.a();
            boolean z = t4kVar.i() == null;
            String strE = t4kVar.e();
            n4k n4kVarD = t4kVar.d();
            String str2 = (n4kVarD == null || (strA3 = n4kVarD.a()) == null || (string2 = xcg.y1(strA3).toString()) == null || string2.length() <= 0) ? null : string2;
            q4k q4kVarF = t4kVar.f();
            String str3 = (q4kVarF == null || (strA2 = q4kVarF.a()) == null || (string = xcg.y1(strA2).toString()) == null || string.length() <= 0) ? null : string;
            if (e4kVarA == null || (strA = e4kVarA.a()) == null) {
                utbVar = null;
            } else {
                if (xcg.X0(strA)) {
                    strA = null;
                }
                if (strA != null) {
                    Integer numB = e4kVarA.b();
                    utbVar = new utb(strA, zsk.u(numB != null ? numB.intValue() : 0, 0, 100));
                } else {
                    utbVar = null;
                }
            }
            List<w0k> listJ = t4kVar.j();
            if (listJ == null) {
                listJ = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (w0k w0kVar : listJ) {
                String strB = w0kVar.b();
                if (strB == null) {
                    zybVar = null;
                } else {
                    if (xcg.X0(strB)) {
                        strB = null;
                    }
                    if (strB != null) {
                        zybVar = new zyb(strB, bgd.N(w0kVar.a()));
                    } else {
                        zybVar = null;
                    }
                }
                if (zybVar != null) {
                    arrayList.add(zybVar);
                }
            }
            return sui.a(suiVarS, z, strE, str2, str3, utbVar, arrayList, dbb.a0(t4kVar.g()));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    @Override // defpackage.xyb
    public final rg5 s() {
        return this.f;
    }

    @Override // defpackage.xyb
    public final Object t(int i2, String str, String str2, int i3, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4 A[PHI: r1 r3
      0x00a4: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v1 java.lang.Object) binds: [B:25:0x00a2, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v5 java.lang.String) binds: [B:25:0x00a2, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7 A[PHI: r1 r3 r6 r7 r8 r9
      0x00d7: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:30:0x00d5, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r3v9 java.lang.String) = (r3v6 java.lang.String), (r3v11 java.lang.String) binds: [B:30:0x00d5, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r6v6 java.lang.String) = (r6v4 java.lang.String), (r6v8 java.lang.String) binds: [B:30:0x00d5, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r7v5 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:30:0x00d5, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:30:0x00d5, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r9v3 java.lang.String) = (r9v1 java.lang.String), (r9v8 java.lang.String) binds: [B:30:0x00d5, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00db  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.xyb
    public final Object u(ja3 ja3Var) {
        ovj ovjVar;
        String str;
        String str2;
        Object objV;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Object objV2;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Object objV3;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        if (ja3Var instanceof ovj) {
            ovjVar = (ovj) ja3Var;
            int i2 = ovjVar.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ovjVar.F = i2 - Integer.MIN_VALUE;
            } else {
                ovjVar = new ovj(this, ja3Var);
            }
        } else {
            ovjVar = new ovj(this, ja3Var);
        }
        Object objV4 = ovjVar.D;
        int i3 = ovjVar.F;
        mbj mbjVar = this.a;
        jc3 jc3Var = jc3.q;
        switch (i3) {
            case 0:
                d26.N(objV4);
                rg5 rg5Var = mbjVar.k;
                ovjVar.F = 1;
                objV4 = bf3.v(rg5Var, ovjVar);
                if (objV4 != jc3Var) {
                    str = (String) objV4;
                    if (str == null) {
                        return null;
                    }
                    rg5 rg5Var2 = mbjVar.l;
                    ovjVar.v = str;
                    ovjVar.F = 2;
                    objV4 = bf3.v(rg5Var2, ovjVar);
                    if (objV4 != jc3Var) {
                        str2 = (String) objV4;
                        rg5 rg5Var3 = mbjVar.j;
                        ovjVar.v = str;
                        ovjVar.w = str2;
                        ovjVar.x = str2;
                        ovjVar.y = str;
                        ovjVar.F = 3;
                        objV = bf3.v(rg5Var3, ovjVar);
                        if (objV != jc3Var) {
                            str3 = str2;
                            str4 = str3;
                            str5 = str;
                            objV4 = objV;
                            str6 = (String) objV4;
                            rg5 rg5Var4 = mbjVar.z;
                            ovjVar.v = null;
                            ovjVar.w = str4;
                            ovjVar.x = str3;
                            ovjVar.y = str5;
                            ovjVar.z = str6;
                            ovjVar.A = str;
                            ovjVar.F = 4;
                            objV4 = bf3.v(rg5Var4, ovjVar);
                            if (objV4 != jc3Var) {
                                str7 = (String) objV4;
                                if (str7 != null || str7.equals(str4)) {
                                    str7 = null;
                                }
                                rg5 rg5Var5 = mbjVar.m;
                                ovjVar.v = null;
                                ovjVar.w = null;
                                ovjVar.x = str3;
                                ovjVar.y = str5;
                                ovjVar.z = str6;
                                ovjVar.A = str;
                                ovjVar.B = str7;
                                ovjVar.F = 5;
                                objV2 = bf3.v(rg5Var5, ovjVar);
                                if (objV2 != jc3Var) {
                                    String str18 = str;
                                    str8 = str7;
                                    objV4 = objV2;
                                    str9 = str5;
                                    str10 = str6;
                                    str11 = str18;
                                    str12 = (String) objV4;
                                    ba0 ba0Var = mbjVar.y;
                                    ovjVar.v = null;
                                    ovjVar.w = null;
                                    ovjVar.x = str3;
                                    ovjVar.y = str9;
                                    ovjVar.z = str10;
                                    ovjVar.A = str11;
                                    ovjVar.B = str8;
                                    ovjVar.C = str12;
                                    ovjVar.F = 6;
                                    objV3 = bf3.v(ba0Var, ovjVar);
                                    if (objV3 != jc3Var) {
                                        str13 = str12;
                                        str14 = str11;
                                        str15 = str10;
                                        str16 = str3;
                                        str17 = str9;
                                        objV4 = objV3;
                                        return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                d26.N(objV4);
                str = (String) objV4;
                if (str == null) {
                    return null;
                }
                rg5 rg5Var6 = mbjVar.l;
                ovjVar.v = str;
                ovjVar.F = 2;
                objV4 = bf3.v(rg5Var6, ovjVar);
                if (objV4 != jc3Var) {
                    str2 = (String) objV4;
                    rg5 rg5Var7 = mbjVar.j;
                    ovjVar.v = str;
                    ovjVar.w = str2;
                    ovjVar.x = str2;
                    ovjVar.y = str;
                    ovjVar.F = 3;
                    objV = bf3.v(rg5Var7, ovjVar);
                    if (objV != jc3Var) {
                        str3 = str2;
                        str4 = str3;
                        str5 = str;
                        objV4 = objV;
                        str6 = (String) objV4;
                        rg5 rg5Var8 = mbjVar.z;
                        ovjVar.v = null;
                        ovjVar.w = str4;
                        ovjVar.x = str3;
                        ovjVar.y = str5;
                        ovjVar.z = str6;
                        ovjVar.A = str;
                        ovjVar.F = 4;
                        objV4 = bf3.v(rg5Var8, ovjVar);
                        if (objV4 != jc3Var) {
                            str7 = (String) objV4;
                            if (str7 != null) {
                                str7 = null;
                            } else {
                                str7 = null;
                            }
                            rg5 rg5Var9 = mbjVar.m;
                            ovjVar.v = null;
                            ovjVar.w = null;
                            ovjVar.x = str3;
                            ovjVar.y = str5;
                            ovjVar.z = str6;
                            ovjVar.A = str;
                            ovjVar.B = str7;
                            ovjVar.F = 5;
                            objV2 = bf3.v(rg5Var9, ovjVar);
                            if (objV2 != jc3Var) {
                                String str19 = str;
                                str8 = str7;
                                objV4 = objV2;
                                str9 = str5;
                                str10 = str6;
                                str11 = str19;
                                str12 = (String) objV4;
                                ba0 ba0Var2 = mbjVar.y;
                                ovjVar.v = null;
                                ovjVar.w = null;
                                ovjVar.x = str3;
                                ovjVar.y = str9;
                                ovjVar.z = str10;
                                ovjVar.A = str11;
                                ovjVar.B = str8;
                                ovjVar.C = str12;
                                ovjVar.F = 6;
                                objV3 = bf3.v(ba0Var2, ovjVar);
                                if (objV3 != jc3Var) {
                                    str13 = str12;
                                    str14 = str11;
                                    str15 = str10;
                                    str16 = str3;
                                    str17 = str9;
                                    objV4 = objV3;
                                    return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                str = ovjVar.v;
                d26.N(objV4);
                str2 = (String) objV4;
                rg5 rg5Var10 = mbjVar.j;
                ovjVar.v = str;
                ovjVar.w = str2;
                ovjVar.x = str2;
                ovjVar.y = str;
                ovjVar.F = 3;
                objV = bf3.v(rg5Var10, ovjVar);
                if (objV != jc3Var) {
                    str3 = str2;
                    str4 = str3;
                    str5 = str;
                    objV4 = objV;
                    str6 = (String) objV4;
                    rg5 rg5Var11 = mbjVar.z;
                    ovjVar.v = null;
                    ovjVar.w = str4;
                    ovjVar.x = str3;
                    ovjVar.y = str5;
                    ovjVar.z = str6;
                    ovjVar.A = str;
                    ovjVar.F = 4;
                    objV4 = bf3.v(rg5Var11, ovjVar);
                    if (objV4 != jc3Var) {
                        str7 = (String) objV4;
                        if (str7 != null) {
                            str7 = null;
                        } else {
                            str7 = null;
                        }
                        rg5 rg5Var12 = mbjVar.m;
                        ovjVar.v = null;
                        ovjVar.w = null;
                        ovjVar.x = str3;
                        ovjVar.y = str5;
                        ovjVar.z = str6;
                        ovjVar.A = str;
                        ovjVar.B = str7;
                        ovjVar.F = 5;
                        objV2 = bf3.v(rg5Var12, ovjVar);
                        if (objV2 != jc3Var) {
                            String str110 = str;
                            str8 = str7;
                            objV4 = objV2;
                            str9 = str5;
                            str10 = str6;
                            str11 = str110;
                            str12 = (String) objV4;
                            ba0 ba0Var3 = mbjVar.y;
                            ovjVar.v = null;
                            ovjVar.w = null;
                            ovjVar.x = str3;
                            ovjVar.y = str9;
                            ovjVar.z = str10;
                            ovjVar.A = str11;
                            ovjVar.B = str8;
                            ovjVar.C = str12;
                            ovjVar.F = 6;
                            objV3 = bf3.v(ba0Var3, ovjVar);
                            if (objV3 != jc3Var) {
                                str13 = str12;
                                str14 = str11;
                                str15 = str10;
                                str16 = str3;
                                str17 = str9;
                                objV4 = objV3;
                                return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                String str20 = ovjVar.y;
                String str21 = ovjVar.x;
                String str22 = ovjVar.w;
                String str23 = ovjVar.v;
                d26.N(objV4);
                str4 = str22;
                str5 = str20;
                str = str23;
                str3 = str21;
                str6 = (String) objV4;
                rg5 rg5Var13 = mbjVar.z;
                ovjVar.v = null;
                ovjVar.w = str4;
                ovjVar.x = str3;
                ovjVar.y = str5;
                ovjVar.z = str6;
                ovjVar.A = str;
                ovjVar.F = 4;
                objV4 = bf3.v(rg5Var13, ovjVar);
                if (objV4 != jc3Var) {
                    str7 = (String) objV4;
                    if (str7 != null) {
                        str7 = null;
                    } else {
                        str7 = null;
                    }
                    rg5 rg5Var14 = mbjVar.m;
                    ovjVar.v = null;
                    ovjVar.w = null;
                    ovjVar.x = str3;
                    ovjVar.y = str5;
                    ovjVar.z = str6;
                    ovjVar.A = str;
                    ovjVar.B = str7;
                    ovjVar.F = 5;
                    objV2 = bf3.v(rg5Var14, ovjVar);
                    if (objV2 != jc3Var) {
                        String str111 = str;
                        str8 = str7;
                        objV4 = objV2;
                        str9 = str5;
                        str10 = str6;
                        str11 = str111;
                        str12 = (String) objV4;
                        ba0 ba0Var4 = mbjVar.y;
                        ovjVar.v = null;
                        ovjVar.w = null;
                        ovjVar.x = str3;
                        ovjVar.y = str9;
                        ovjVar.z = str10;
                        ovjVar.A = str11;
                        ovjVar.B = str8;
                        ovjVar.C = str12;
                        ovjVar.F = 6;
                        objV3 = bf3.v(ba0Var4, ovjVar);
                        if (objV3 != jc3Var) {
                            str13 = str12;
                            str14 = str11;
                            str15 = str10;
                            str16 = str3;
                            str17 = str9;
                            objV4 = objV3;
                            return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
                        }
                    }
                }
                return jc3Var;
            case 4:
                str = ovjVar.A;
                str6 = ovjVar.z;
                str5 = ovjVar.y;
                str3 = ovjVar.x;
                str4 = ovjVar.w;
                d26.N(objV4);
                str7 = (String) objV4;
                if (str7 != null) {
                    str7 = null;
                } else {
                    str7 = null;
                }
                rg5 rg5Var15 = mbjVar.m;
                ovjVar.v = null;
                ovjVar.w = null;
                ovjVar.x = str3;
                ovjVar.y = str5;
                ovjVar.z = str6;
                ovjVar.A = str;
                ovjVar.B = str7;
                ovjVar.F = 5;
                objV2 = bf3.v(rg5Var15, ovjVar);
                if (objV2 != jc3Var) {
                    String str112 = str;
                    str8 = str7;
                    objV4 = objV2;
                    str9 = str5;
                    str10 = str6;
                    str11 = str112;
                    str12 = (String) objV4;
                    ba0 ba0Var5 = mbjVar.y;
                    ovjVar.v = null;
                    ovjVar.w = null;
                    ovjVar.x = str3;
                    ovjVar.y = str9;
                    ovjVar.z = str10;
                    ovjVar.A = str11;
                    ovjVar.B = str8;
                    ovjVar.C = str12;
                    ovjVar.F = 6;
                    objV3 = bf3.v(ba0Var5, ovjVar);
                    if (objV3 != jc3Var) {
                        str13 = str12;
                        str14 = str11;
                        str15 = str10;
                        str16 = str3;
                        str17 = str9;
                        objV4 = objV3;
                        return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
                    }
                }
                return jc3Var;
            case 5:
                str8 = ovjVar.B;
                str11 = ovjVar.A;
                str10 = ovjVar.z;
                String str24 = ovjVar.y;
                String str25 = ovjVar.x;
                d26.N(objV4);
                str9 = str24;
                str3 = str25;
                str12 = (String) objV4;
                ba0 ba0Var6 = mbjVar.y;
                ovjVar.v = null;
                ovjVar.w = null;
                ovjVar.x = str3;
                ovjVar.y = str9;
                ovjVar.z = str10;
                ovjVar.A = str11;
                ovjVar.B = str8;
                ovjVar.C = str12;
                ovjVar.F = 6;
                objV3 = bf3.v(ba0Var6, ovjVar);
                if (objV3 != jc3Var) {
                    str13 = str12;
                    str14 = str11;
                    str15 = str10;
                    str16 = str3;
                    str17 = str9;
                    objV4 = objV3;
                    return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
                }
                return jc3Var;
            case 6:
                String str26 = ovjVar.C;
                str8 = ovjVar.B;
                String str27 = ovjVar.A;
                String str28 = ovjVar.z;
                String str29 = ovjVar.y;
                String str30 = ovjVar.x;
                d26.N(objV4);
                str13 = str26;
                str16 = str30;
                str14 = str27;
                str15 = str28;
                str17 = str29;
                return new nui(str16, str17, str15, str14, str8, str13, (String) null, yg7.I((String) objV4), 192);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0387  */
    /* JADX WARN: Code duplicated, block: B:161:0x039c  */
    /* JADX WARN: Code duplicated, block: B:166:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:175:0x03de  */
    /* JADX WARN: Code duplicated, block: B:178:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:180:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0189  */
    /* JADX WARN: Code duplicated, block: B:60:0x0196  */
    /* JADX WARN: Code duplicated, block: B:62:0x019c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, java.util.Set] */
    public final Object v(String str, Set set, int i2, int i3, Set set2, la3 la3Var) {
        hvj hvjVar;
        Object obj;
        long jD;
        String str2;
        String str3;
        int i4;
        Set set3;
        int i5;
        String strR0;
        Set set4;
        int i6;
        Set set5;
        int i7;
        pbd pbdVar;
        boolean zA;
        ubd ubdVar;
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i8;
        String strA;
        int iIntValue;
        String strA2;
        int size2;
        Integer numG0;
        Integer numG1;
        Object obj2;
        xtj xtjVarR;
        Object obj3;
        Double dB;
        Object orcVar;
        String strValueOf;
        Integer numL;
        String strValueOf2;
        Integer numH;
        if (la3Var instanceof hvj) {
            hvjVar = (hvj) la3Var;
            int i9 = hvjVar.D;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                hvjVar.D = i9 - Integer.MIN_VALUE;
            } else {
                hvjVar = new hvj(this, la3Var);
            }
        } else {
            hvjVar = new hvj(this, la3Var);
        }
        Object objE = hvjVar.B;
        int i10 = hvjVar.D;
        List<r2k> list2 = mp4.q;
        Serializable serializable = jc3.q;
        if (i10 == 0) {
            obj = null;
            d26.N(objE);
            jD = D(str);
            if (set.size() == 1) {
                int iOrdinal = ((bsc) ql2.J0(set)).ordinal();
                if (iOrdinal == 0) {
                    str2 = "movies";
                } else if (iOrdinal == 1) {
                    str2 = "shows";
                } else if (iOrdinal == 2) {
                    str2 = "seasons";
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    str2 = "episodes";
                }
            } else {
                str2 = "all";
            }
            str3 = str2;
            Set set6 = set2;
            if (set6 == null || set6.isEmpty()) {
                i4 = i3;
                set3 = set;
                i5 = i2;
                strR0 = null;
                hvjVar.v = set3;
                ?? r6 = obj;
                hvjVar.w = r6;
                hvjVar.x = r6;
                hvjVar.y = i5;
                hvjVar.z = i4;
                hvjVar.A = jD;
                hvjVar.D = 2;
                bm2 bm2Var = this.b.a;
                objE = bm2Var.e(qo6.b, b3.l(jD, "users/", "/ratings/", str3), new xw4(i5, i4, str3, strR0), new drj(bm2Var, (byte) 23), hvjVar);
                if (objE != serializable) {
                    i6 = i4;
                    set5 = set3;
                    i7 = i5;
                    pbdVar = (pbd) objE;
                    zA = pbdVar.a();
                    ubdVar = pbdVar.c;
                    if (!zA) {
                        B(pbdVar);
                        throw null;
                    }
                    list = (List) pbdVar.d;
                    if (list != null) {
                        list2 = list;
                    }
                    arrayList = new ArrayList();
                    for (r2k r2kVar : list2) {
                        xtjVarR = r2kVar.r();
                        if (xtjVarR != null) {
                            obj3 = null;
                        } else {
                            obj3 = null;
                        }
                        if (obj3 != null) {
                            arrayList.add(obj3);
                        }
                    }
                    arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i8 = 0;
                    while (i8 < size) {
                        obj2 = arrayList.get(i8);
                        i8++;
                        if (set5.contains(((src) obj2).i())) {
                            arrayList2.add(obj2);
                        }
                    }
                    strA = ubdVar.a("X-Pagination-Page-Count");
                    if (strA != null) {
                        iIntValue = 1;
                    } else {
                        iIntValue = 1;
                    }
                    strA2 = ubdVar.a("X-Pagination-Item-Count");
                    if (strA2 != null) {
                        size2 = list2.size();
                    } else {
                        size2 = list2.size();
                    }
                    return new z2b(arrayList2, new b3b(i7, i6, iIntValue, size2));
                }
            } else {
                hvjVar.v = set;
                hvjVar.w = set2;
                hvjVar.x = str3;
                hvjVar.y = i2;
                i4 = i3;
                hvjVar.z = i4;
                hvjVar.A = jD;
                hvjVar.D = 1;
                Serializable serializableA = A(jD, hvjVar, str3);
                if (serializableA != serializable) {
                    set4 = set2;
                    i5 = i2;
                    objE = serializableA;
                    set3 = set;
                }
            }
            return serializable;
        }
        if (i10 == 1) {
            jD = hvjVar.A;
            i4 = hvjVar.z;
            i5 = hvjVar.y;
            str3 = hvjVar.x;
            set4 = hvjVar.w;
            obj = null;
            set3 = hvjVar.v;
            d26.N(objE);
        } else {
            if (i10 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i6 = hvjVar.z;
            i7 = hvjVar.y;
            Set set7 = hvjVar.w;
            set5 = hvjVar.v;
            d26.N(objE);
        }
        pbdVar = (pbd) objE;
        zA = pbdVar.a();
        ubdVar = pbdVar.c;
        if (!zA) {
            B(pbdVar);
            throw null;
        }
        list = (List) pbdVar.d;
        if (list != null) {
            list2 = list;
        }
        arrayList = new ArrayList();
        while (r6.hasNext()) {
            xtjVarR = r2kVar.r();
            if (xtjVarR != null || (dB = xtjVarR.b()) == null) {
                obj3 = null;
            } else {
                if (dB.doubleValue() <= 0.0d) {
                    dB = null;
                }
                if (dB != null) {
                    double dDoubleValue = dB.doubleValue();
                    int iU = zsk.u(ul8.Q(dDoubleValue), 1, 10);
                    double dQ = ((double) ul8.Q(dDoubleValue * 10.0d)) / 10.0d;
                    Double dValueOf = dQ % 1.0d == 0.0d ? null : Double.valueOf(dQ);
                    String strA3 = xtjVarR.a();
                    String str4 = strA3 == null ? "" : strA3;
                    String strQ = r2kVar.q();
                    if (e77.i(strQ, "season")) {
                        sxj sxjVarN = r2kVar.n();
                        if (sxjVarN != null) {
                            Long lB = sxjVarN.b();
                            if (lB == null) {
                                lB = r2kVar.f();
                            }
                            if (lB != null && (strValueOf2 = String.valueOf(lB.longValue())) != null && (numH = r2kVar.h()) != null) {
                                int iIntValue2 = numH.intValue();
                                String strE = sxjVarN.e();
                                String str5 = strE == null ? "" : strE;
                                String strM = bgd.M(r2kVar.i());
                                if (strM == null) {
                                    strM = bgd.M(sxjVarN.d());
                                }
                                String str6 = strM;
                                String strF = bgd.f(sxjVarN.a());
                                dfj dfjVarC = r2kVar.c();
                                Double dA = dfjVarC != null ? dfjVarC.a() : null;
                                vkj vkjVarC = sxjVarN.c();
                                orcVar = new prc(iU, str4, strValueOf2, iIntValue2, str5, str6, strF, dA, vkjVarC != null ? vkjVarC.b() : null, dValueOf, 512);
                                obj3 = orcVar;
                            }
                        }
                        obj3 = null;
                    } else if (e77.i(strQ, "episode")) {
                        sxj sxjVarN2 = r2kVar.n();
                        if (sxjVarN2 != null) {
                            Long lB2 = sxjVarN2.b();
                            if (lB2 == null) {
                                lB2 = r2kVar.f();
                            }
                            if (lB2 != null && (strValueOf = String.valueOf(lB2.longValue())) != null && (numL = r2kVar.l()) != null) {
                                int iIntValue3 = numL.intValue();
                                Integer numH2 = r2kVar.h();
                                if (numH2 != null) {
                                    int iIntValue4 = numH2.intValue();
                                    String strP = r2kVar.p();
                                    String strE2 = sxjVarN2.e();
                                    String str7 = strE2 == null ? "" : strE2;
                                    String strM2 = bgd.M(sxjVarN2.d());
                                    String strF2 = bgd.f(sxjVarN2.a());
                                    String strF3 = bgd.f(r2kVar.o());
                                    dfj dfjVarC2 = r2kVar.c();
                                    Double dA2 = dfjVarC2 != null ? dfjVarC2.a() : null;
                                    vkj vkjVarC2 = sxjVarN2.c();
                                    orcVar = new nrc(iU, str4, strValueOf, iIntValue3, iIntValue4, strP, str7, strM2, strF2, strF3, dA2, vkjVarC2 != null ? vkjVarC2.b() : null, dValueOf, 4096);
                                    obj3 = orcVar;
                                }
                            }
                        }
                        obj3 = null;
                    } else {
                        qh9 qh9VarU = bgd.U(r2kVar, "US");
                        if (qh9VarU != null) {
                            String str8 = (String) qh9VarU.j.get(zs6.v);
                            Integer numG2 = str8 != null ? edg.G0(10, str8) : null;
                            boolean zI = e77.i(r2kVar.q(), "show");
                            String str9 = qh9VarU.a;
                            String str10 = qh9VarU.c;
                            Integer num = qh9VarU.d;
                            String str11 = qh9VarU.f;
                            if (zI) {
                                String str12 = qh9VarU.g;
                                dfj dfjVarC3 = r2kVar.c();
                                orcVar = new qrc(iU, str4, str9, str10, num, str11, str12, dfjVarC3 != null ? dfjVarC3.a() : null, numG2, dValueOf, false, 2560);
                            } else {
                                String str13 = qh9VarU.g;
                                dfj dfjVarC4 = r2kVar.c();
                                orcVar = new orc(iU, str4, str9, str10, num, str11, str13, dfjVarC4 != null ? dfjVarC4.a() : null, numG2, dValueOf, 512);
                            }
                            obj3 = orcVar;
                        } else {
                            obj3 = null;
                        }
                    }
                } else {
                    obj3 = null;
                }
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i8 = 0;
        while (i8 < size) {
            obj2 = arrayList.get(i8);
            i8++;
            if (set5.contains(((src) obj2).i())) {
                arrayList2.add(obj2);
            }
        }
        strA = ubdVar.a("X-Pagination-Page-Count");
        if (strA != null || (numG1 = edg.G0(10, strA)) == null) {
            iIntValue = 1;
        } else {
            iIntValue = numG1.intValue();
        }
        strA2 = ubdVar.a("X-Pagination-Item-Count");
        if (strA2 != null || (numG0 = edg.G0(10, strA2)) == null) {
            size2 = list2.size();
        } else {
            size2 = numG0.intValue();
        }
        return new z2b(arrayList2, new b3b(i7, i6, iIntValue, size2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : (Iterable) objE) {
            if (set4.contains(new Integer(((bvj) obj4).c()))) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size3 = arrayList3.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj5 = arrayList3.get(i11);
            i11++;
            arrayList4.add(((bvj) obj5).b());
        }
        List listY1 = ql2.y1(ql2.C1(arrayList4));
        if (listY1.isEmpty()) {
            return new z2b(list2, new b3b(i5, i4, 1, 0));
        }
        strR0 = ql2.R0(listY1, ",", null, null, null, 62);
        hvjVar.v = set3;
        ?? r7 = obj;
        hvjVar.w = r7;
        hvjVar.x = r7;
        hvjVar.y = i5;
        hvjVar.z = i4;
        hvjVar.A = jD;
        hvjVar.D = 2;
        bm2 bm2Var2 = this.b.a;
        objE = bm2Var2.e(qo6.b, b3.l(jD, "users/", "/ratings/", str3), new xw4(i5, i4, str3, strR0), new drj(bm2Var2, (byte) 23), hvjVar);
        if (objE != serializable) {
            i6 = i4;
            set5 = set3;
            i7 = i5;
            pbdVar = (pbd) objE;
            zA = pbdVar.a();
            ubdVar = pbdVar.c;
            if (!zA) {
                B(pbdVar);
                throw null;
            }
            list = (List) pbdVar.d;
            if (list != null) {
                list2 = list;
            }
            arrayList = new ArrayList();
            while (r6.hasNext()) {
                xtjVarR = r2kVar.r();
                if (xtjVarR != null) {
                    obj3 = null;
                } else {
                    obj3 = null;
                }
                if (obj3 != null) {
                    arrayList.add(obj3);
                }
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i8 = 0;
            while (i8 < size) {
                obj2 = arrayList.get(i8);
                i8++;
                if (set5.contains(((src) obj2).i())) {
                    arrayList2.add(obj2);
                }
            }
            strA = ubdVar.a("X-Pagination-Page-Count");
            if (strA != null) {
                iIntValue = 1;
            } else {
                iIntValue = 1;
            }
            strA2 = ubdVar.a("X-Pagination-Item-Count");
            if (strA2 != null) {
                size2 = list2.size();
            } else {
                size2 = list2.size();
            }
            return new z2b(arrayList2, new b3b(i7, i6, iIntValue, size2));
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0103  */
    /* JADX WARN: Code duplicated, block: B:33:0x012a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object w(int i2, int i3, la3 la3Var, String str) throws svb {
        ivj ivjVar;
        wvj wvjVar;
        Object objX;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        long j2;
        int i8;
        int i9;
        int i10;
        int i11;
        int iIntValue;
        Object objX2;
        int i12;
        int i13;
        int i14;
        int iIntValue2;
        Object objX3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (la3Var instanceof ivj) {
            ivjVar = (ivj) la3Var;
            int i20 = ivjVar.F;
            if ((i20 & Integer.MIN_VALUE) != 0) {
                ivjVar.F = i20 - Integer.MIN_VALUE;
                wvjVar = this;
            } else {
                wvjVar = this;
                ivjVar = new ivj(wvjVar, la3Var);
            }
        } else {
            wvjVar = this;
            ivjVar = new ivj(wvjVar, la3Var);
        }
        ivj ivjVar2 = ivjVar;
        Object obj = ivjVar2.D;
        int i21 = ivjVar2.F;
        jc3 jc3Var = jc3.q;
        if (i21 == 0) {
            d26.N(obj);
            long jD = D(str);
            ivjVar2.v = i2;
            ivjVar2.w = i3;
            ivjVar2.C = jD;
            ivjVar2.x = i2;
            ivjVar2.y = i3;
            ivjVar2.F = 1;
            objX = x(wvjVar, jD, i2, "movies", ivjVar2);
            if (objX != jc3Var) {
                i4 = i2;
                i5 = i4;
                j = jD;
                i6 = i3;
                i7 = i6;
            }
            return jc3Var;
        }
        if (i21 == 1) {
            i6 = ivjVar2.y;
            int i22 = ivjVar2.x;
            long j3 = ivjVar2.C;
            int i23 = ivjVar2.w;
            int i24 = ivjVar2.v;
            d26.N(obj);
            objX = obj;
            i4 = i22;
            j = j3;
            i5 = i24;
            i7 = i23;
        } else {
            if (i21 == 2) {
                i9 = ivjVar2.z;
                int i25 = ivjVar2.y;
                int i26 = ivjVar2.x;
                long j4 = ivjVar2.C;
                int i27 = ivjVar2.w;
                int i28 = ivjVar2.v;
                d26.N(obj);
                i10 = i27;
                i8 = i25;
                i11 = i26;
                j2 = j4;
                i5 = i28;
                iIntValue = ((Number) obj).intValue();
                ivjVar2.v = i5;
                ivjVar2.w = i10;
                ivjVar2.C = j2;
                ivjVar2.x = i11;
                ivjVar2.y = i8;
                ivjVar2.z = i9;
                ivjVar2.A = iIntValue;
                ivjVar2.F = 3;
                objX2 = x(this, j2, i5, "seasons", ivjVar2);
                if (objX2 != jc3Var) {
                    i12 = i9;
                    i13 = iIntValue;
                    obj = objX2;
                    i14 = i10;
                    iIntValue2 = ((Number) obj).intValue();
                    ivjVar2.v = i5;
                    ivjVar2.w = i14;
                    ivjVar2.C = j2;
                    ivjVar2.x = i11;
                    ivjVar2.y = i8;
                    ivjVar2.z = i12;
                    ivjVar2.A = i13;
                    ivjVar2.B = iIntValue2;
                    ivjVar2.F = 4;
                    objX3 = x(this, j2, i5, "episodes", ivjVar2);
                    if (objX3 != jc3Var) {
                        i15 = iIntValue2;
                        i16 = i13;
                        obj = objX3;
                        i17 = i12;
                        i18 = i8;
                        i19 = i11;
                    }
                }
                return jc3Var;
            }
            if (i21 == 3) {
                i13 = ivjVar2.A;
                int i29 = ivjVar2.z;
                int i30 = ivjVar2.y;
                int i31 = ivjVar2.x;
                long j5 = ivjVar2.C;
                i14 = ivjVar2.w;
                int i32 = ivjVar2.v;
                d26.N(obj);
                i11 = i31;
                i5 = i32;
                i12 = i29;
                i8 = i30;
                j2 = j5;
                iIntValue2 = ((Number) obj).intValue();
                ivjVar2.v = i5;
                ivjVar2.w = i14;
                ivjVar2.C = j2;
                ivjVar2.x = i11;
                ivjVar2.y = i8;
                ivjVar2.z = i12;
                ivjVar2.A = i13;
                ivjVar2.B = iIntValue2;
                ivjVar2.F = 4;
                objX3 = x(this, j2, i5, "episodes", ivjVar2);
                if (objX3 != jc3Var) {
                    i15 = iIntValue2;
                    i16 = i13;
                    obj = objX3;
                    i17 = i12;
                    i18 = i8;
                    i19 = i11;
                }
                return jc3Var;
            }
            if (i21 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i33 = ivjVar2.B;
            int i34 = ivjVar2.A;
            int i35 = ivjVar2.z;
            int i36 = ivjVar2.y;
            int i37 = ivjVar2.x;
            d26.N(obj);
            i16 = i34;
            i19 = i37;
            i17 = i35;
            i18 = i36;
            i15 = i33;
        }
        return new ltc(i19, i18, i17, i16, i15, ((Number) obj).intValue(), 192);
        int iIntValue3 = ((Number) objX).intValue();
        ivjVar2.v = i5;
        ivjVar2.w = i7;
        ivjVar2.C = j;
        ivjVar2.x = i4;
        ivjVar2.y = i6;
        ivjVar2.z = iIntValue3;
        ivjVar2.F = 2;
        j2 = j;
        Object objX4 = x(this, j2, i5, "shows", ivjVar2);
        if (objX4 != jc3Var) {
            i8 = i6;
            i9 = iIntValue3;
            i10 = i7;
            i11 = i4;
            obj = objX4;
            iIntValue = ((Number) obj).intValue();
            ivjVar2.v = i5;
            ivjVar2.w = i10;
            ivjVar2.C = j2;
            ivjVar2.x = i11;
            ivjVar2.y = i8;
            ivjVar2.z = i9;
            ivjVar2.A = iIntValue;
            ivjVar2.F = 3;
            objX2 = x(this, j2, i5, "seasons", ivjVar2);
            if (objX2 != jc3Var) {
                i12 = i9;
                i13 = iIntValue;
                obj = objX2;
                i14 = i10;
                iIntValue2 = ((Number) obj).intValue();
                ivjVar2.v = i5;
                ivjVar2.w = i14;
                ivjVar2.C = j2;
                ivjVar2.x = i11;
                ivjVar2.y = i8;
                ivjVar2.z = i12;
                ivjVar2.A = i13;
                ivjVar2.B = iIntValue2;
                ivjVar2.F = 4;
                objX3 = x(this, j2, i5, "episodes", ivjVar2);
                if (objX3 != jc3Var) {
                    i15 = iIntValue2;
                    i16 = i13;
                    obj = objX3;
                    i17 = i12;
                    i18 = i8;
                    i19 = i11;
                    return new ltc(i19, i18, i17, i16, i15, ((Number) obj).intValue(), 192);
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(String str, la3 la3Var) {
        qvj qvjVar;
        if (la3Var instanceof qvj) {
            qvjVar = (qvj) la3Var;
            int i2 = qvjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qvjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                qvjVar = new qvj(this, la3Var);
            }
        } else {
            qvjVar = new qvj(this, la3Var);
        }
        Object objA = qvjVar.v;
        int i3 = qvjVar.x;
        try {
            if (i3 == 0) {
                d26.N(objA);
                long jD = D(str);
                qvjVar.x = 1;
                objA = A(jD, qvjVar, "all");
                Object obj = jc3.q;
                if (objA == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objA);
            }
            List list = (List) objA;
            Iterator it = list.iterator();
            int iA = 0;
            while (it.hasNext()) {
                iA += ((bvj) it.next()).a();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list) {
                Integer num = new Integer(((bvj) obj2).c());
                Object arrayList = linkedHashMap.get(num);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(num, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
            for (Object obj3 : linkedHashMap.entrySet()) {
                Object key = ((Map.Entry) obj3).getKey();
                Iterator it2 = ((List) ((Map.Entry) obj3).getValue()).iterator();
                int iA2 = 0;
                while (it2.hasNext()) {
                    iA2 += ((bvj) it2.next()).a();
                }
                linkedHashMap2.put(key, new Integer(iA2));
            }
            return new stc(iA, linkedHashMap2);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return new stc();
        }
    }

    public final Object z(String str, la3 la3Var) throws svb {
        long jD = D(str);
        return this.d.b(new Long(jD), false, new rvj(this, jD, null, (byte) 0), la3Var);
    }
}
