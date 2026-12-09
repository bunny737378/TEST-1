package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class p5i implements xyb {
    public final xl0 a;
    public final x9i b;
    public final ydi c;
    public final d82 d;
    public final ac3 e;

    public p5i(xl0 xl0Var, x9i x9iVar, ydi ydiVar, d82 d82Var, ac3 ac3Var) {
        xl0Var.getClass();
        x9iVar.getClass();
        ydiVar.getClass();
        d82Var.getClass();
        ac3Var.getClass();
        this.a = xl0Var;
        this.b = x9iVar;
        this.c = ydiVar;
        this.d = d82Var;
        this.e = ac3Var;
        ov0 ov0Var = wv0.Companion;
    }

    public static stc v(qxc qxcVar) {
        Map mapB0;
        if (qxcVar == null) {
            return new stc();
        }
        Map mapA = qxcVar.a();
        if (mapA != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : mapA.entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                Integer numH0 = edg.H0(str);
                k3b k3bVar = numH0 != null ? new k3b(Integer.valueOf(numH0.intValue()), Integer.valueOf(iIntValue)) : null;
                if (k3bVar != null) {
                    arrayList.add(k3bVar);
                }
            }
            mapB0 = jk8.b0(arrayList);
        } else {
            mapB0 = np4.q;
        }
        return new stc(qxcVar.b(), mapB0);
    }

    public static are w(pbd pbdVar, int i, gt5 gt5Var) throws co6 {
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(gt5Var.j(it.next()));
            }
            return new are(arrayList, ayc.H(pbdVar, i, list.size()));
        }
        String str = pbdVar.b;
        if (xcg.X0(str)) {
            str = null;
        }
        int i2 = pbdVar.a;
        String strConcat = str != null ? " ".concat(str) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        throw new co6(i2, str, tb2.k(i2, "HTTP ", strConcat));
    }

    @Override // defpackage.xyb
    public final Object a(String str, xta xtaVar) {
        d82 d82Var = this.d;
        wv0 wv0Var = d82Var.a;
        gw0 gw0Var = d82Var.e;
        Set set = gw0.b;
        if (gw0Var.b(wv0Var, ty1.H0, null)) {
            et5 et5Var = (et5) d82Var.b.get(wv0Var);
            y01 y01Var = et5Var != null ? (y01) et5Var.b() : null;
            kdi kdiVar = y01Var instanceof kdi ? (kdi) y01Var : null;
            if (kdiVar != null) {
                return kdiVar.v(str, xtaVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    public final Object b(int i, int i2, la3 la3Var, String str) {
        d5i d5iVar;
        int i3;
        if (la3Var instanceof d5i) {
            d5iVar = (d5i) la3Var;
            int i4 = d5iVar.z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d5iVar.z = i4 - Integer.MIN_VALUE;
            } else {
                d5iVar = new d5i(this, la3Var);
            }
        } else {
            d5iVar = new d5i(this, la3Var);
        }
        d5i d5iVar2 = d5iVar;
        Object objE = d5iVar2.x;
        int i5 = d5iVar2.z;
        mp4 mp4Var = mp4.q;
        try {
            if (i5 == 0) {
                d26.N(objE);
                x9i x9iVar = this.b;
                d5iVar2.v = i;
                d5iVar2.w = i2;
                d5iVar2.z = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "users/{id}/lists", new k9i(str, i, i2, (byte) 4), new v9i(bm2Var, (byte) 15), d5iVar2);
                jc3 jc3Var = jc3.q;
                i3 = i2;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i5 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i6 = d5iVar2.w;
                i = d5iVar2.v;
                d26.N(objE);
                i3 = i6;
            }
            pbd pbdVar = (pbd) objE;
            pbdVar.getClass();
            Object obj = pbdVar.d;
            z2b z2bVar = obj != null ? new z2b(obj, ayc.z(pbdVar)) : null;
            if (z2bVar == null) {
                return new z2b(mp4Var, new b3b(i, i3, 1, 0));
            }
            Iterable iterable = (Iterable) z2bVar.a;
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(tl8.T((m4i) it.next()));
            }
            return new z2b(arrayList, z2bVar.b);
        } catch (Exception unused) {
            return new z2b(mp4Var, new b3b(i, i2, 1, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xyb
    public final Object c(String str, ja3 ja3Var) {
        z4i z4iVar;
        if (ja3Var instanceof z4i) {
            z4iVar = (z4i) ja3Var;
            int i = z4iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z4iVar.x = i - Integer.MIN_VALUE;
            } else {
                z4iVar = new z4i(this, (la3) ja3Var);
            }
        } else {
            z4iVar = new z4i(this, (la3) ja3Var);
        }
        Object objQ = z4iVar.v;
        int i2 = z4iVar.x;
        try {
            if (i2 == 0) {
                d26.N(objQ);
                lg0 lg0Var = new lg0(this, str, (ja3) null);
                z4iVar.x = 1;
                objQ = bv3.q(z4iVar, lg0Var);
                jc3 jc3Var = jc3.q;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objQ);
            }
            return (List) objQ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4.q;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r13 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        if (r13 != r0) goto L31;
     */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r8, defpackage.tyb r9, boolean r10, int r11, int r12, defpackage.ja3 r13) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5i.d(java.lang.String, tyb, boolean, int, int, ja3):java.lang.Object");
    }

    @Override // defpackage.xyb
    public final rg5 e() {
        return this.a.i;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [byte, int] */
    @Override // defpackage.xyb
    public final Object f(int i, String str, String str2, int i2, ja3 ja3Var) {
        x4i x4iVar;
        ?? r13;
        ?? r14;
        pbd pbdVar;
        ?? r15;
        if (ja3Var instanceof x4i) {
            x4iVar = (x4i) ja3Var;
            int i3 = x4iVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                x4iVar.y = i3 - Integer.MIN_VALUE;
            } else {
                x4iVar = new x4i(this, (la3) ja3Var);
            }
        } else {
            x4iVar = new x4i(this, (la3) ja3Var);
        }
        x4i x4iVar2 = x4iVar;
        Object objE = x4iVar2.w;
        int i4 = x4iVar2.y;
        try {
            if (i4 == 0) {
                d26.N(objE);
                byte b = 10;
                jc3 jc3Var = jc3.q;
                if (str == null) {
                    ydi ydiVar = this.c;
                    int iC0 = ul8.c0(str2);
                    x4iVar2.v = i2;
                    x4iVar2.y = 1;
                    bm2 bm2Var = ydiVar.a;
                    objE = bm2Var.e(qo6.b, "sync/history/episodes/{episode_id}", new vdi(iC0, i, i2, (byte) 1), new wdi(bm2Var, b), x4iVar2);
                    if (objE != jc3Var) {
                        r14 = i2;
                        pbdVar = (pbd) objE;
                        r15 = r14;
                    }
                } else {
                    x9i x9iVar = this.b;
                    int iC1 = ul8.c0(str2);
                    x4iVar2.v = i2;
                    x4iVar2.y = 2;
                    bm2 bm2Var2 = x9iVar.a;
                    objE = bm2Var2.e(qo6.b, "users/{id}/history/episodes/{episode_id}", new m9i((byte) 2, iC1, i, i2, str), new v9i(bm2Var2, b), x4iVar2);
                    if (objE != jc3Var) {
                        r13 = i2;
                        pbdVar = (pbd) objE;
                        r15 = r13;
                    }
                }
                return jc3Var;
            }
            if (i4 == 1) {
                byte b2 = x4iVar2.v;
                d26.N(objE);
                r14 = b2;
                pbdVar = (pbd) objE;
                r15 = r14;
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b3 = x4iVar2.v;
                d26.N(objE);
                r13 = b3;
                pbdVar = (pbd) objE;
                r15 = r13;
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            return new xe6(list, list.size() >= r15);
        } catch (Exception unused) {
            return new xe6();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [byte, int] */
    @Override // defpackage.xyb
    public final Object g(int i, String str, String str2, int i2, ja3 ja3Var) {
        m5i m5iVar;
        ?? r14;
        ?? r15;
        pbd pbdVar;
        ?? r16;
        if (ja3Var instanceof m5i) {
            m5iVar = (m5i) ja3Var;
            int i3 = m5iVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                m5iVar.y = i3 - Integer.MIN_VALUE;
            } else {
                m5iVar = new m5i(this, (la3) ja3Var);
            }
        } else {
            m5iVar = new m5i(this, (la3) ja3Var);
        }
        m5i m5iVar2 = m5iVar;
        Object objE = m5iVar2.w;
        int i4 = m5iVar2.y;
        try {
            if (i4 == 0) {
                d26.N(objE);
                byte b = 13;
                jc3 jc3Var = jc3.q;
                if (str == null) {
                    ydi ydiVar = this.c;
                    int iC0 = ul8.c0(str2);
                    m5iVar2.v = i2;
                    m5iVar2.y = 1;
                    bm2 bm2Var = ydiVar.a;
                    objE = bm2Var.e(qo6.b, "sync/history/shows/{show_id}", new tdi(iC0, i, i2, (byte) 0), new wdi(bm2Var, b), m5iVar2);
                    if (objE != jc3Var) {
                        r15 = i2;
                        pbdVar = (pbd) objE;
                        r16 = r15;
                    }
                } else {
                    x9i x9iVar = this.b;
                    int iC1 = ul8.c0(str2);
                    m5iVar2.v = i2;
                    m5iVar2.y = 2;
                    bm2 bm2Var2 = x9iVar.a;
                    objE = bm2Var2.e(qo6.b, "users/{id}/history/shows/{show_id}", new m9i((byte) 3, iC1, i, i2, str), new v9i(bm2Var2, b), m5iVar2);
                    if (objE != jc3Var) {
                        r14 = i2;
                        pbdVar = (pbd) objE;
                        r16 = r14;
                    }
                }
                return jc3Var;
            }
            if (i4 == 1) {
                byte b2 = m5iVar2.v;
                d26.N(objE);
                r15 = b2;
                pbdVar = (pbd) objE;
                r16 = r15;
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b3 = m5iVar2.v;
                d26.N(objE);
                r14 = b3;
                pbdVar = (pbd) objE;
                r16 = r14;
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            return new xe6(list, list.size() >= r16);
        } catch (Exception unused) {
            return new xe6();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xyb
    public final Object h(int i, int i2, la3 la3Var, String str, String str2, String str3) {
        b5i b5iVar;
        qti qtiVarA;
        if (la3Var instanceof b5i) {
            b5iVar = (b5i) la3Var;
            int i3 = b5iVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                b5iVar.x = i3 - Integer.MIN_VALUE;
            } else {
                b5iVar = new b5i(this, la3Var);
            }
        } else {
            b5iVar = new b5i(this, la3Var);
        }
        Object objE = b5iVar.v;
        int i4 = b5iVar.x;
        if (i4 == 0) {
            d26.N(objE);
            b5iVar.x = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "users/{id}/comments/{comment_type}/{type}", new n9i(str, str2, str3, i, i2, (byte) 0), new v9i(bm2Var, (byte) 3), b5iVar);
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
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Iterable<uti> iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (uti utiVar : iterable) {
            rti rtiVarL = qsh.L(utiVar);
            if (rtiVarL != null) {
                qti qtiVarT = nsh.t(rtiVarL);
                yth ythVarA = utiVar.a();
                qtiVarA = qti.a(qtiVarT, null, null, null, ythVarA != null ? ythVarA.e() : null, 12582911);
            } else {
                qtiVarA = null;
            }
            if (qtiVarA != null) {
                arrayList.add(qtiVarA);
            }
        }
        return new z2b(arrayList, ayc.z(pbdVar));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[Catch: Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:13:0x002b, B:39:0x0080, B:41:0x0084, B:43:0x0089, B:45:0x009a, B:47:0x00a4, B:51:0x00ad, B:53:0x00b7, B:57:0x00bf, B:17:0x0035, B:22:0x0048, B:24:0x0050, B:26:0x0056, B:28:0x005c, B:30:0x0060, B:59:0x00c6, B:61:0x00d3, B:20:0x003c), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.xyb
    public final Object i(la3 la3Var) {
        o5i o5iVar;
        oei oeiVar;
        rei reiVar;
        String str;
        String str2;
        String str3;
        boolean z;
        String string;
        if (la3Var instanceof o5i) {
            o5iVar = (o5i) la3Var;
            int i = o5iVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                o5iVar.y = i - Integer.MIN_VALUE;
            } else {
                o5iVar = new o5i(this, la3Var);
            }
        } else {
            o5iVar = new o5i(this, la3Var);
        }
        Object objY = o5iVar.w;
        int i2 = o5iVar.y;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objY);
                x9i x9iVar = this.b;
                o5iVar.y = 1;
                objY = x9i.y(x9iVar, "me", o5iVar);
                if (objY != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                d26.N(objY);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oeiVar = o5iVar.v;
                d26.N(objY);
            }
            reiVar = oeiVar.h;
            if (reiVar != null) {
                str = reiVar.a;
            } else {
                str = null;
            }
            String strB = oeiVar.b();
            String strA = oeiVar.a();
            String str4 = oeiVar.a;
            String str5 = oeiVar.j;
            str2 = oeiVar.k;
            if (str2 != null || (string = xcg.y1(str2).toString()) == null || string.length() <= 0) {
                str3 = null;
            } else {
                str3 = string;
            }
            String strN0 = cz1.n0(oeiVar.q);
            if (!oeiVar.e || oeiVar.f) {
                z = true;
            } else {
                z = false;
            }
            return new nui(str, strB, strA, str4, str4, str5, str3, strN0, z);
            pbd pbdVar = (pbd) objY;
            if (!pbdVar.a()) {
                return new acd(new Exception("Failed to fetch profile: " + pbdVar.a));
            }
            oei oeiVar2 = (oei) pbdVar.d;
            if (oeiVar2 == null) {
                return new acd(new Exception("Empty response"));
            }
            xl0 xl0Var = this.a;
            rei reiVar2 = oeiVar2.h;
            String str6 = reiVar2 != null ? reiVar2.a : null;
            String strB2 = oeiVar2.b();
            String strA2 = oeiVar2.a();
            o5iVar.v = oeiVar2;
            o5iVar.y = 2;
            Object objG = xl0Var.b.a.g(str6, strB2, strA2, o5iVar);
            Object obj = woi.a;
            if (objG != jc3Var) {
                objG = obj;
            }
            if (objG == jc3Var) {
                obj = objG;
            }
            if (obj != jc3Var) {
                oeiVar = oeiVar2;
                reiVar = oeiVar.h;
                if (reiVar != null) {
                    str = reiVar.a;
                } else {
                    str = null;
                }
                String strB3 = oeiVar.b();
                String strA3 = oeiVar.a();
                String str7 = oeiVar.a;
                String str8 = oeiVar.j;
                str2 = oeiVar.k;
                if (str2 != null) {
                    str3 = null;
                } else {
                    str3 = null;
                }
                String strN1 = cz1.n0(oeiVar.q);
                if (oeiVar.e) {
                    z = true;
                } else {
                    z = true;
                }
                return new nui(str, strB3, strA3, str7, str7, str8, str3, strN1, z);
            }
            return jc3Var;
        } catch (Exception e) {
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    public final Object j(String str, ja3 ja3Var) {
        h5i h5iVar;
        if (ja3Var instanceof h5i) {
            h5iVar = (h5i) ja3Var;
            int i = h5iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                h5iVar.x = i - Integer.MIN_VALUE;
            } else {
                h5iVar = new h5i(this, (la3) ja3Var);
            }
        } else {
            h5iVar = new h5i(this, (la3) ja3Var);
        }
        Object objT = h5iVar.v;
        int i2 = h5iVar.x;
        ja3 ja3Var2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            if (i2 == 0) {
                d26.N(objT);
                ac3 ac3Var = this.e;
                i5i i5iVar = new i5i(this, str, ja3Var2, (byte) 0);
                h5iVar.x = 1;
                objT = i53.T(ac3Var, i5iVar, h5iVar);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            return (i3j) objT;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return new i3j((ArrayList) (objArr2 == true ? 1 : 0), (ArrayList) (objArr == true ? 1 : 0), 7);
        }
    }

    @Override // defpackage.xyb
    public final Object k(int i, int i2, la3 la3Var, String str, String str2) {
        return bv3.q(la3Var, new n5i(str, this, i, i2, str2, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [byte, int] */
    @Override // defpackage.xyb
    public final Object m(int i, String str, String str2, int i2, ja3 ja3Var) {
        l5i l5iVar;
        ?? r14;
        ?? r15;
        pbd pbdVar;
        ?? r16;
        if (ja3Var instanceof l5i) {
            l5iVar = (l5i) ja3Var;
            int i3 = l5iVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                l5iVar.y = i3 - Integer.MIN_VALUE;
            } else {
                l5iVar = new l5i(this, (la3) ja3Var);
            }
        } else {
            l5iVar = new l5i(this, (la3) ja3Var);
        }
        l5i l5iVar2 = l5iVar;
        Object objE = l5iVar2.w;
        int i4 = l5iVar2.y;
        try {
            if (i4 == 0) {
                d26.N(objE);
                byte b = 12;
                jc3 jc3Var = jc3.q;
                if (str == null) {
                    ydi ydiVar = this.c;
                    int iC0 = ul8.c0(str2);
                    l5iVar2.v = i2;
                    l5iVar2.y = 1;
                    bm2 bm2Var = ydiVar.a;
                    objE = bm2Var.e(qo6.b, "sync/history/seasons/{season_id}", new vdi(iC0, i, i2, (byte) 0), new wdi(bm2Var, b), l5iVar2);
                    if (objE != jc3Var) {
                        r15 = i2;
                        pbdVar = (pbd) objE;
                        r16 = r15;
                    }
                } else {
                    x9i x9iVar = this.b;
                    int iC1 = ul8.c0(str2);
                    l5iVar2.v = i2;
                    l5iVar2.y = 2;
                    bm2 bm2Var2 = x9iVar.a;
                    objE = bm2Var2.e(qo6.b, "users/{id}/history/seasons/{season_id}", new m9i((byte) 0, iC1, i, i2, str), new v9i(bm2Var2, b), l5iVar2);
                    if (objE != jc3Var) {
                        r14 = i2;
                        pbdVar = (pbd) objE;
                        r16 = r14;
                    }
                }
                return jc3Var;
            }
            if (i4 == 1) {
                byte b2 = l5iVar2.v;
                d26.N(objE);
                r15 = b2;
                pbdVar = (pbd) objE;
                r16 = r15;
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b3 = l5iVar2.v;
                d26.N(objE);
                r14 = b3;
                pbdVar = (pbd) objE;
                r16 = r14;
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            return new xe6(list, list.size() >= r16);
        } catch (Exception unused) {
            return new xe6();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // defpackage.xyb
    public final Object n(String str, ja3 ja3Var) {
        g5i g5iVar;
        if (ja3Var instanceof g5i) {
            g5iVar = (g5i) ja3Var;
            int i = g5iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                g5iVar.x = i - Integer.MIN_VALUE;
            } else {
                g5iVar = new g5i(this, (la3) ja3Var);
            }
        } else {
            g5iVar = new g5i(this, (la3) ja3Var);
        }
        g5i g5iVar2 = g5iVar;
        Object objE = g5iVar2.v;
        int i2 = g5iVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.b;
                g5iVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "users/{id}/stats", new i9i(str, (byte) 13), new v9i(bm2Var, (byte) 27), g5iVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            dfi dfiVar = (dfi) ((pbd) objE).d;
            if (dfiVar != null) {
                int iF = dfiVar.f();
                z0a z0aVarB = dfiVar.b();
                int iA = z0aVarB != null ? z0aVarB.a() : 0;
                mx4 mx4VarA = dfiVar.a();
                int iA2 = mx4VarA != null ? mx4VarA.a() : 0;
                z0a z0aVarB2 = dfiVar.b();
                int iB = z0aVarB2 != null ? z0aVarB2.b() : 0;
                f1f f1fVarE = dfiVar.e();
                int iA3 = f1fVarE != null ? f1fVarE.a() : 0;
                mx4 mx4VarA2 = dfiVar.a();
                h3j h3jVar = new h3j(iF, iA, iA2, iB, iA3, mx4VarA2 != null ? mx4VarA2.b() : 0, 16, 0);
                saa saaVarC = dfiVar.c();
                int iA4 = saaVarC != null ? saaVarC.a() : 0;
                saa saaVarC2 = dfiVar.c();
                int iB2 = saaVarC2 != null ? saaVarC2.b() : 0;
                saa saaVarC3 = dfiVar.c();
                int iC = saaVarC3 != null ? saaVarC3.c() : 0;
                stc stcVarV = v(dfiVar.d());
                qxc qxcVarD = dfiVar.d();
                return new uui(h3jVar, iA4, iB2, iC, stcVarV, false, false, qxcVarD != null ? new Integer(qxcVarD.b()) : null, 96);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xyb
    public final Object o(String str, ja3 ja3Var) {
        j5i j5iVar;
        if (ja3Var instanceof j5i) {
            j5iVar = (j5i) ja3Var;
            int i = j5iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j5iVar.x = i - Integer.MIN_VALUE;
            } else {
                j5iVar = new j5i(this, (la3) ja3Var);
            }
        } else {
            j5iVar = new j5i(this, (la3) ja3Var);
        }
        Object objT = j5iVar.v;
        int i2 = j5iVar.x;
        byte b = 1;
        ja3 ja3Var2 = null;
        try {
            if (i2 == 0) {
                d26.N(objT);
                ac3 ac3Var = this.e;
                i5i i5iVar = new i5i(this, str, ja3Var2, b);
                j5iVar.x = 1;
                objT = i53.T(ac3Var, i5iVar, j5iVar);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            return (y7j) objT;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return new y7j(3, (ArrayList) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xyb
    public final Object q(int i, int i2, ja3 ja3Var, String str) throws dyb {
        c5i c5iVar;
        ka4 ka4VarA;
        j0i j0iVarO;
        rei reiVarA;
        String str2;
        String strB;
        if (ja3Var instanceof c5i) {
            c5iVar = (c5i) ja3Var;
            int i3 = c5iVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5iVar.x = i3 - Integer.MIN_VALUE;
            } else {
                c5iVar = new c5i(this, (la3) ja3Var);
            }
        } else {
            c5iVar = new c5i(this, (la3) ja3Var);
        }
        c5i c5iVar2 = c5iVar;
        Object objE = c5iVar2.v;
        int i4 = c5iVar2.x;
        if (i4 == 0) {
            d26.N(objE);
            c5iVar2.x = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "users/{id}/likes/lists", new k9i(str, i, i2, (byte) 5), new v9i(bm2Var, (byte) 14), c5iVar2);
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
        if (q5i.a.contains(new Integer(pbdVar.a))) {
            throw new dyb();
        }
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Iterable iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m4i m4iVarA = ((hzh) it.next()).a();
            if (m4iVarA == null || (j0iVarO = m4iVarA.o()) == null || (reiVarA = j0iVarO.a()) == null || (str2 = reiVarA.a) == null) {
                ka4VarA = null;
            } else {
                if (xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    ka4 ka4VarT = tl8.T(m4iVarA);
                    j0i j0iVarO2 = m4iVarA.o();
                    if (j0iVarO2 == null || (strB = j0iVarO2.c()) == null) {
                        j0i j0iVarO3 = m4iVarA.o();
                        strB = j0iVarO3 != null ? j0iVarO3.b() : null;
                    }
                    ka4VarA = ka4.a(ka4VarT, strB, str2, null, 639);
                } else {
                    ka4VarA = null;
                }
            }
            if (ka4VarA != null) {
                arrayList.add(ka4VarA);
            }
        }
        return new z2b(arrayList, ayc.z(pbdVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xyb
    public final Object r(String str, ja3 ja3Var) {
        e5i e5iVar;
        if (ja3Var instanceof e5i) {
            e5iVar = (e5i) ja3Var;
            int i = e5iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                e5iVar.x = i - Integer.MIN_VALUE;
            } else {
                e5iVar = new e5i(this, (la3) ja3Var);
            }
        } else {
            e5iVar = new e5i(this, (la3) ja3Var);
        }
        Object objY = e5iVar.v;
        int i2 = e5iVar.x;
        try {
            if (i2 == 0) {
                d26.N(objY);
                x9i x9iVar = this.b;
                e5iVar.x = 1;
                objY = x9i.y(x9iVar, str, e5iVar);
                jc3 jc3Var = jc3.q;
                if (objY == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objY);
            }
            pbd pbdVar = (pbd) objY;
            if (pbdVar.a()) {
                oei oeiVar = (oei) pbdVar.d;
                return oeiVar != null ? c2i.D(oeiVar) : new acd(new Exception("Empty response"));
            }
            int i3 = pbdVar.a;
            if (i3 == 404) {
                return new acd(new svb());
            }
            return i3 == 401 ? new acd(new kwb()) : new acd(new Exception("Failed to load profile"));
        } catch (Exception e) {
            return new acd(e);
        }
    }

    @Override // defpackage.xyb
    public final rg5 s() {
        return this.a.g;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [byte, int] */
    @Override // defpackage.xyb
    public final Object t(int i, String str, String str2, int i2, ja3 ja3Var) {
        y4i y4iVar;
        ?? r13;
        ?? r14;
        pbd pbdVar;
        ?? r15;
        if (ja3Var instanceof y4i) {
            y4iVar = (y4i) ja3Var;
            int i3 = y4iVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                y4iVar.y = i3 - Integer.MIN_VALUE;
            } else {
                y4iVar = new y4i(this, (la3) ja3Var);
            }
        } else {
            y4iVar = new y4i(this, (la3) ja3Var);
        }
        y4i y4iVar2 = y4iVar;
        Object objE = y4iVar2.w;
        int i4 = y4iVar2.y;
        try {
            if (i4 == 0) {
                d26.N(objE);
                byte b = 11;
                jc3 jc3Var = jc3.q;
                if (str == null) {
                    ydi ydiVar = this.c;
                    int iC0 = ul8.c0(str2);
                    y4iVar2.v = i2;
                    y4iVar2.y = 1;
                    bm2 bm2Var = ydiVar.a;
                    objE = bm2Var.e(qo6.b, "sync/history/movies/{movie_id}", new tdi(iC0, i, i2, (byte) 1), new wdi(bm2Var, b), y4iVar2);
                    if (objE != jc3Var) {
                        r14 = i2;
                        pbdVar = (pbd) objE;
                        r15 = r14;
                    }
                } else {
                    x9i x9iVar = this.b;
                    int iC1 = ul8.c0(str2);
                    y4iVar2.v = i2;
                    y4iVar2.y = 2;
                    bm2 bm2Var2 = x9iVar.a;
                    objE = bm2Var2.e(qo6.b, "users/{id}/history/movies/{movie_id}", new m9i((byte) 1, iC1, i, i2, str), new v9i(bm2Var2, b), y4iVar2);
                    if (objE != jc3Var) {
                        r13 = i2;
                        pbdVar = (pbd) objE;
                        r15 = r13;
                    }
                }
                return jc3Var;
            }
            if (i4 == 1) {
                byte b2 = y4iVar2.v;
                d26.N(objE);
                r14 = b2;
                pbdVar = (pbd) objE;
                r15 = r14;
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b3 = y4iVar2.v;
                d26.N(objE);
                r13 = b3;
                pbdVar = (pbd) objE;
                r15 = r13;
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            return new xe6(list, list.size() >= r15);
        } catch (Exception unused) {
            return new xe6();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.xyb
    public final Object u(ja3 ja3Var) {
        k5i k5iVar;
        String str;
        Object objV;
        String str2;
        Object objV2;
        String str3;
        String str4;
        if (ja3Var instanceof k5i) {
            k5iVar = (k5i) ja3Var;
            int i = k5iVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                k5iVar.A = i - Integer.MIN_VALUE;
            } else {
                k5iVar = new k5i(this, ja3Var);
            }
        } else {
            k5iVar = new k5i(this, ja3Var);
        }
        Object objV3 = k5iVar.y;
        int i2 = k5iVar.A;
        xl0 xl0Var = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV3);
            rg5 rg5Var = xl0Var.h;
            k5iVar.A = 1;
            objV3 = bf3.v(rg5Var, k5iVar);
            if (objV3 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objV3);
        } else {
            if (i2 == 2) {
                String str5 = k5iVar.v;
                d26.N(objV3);
                objV = objV3;
                str = str5;
                str2 = (String) objV;
                rg5 rg5Var2 = xl0Var.g;
                k5iVar.v = str;
                k5iVar.w = str2;
                k5iVar.x = str;
                k5iVar.A = 3;
                objV2 = bf3.v(rg5Var2, k5iVar);
                if (objV2 != jc3Var) {
                    str3 = str;
                    str4 = str3;
                    objV3 = objV2;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str6 = k5iVar.x;
            str2 = k5iVar.w;
            String str7 = k5iVar.v;
            d26.N(objV3);
            str3 = str6;
            str4 = str7;
        }
        return new nui(str2, str3, (String) objV3, str4, (String) null, (String) null, (String) null, false, 496);
        str = (String) objV3;
        if (str == null) {
            return null;
        }
        rg5 rg5Var3 = xl0Var.i;
        k5iVar.v = str;
        k5iVar.A = 2;
        objV = bf3.v(rg5Var3, k5iVar);
        if (objV != jc3Var) {
            str2 = (String) objV;
            rg5 rg5Var4 = xl0Var.g;
            k5iVar.v = str;
            k5iVar.w = str2;
            k5iVar.x = str;
            k5iVar.A = 3;
            objV2 = bf3.v(rg5Var4, k5iVar);
            if (objV2 != jc3Var) {
                str3 = str;
                str4 = str3;
                objV3 = objV2;
                return new nui(str2, str3, (String) objV3, str4, (String) null, (String) null, (String) null, false, 496);
            }
        }
        return jc3Var;
    }
}
