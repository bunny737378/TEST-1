package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class gwh implements w73 {
    public final gw0 a;
    public final ki6 b;
    public final j8i c;
    public final b2i d;
    public final obi e;
    public final ne4 f;
    public final x9i g;
    public final hhi h;
    public final i23 i;

    public gwh(gw0 gw0Var, ki6 ki6Var, j8i j8iVar, b2i b2iVar, obi obiVar, ne4 ne4Var, x9i x9iVar, hhi hhiVar) {
        gw0Var.getClass();
        ki6Var.getClass();
        j8iVar.getClass();
        b2iVar.getClass();
        obiVar.getClass();
        ne4Var.getClass();
        x9iVar.getClass();
        hhiVar.getClass();
        this.a = gw0Var;
        this.b = ki6Var;
        this.c = j8iVar;
        this.d = b2iVar;
        this.e = obiVar;
        this.f = ne4Var;
        this.g = x9iVar;
        this.h = hhiVar;
        new ef8("TraktContentSource");
        this.i = new i23();
        ov0 ov0Var = wv0.Companion;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r7 != r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r7 == r8) goto L28;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(defpackage.la3 r7, defpackage.wh9 r8, java.lang.Integer r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.A(la3, wh9, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0064 A[Catch: Exception -> 0x00a5, CancellationException -> 0x00a8, LOOP:0: B:27:0x005e->B:29:0x0064, LOOP_END, TryCatch #2 {CancellationException -> 0x00a8, Exception -> 0x00a5, blocks: (B:12:0x0026, B:26:0x004f, B:27:0x005e, B:29:0x0064, B:16:0x0031, B:35:0x0081, B:36:0x0090, B:38:0x0096, B:19:0x0038, B:23:0x0042, B:31:0x0073), top: B:46:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0096 A[Catch: Exception -> 0x00a5, CancellationException -> 0x00a8, LOOP:1: B:36:0x0090->B:38:0x0096, LOOP_END, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00a8, Exception -> 0x00a5, blocks: (B:12:0x0026, B:26:0x004f, B:27:0x005e, B:29:0x0064, B:16:0x0031, B:35:0x0081, B:36:0x0090, B:38:0x0096, B:19:0x0038, B:23:0x0042, B:31:0x0073), top: B:46:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object C(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        wvh wvhVar;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        if (la3Var instanceof wvh) {
            wvhVar = (wvh) la3Var;
            int i = wvhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wvhVar.x = i - Integer.MIN_VALUE;
            } else {
                wvhVar = new wvh(this, la3Var);
            }
        } else {
            wvhVar = new wvh(this, la3Var);
        }
        Object obj = wvhVar.v;
        int i2 = wvhVar.x;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    d26.N(obj);
                    Iterable iterable = (Iterable) obj;
                    arrayList = new ArrayList(rl2.t0(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(e77.e0((l1i) it.next()));
                    }
                    return arrayList;
                }
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Iterable iterable2 = (Iterable) obj;
                arrayList2 = new ArrayList(rl2.t0(iterable2, 10));
                it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(e77.f0((hai) it2.next()));
                }
                return arrayList2;
            }
            d26.N(obj);
            int iOrdinal = wh9Var.ordinal();
            jc3 jc3Var = jc3.q;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    obi obiVar = this.e;
                    wvhVar.x = 2;
                    rji rjiVar = obi.i;
                    Object objL = obiVar.l(10, wvhVar, str);
                    if (objL != jc3Var) {
                        obj = objL;
                        Iterable iterable3 = (Iterable) obj;
                        arrayList2 = new ArrayList(rl2.t0(iterable3, 10));
                        it2 = iterable3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(e77.f0((hai) it2.next()));
                        }
                        return arrayList2;
                    }
                }
                return mp4.q;
            }
            b2i b2iVar = this.d;
            wvhVar.x = 1;
            rji rjiVar2 = b2i.g;
            Object objK = b2iVar.k(10, wvhVar, str);
            if (objK != jc3Var) {
                obj = objK;
                Iterable iterable4 = (Iterable) obj;
                arrayList = new ArrayList(rl2.t0(iterable4, 10));
                it = iterable4.iterator();
                while (it.hasNext()) {
                    arrayList.add(e77.e0((l1i) it.next()));
                }
                return arrayList;
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object D(na4 na4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        nvh nvhVar;
        jc3 jc3Var;
        if (ja3Var instanceof nvh) {
            nvhVar = (nvh) ja3Var;
            int i2 = nvhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nvhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                nvhVar = new nvh(this, (la3) ja3Var);
            }
        } else {
            nvhVar = new nvh(this, (la3) ja3Var);
        }
        nvh nvhVar2 = nvhVar;
        Object objE = nvhVar2.v;
        int i3 = nvhVar2.x;
        if (i3 == 0) {
            d26.N(objE);
            na4Var.getClass();
            int iOrdinal = na4Var.ordinal();
            g2i g2iVar = g2i.t;
            switch (iOrdinal) {
                case 0:
                case 10:
                case 11:
                case 12:
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    List list = ga4Var.a;
                    rc5 rc5Var = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list, rc5Var, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 1:
                    g2iVar = g2i.u;
                    List list2 = ga4Var.a;
                    rc5 rc5Var2 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list2, rc5Var2, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 2:
                    g2iVar = g2i.v;
                    List list3 = ga4Var.a;
                    rc5 rc5Var3 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list3, rc5Var3, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 3:
                    g2iVar = g2i.w;
                    List list4 = ga4Var.a;
                    rc5 rc5Var4 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list4, rc5Var4, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 4:
                    g2iVar = g2i.x;
                    List list5 = ga4Var.a;
                    rc5 rc5Var5 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list5, rc5Var5, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 5:
                    g2iVar = g2i.y;
                    List list6 = ga4Var.a;
                    rc5 rc5Var6 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list6, rc5Var6, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 6:
                    g2iVar = g2i.z;
                    List list7 = ga4Var.a;
                    rc5 rc5Var7 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list7, rc5Var7, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 7:
                    g2iVar = g2i.A;
                    List list8 = ga4Var.a;
                    rc5 rc5Var8 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list8, rc5Var8, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 8:
                    g2iVar = g2i.B;
                    List list9 = ga4Var.a;
                    rc5 rc5Var9 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list9, rc5Var9, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 9:
                    g2iVar = g2i.C;
                    List list10 = ga4Var.a;
                    rc5 rc5Var10 = ga4Var.c;
                    nvhVar2.x = 1;
                    objE = this.b.e(g2iVar, i, list10, rc5Var10, z, nvhVar2);
                    jc3Var = jc3.q;
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    break;
                default:
                    qp3.c();
                    return null;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        z2b z2bVar = (z2b) objE;
        Iterable iterable = (Iterable) z2bVar.a;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(e77.e0((l1i) it.next()));
        }
        return new o73(arrayList, z2bVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object F(int i, la3 la3Var) {
        yvh yvhVar;
        List list;
        Object next;
        h3i h3iVarC;
        yyh yyhVarG;
        if (la3Var instanceof yvh) {
            yvhVar = (yvh) la3Var;
            int i2 = yvhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yvhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                yvhVar = new yvh(this, la3Var);
            }
        } else {
            yvhVar = new yvh(this, la3Var);
        }
        yvh yvhVar2 = yvhVar;
        Object objI = yvhVar2.v;
        int i3 = yvhVar2.x;
        try {
            if (i3 == 0) {
                d26.N(objI);
                x9i x9iVar = this.g;
                String strValueOf = String.valueOf(i);
                yvhVar2.x = 1;
                objI = x9iVar.I("tmdb", strValueOf, "person", "full,images", yvhVar2);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objI);
            }
            pbd pbdVar = (pbd) objI;
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!e77.i(((m8i) next).e(), "person"));
                m8i m8iVar = (m8i) next;
                if (m8iVar != null && (h3iVarC = m8iVar.c()) != null && (yyhVarG = h3iVarC.g()) != null) {
                    return String.valueOf(yyhVarG.a);
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object G(String str, Integer num, ja3 ja3Var) {
        rvh rvhVar;
        zwh zwhVar;
        if (ja3Var instanceof rvh) {
            rvhVar = (rvh) ja3Var;
            int i = rvhVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                rvhVar.z = i - Integer.MIN_VALUE;
            } else {
                rvhVar = new rvh(this, (la3) ja3Var);
            }
        } else {
            rvhVar = new rvh(this, (la3) ja3Var);
        }
        Object objI = rvhVar.x;
        int i2 = rvhVar.z;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objI);
                obi obiVar = this.e;
                rvhVar.v = str;
                rvhVar.z = 1;
                objI = obiVar.i(rvhVar, num, str);
                if (objI != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                str = rvhVar.v;
                d26.N(objI);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zwhVar = rvhVar.w;
                d26.N(objI);
            }
            return e77.Z(zwhVar, (String) objI);
            zwh zwhVar2 = (zwh) objI;
            if (zwhVar2 != null) {
                rvhVar.v = null;
                rvhVar.w = zwhVar2;
                rvhVar.z = 2;
                objI = Q(str, rvhVar);
                if (objI != jc3Var) {
                    zwhVar = zwhVar2;
                    return e77.Z(zwhVar, (String) objI);
                }
                return jc3Var;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Serializable H(String str, x73 x73Var, la3 la3Var) {
        awh awhVar;
        itd itdVar;
        qh9 qh9VarF0;
        if (la3Var instanceof awh) {
            awhVar = (awh) la3Var;
            int i = awhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                awhVar.x = i - Integer.MIN_VALUE;
            } else {
                awhVar = new awh(this, la3Var);
            }
        } else {
            awhVar = new awh(this, la3Var);
        }
        Object objB = awhVar.v;
        int i2 = awhVar.x;
        if (i2 == 0) {
            d26.N(objB);
            int iOrdinal = x73Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    itdVar = itd.w;
                } else if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                return mp4.q;
            }
            itdVar = itd.v;
            awhVar.x = 1;
            objB = this.c.b(str, itdVar, 1, awhVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        z2b z2bVar = (z2b) objB;
        if (z2bVar != null) {
            Iterable<m8i> iterable = (Iterable) z2bVar.a;
            ArrayList arrayList = new ArrayList();
            for (m8i m8iVar : iterable) {
                l1i l1iVarB = m8iVar.b();
                if (l1iVarB != null) {
                    qh9VarF0 = e77.e0(l1iVarB);
                } else {
                    hai haiVarD = m8iVar.d();
                    qh9VarF0 = haiVarD != null ? e77.f0(haiVarD) : null;
                }
                if (qh9VarF0 != null) {
                    arrayList.add(qh9VarF0);
                }
            }
            return arrayList;
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object I(String str, ja3 ja3Var) {
        uvh uvhVar;
        pbd pbdVar;
        if (ja3Var instanceof uvh) {
            uvhVar = (uvh) ja3Var;
            int i = uvhVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                uvhVar.z = i - Integer.MIN_VALUE;
            } else {
                uvhVar = new uvh(this, (la3) ja3Var);
            }
        } else {
            uvhVar = new uvh(this, (la3) ja3Var);
        }
        Object objJ = uvhVar.x;
        int i2 = uvhVar.z;
        x9i x9iVar = this.g;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                uvhVar.v = str;
                uvhVar.z = 1;
                objJ = x9i.j(x9iVar, str, uvhVar);
                if (objJ != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                str = uvhVar.v;
                d26.N(objJ);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pbdVar = uvhVar.w;
                d26.N(objJ);
            }
            pbd pbdVar2 = (pbd) objJ;
            if (pbdVar.a() || !pbdVar2.a()) {
                return null;
            }
            q3i q3iVar = (q3i) pbdVar.d;
            if (q3iVar == null) {
                q3iVar = new q3i();
            }
            d4i d4iVar = (d4i) pbdVar2.d;
            if (d4iVar == null) {
                d4iVar = new d4i();
            }
            return new kgb(e77.J(q3iVar, d4iVar));
            pbd pbdVar3 = (pbd) objJ;
            uvhVar.v = str;
            uvhVar.w = pbdVar3;
            uvhVar.z = 2;
            Object objK = x9i.k(x9iVar, str, uvhVar);
            if (objK != jc3Var) {
                objJ = objK;
                pbdVar = pbdVar3;
                pbd pbdVar4 = (pbd) objJ;
                if (pbdVar.a()) {
                }
                return null;
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object J(String str, wh9 wh9Var, ja3 ja3Var) {
        jvh jvhVar;
        List list;
        if (ja3Var instanceof jvh) {
            jvhVar = (jvh) ja3Var;
            int i = jvhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jvhVar.x = i - Integer.MIN_VALUE;
            } else {
                jvhVar = new jvh(this, (la3) ja3Var);
            }
        } else {
            jvhVar = new jvh(this, (la3) ja3Var);
        }
        Object obj = jvhVar.v;
        int i2 = jvhVar.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                int iOrdinal = wh9Var.ordinal();
                jc3 jc3Var = jc3.q;
                if (iOrdinal == 0) {
                    b2i b2iVar = this.d;
                    jvhVar.x = 1;
                    Object objB = b2iVar.b(str, jvhVar);
                    if (objB != jc3Var) {
                        obj = objB;
                        list = (List) obj;
                    }
                } else if (iOrdinal != 1) {
                    list = mp4Var;
                } else {
                    obi obiVar = this.e;
                    jvhVar.x = 2;
                    Object objF = obiVar.f(str, jvhVar);
                    if (objF != jc3Var) {
                        obj = objF;
                        list = (List) obj;
                    }
                }
                return jc3Var;
            }
            if (i2 == 1) {
                d26.N(obj);
                list = (List) obj;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                list = (List) obj;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e77.a0((nzh) it.next(), false));
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (r12 == r0) goto L31;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(defpackage.zs6 r9, java.lang.String r10, boolean r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.L(zs6, java.lang.String, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
    
        if (r13 == r8) goto L57;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(defpackage.cte r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.M(cte, la3):java.lang.Object");
    }

    @Override // defpackage.w73
    public final Object N(nv9 nv9Var, g0a g0aVar) {
        Object objD = ((ff9) this.f.getValue()).d(nv9Var, g0aVar);
        return objD == jc3.q ? objD : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object O(cte cteVar, la3 la3Var) {
        ewh ewhVar;
        List list;
        List list2;
        Object objT;
        if (la3Var instanceof ewh) {
            ewhVar = (ewh) la3Var;
            int i = ewhVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ewhVar.z = i - Integer.MIN_VALUE;
            } else {
                ewhVar = new ewh(this, la3Var);
            }
        } else {
            ewhVar = new ewh(this, la3Var);
        }
        Object objR = ewhVar.x;
        int i2 = ewhVar.z;
        ja3 ja3Var = null;
        Serializable serializable = jc3.q;
        if (i2 == 0) {
            d26.N(objR);
            String strD = cteVar.d();
            ewhVar.v = cteVar;
            ewhVar.z = 1;
            objR = this.e.r(strD, ewhVar);
            if (objR != serializable) {
            }
            return serializable;
        }
        if (i2 == 1) {
            cteVar = ewhVar.v;
            d26.N(objR);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objR);
                    return objR;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = ewhVar.w;
            d26.N(objR);
        }
        String strA = (String) objR;
        list = list2;
        ay3 ay3Var = xc4.a;
        lhg lhgVar = new lhg((byte) 10, ja3Var, list, strA);
        ewhVar.v = null;
        ewhVar.w = null;
        ewhVar.z = 3;
        objT = i53.T(ay3Var, lhgVar, ewhVar);
        if (objT == serializable) {
            return serializable;
        }
        return objT;
        list = (List) objR;
        this.i.g(cteVar.d(), list);
        ore oreVarB = cteVar.b();
        if (oreVarB == null || (strA = oreVarB.a()) == null) {
            String strD2 = cteVar.d();
            ewhVar.v = null;
            ewhVar.w = list;
            ewhVar.z = 2;
            Serializable serializableQ = Q(strD2, ewhVar);
            if (serializableQ != serializable) {
                objR = serializableQ;
                list2 = list;
                String strA2 = (String) objR;
                list = list2;
                ay3 ay3Var2 = xc4.a;
                lhg lhgVar2 = new lhg((byte) 10, ja3Var, list, strA2);
                ewhVar.v = null;
                ewhVar.w = null;
                ewhVar.z = 3;
                objT = i53.T(ay3Var2, lhgVar2, ewhVar);
                if (objT == serializable) {
                    return objT;
                }
            }
        } else {
            ay3 ay3Var3 = xc4.a;
            lhg lhgVar3 = new lhg((byte) 10, ja3Var, list, strA2);
            ewhVar.v = null;
            ewhVar.w = null;
            ewhVar.z = 3;
            objT = i53.T(ay3Var3, lhgVar3, ewhVar);
            if (objT == serializable) {
                return objT;
            }
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable Q(String str, la3 la3Var) {
        ivh ivhVar;
        Serializable acdVar;
        if (la3Var instanceof ivh) {
            ivhVar = (ivh) la3Var;
            int i = ivhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ivhVar.x = i - Integer.MIN_VALUE;
            } else {
                ivhVar = new ivh(this, la3Var);
            }
        } else {
            ivhVar = new ivh(this, la3Var);
        }
        Object objM0 = ivhVar.v;
        int i2 = ivhVar.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(objM0);
                ff9 ff9Var = (ff9) this.f.getValue();
                ivhVar.x = 1;
                objM0 = leg.M0(ivhVar, new rbc(str, ja3Var, (byte) 28), ff9Var.c.a, true, false);
                jc3 jc3Var = jc3.q;
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objM0);
            }
            acdVar = (String) objM0;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            return null;
        }
        return acdVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:62:0x0137  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0195  */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e8  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009e, code lost:
    
        if (r1 == r12) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R(java.lang.String r35, defpackage.la3 r36) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.R(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r6 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r6 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(defpackage.la3 r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.zvh
            if (r0 == 0) goto L13
            r0 = r6
            zvh r0 = (defpackage.zvh) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            zvh r0 = new zvh
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 1
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L33
            if (r1 == r2) goto L2f
            if (r1 != r3) goto L29
            defpackage.d26.N(r6)
            goto L70
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            return r4
        L2f:
            defpackage.d26.N(r6)
            goto L45
        L33:
            defpackage.d26.N(r6)
            r6 = 6
            jc3 r1 = defpackage.jc3.q
            x9i r5 = r5.g
            if (r8 == 0) goto L67
            r0.x = r2
            java.lang.Object r6 = defpackage.x9i.f(r6, r0, r5, r7, r4)
            if (r6 == r1) goto L6f
        L45:
            pbd r6 = (defpackage.pbd) r6
            int r5 = r6.a
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r5)
            java.lang.Object r5 = r6.d
            l1i r5 = (defpackage.l1i) r5
            if (r5 == 0) goto L60
            yyh r5 = r5.c
            if (r5 == 0) goto L60
            int r5 = r5.a
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            goto L61
        L60:
            r6 = r4
        L61:
            k3b r5 = new k3b
            r5.<init>(r7, r6)
            goto L91
        L67:
            r0.x = r3
            java.lang.Object r6 = defpackage.x9i.n(r6, r0, r5, r7, r4)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            pbd r6 = (defpackage.pbd) r6
            int r5 = r6.a
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r5)
            java.lang.Object r5 = r6.d
            hai r5 = (defpackage.hai) r5
            if (r5 == 0) goto L8b
            yyh r5 = r5.c
            if (r5 == 0) goto L8b
            int r5 = r5.a
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            goto L8c
        L8b:
            r6 = r4
        L8c:
            k3b r5 = new k3b
            r5.<init>(r7, r6)
        L91:
            java.lang.Object r6 = r5.q
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Object r5 = r5.t
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto Lad
            cmh r6 = new cmh
            int r5 = r5.intValue()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r6.<init>(r5)
            return r6
        Lad:
            r5 = 404(0x194, float:5.66E-43)
            if (r6 != r5) goto Lb4
            dmh r5 = defpackage.dmh.a
            return r5
        Lb4:
            java.lang.String r5 = "Trakt slug lookup failed: "
            java.lang.String r5 = defpackage.bjb.n(r5, r6)
            defpackage.ds.r(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.S(la3, java.lang.String, boolean):java.lang.Object");
    }

    @Override // defpackage.w73
    public final Object a(la3 la3Var, String str, boolean z) {
        return this.e.u(str, la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object b(zs6 zs6Var, String str, x73 x73Var, la3 la3Var) {
        bwh bwhVar;
        String str2;
        String str3;
        if (la3Var instanceof bwh) {
            bwhVar = (bwh) la3Var;
            int i = bwhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwhVar.x = i - Integer.MIN_VALUE;
            } else {
                bwhVar = new bwh(this, la3Var);
            }
        } else {
            bwhVar = new bwh(this, la3Var);
        }
        Object objA = bwhVar.v;
        int i2 = bwhVar.x;
        if (i2 == 0) {
            d26.N(objA);
            int iOrdinal = zs6Var.ordinal();
            if (iOrdinal == 1) {
                str2 = "trakt";
            } else if (iOrdinal == 2) {
                str2 = "imdb";
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        str2 = "tvdb";
                    }
                    return null;
                }
                str2 = "tmdb";
            }
            if (zs6Var == zs6.u || edg.H0(str) != null) {
                int i3 = x73Var == null ? -1 : hvh.a[x73Var.ordinal()];
                if (i3 == -1) {
                    str3 = "movie,show";
                } else if (i3 == 1) {
                    str3 = "movie";
                } else {
                    if (i3 != 2 && i3 != 3) {
                        qp3.c();
                        return null;
                    }
                    str3 = "show";
                }
                bwhVar.x = 1;
                objA = this.c.a(str2, str, str3, bwhVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objA);
        m8i m8iVar = (m8i) ql2.M0((List) objA);
        if (m8iVar != null) {
            l1i l1iVarB = m8iVar.b();
            if (l1iVarB != null) {
                return e77.e0(l1iVarB);
            }
            hai haiVarD = m8iVar.d();
            if (haiVarD != null) {
                return e77.f0(haiVarD);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object d(ma4 ma4Var, la4 la4Var, int i, boolean z, ja3 ja3Var) {
        mvh mvhVar;
        n0i n0iVar;
        uzh uzhVar;
        if (ja3Var instanceof mvh) {
            mvhVar = (mvh) ja3Var;
            int i2 = mvhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mvhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                mvhVar = new mvh(this, (la3) ja3Var);
            }
        } else {
            mvhVar = new mvh(this, (la3) ja3Var);
        }
        mvh mvhVar2 = mvhVar;
        Object objD = mvhVar2.v;
        int i3 = mvhVar2.x;
        if (i3 == 0) {
            d26.N(objD);
            ma4Var.getClass();
            int iOrdinal = ma4Var.ordinal();
            if (iOrdinal == 0) {
                n0iVar = n0i.q;
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return null;
                }
                n0iVar = n0i.t;
            }
            la4Var.getClass();
            int iOrdinal2 = la4Var.ordinal();
            if (iOrdinal2 == 0) {
                uzhVar = uzh.t;
            } else if (iOrdinal2 == 1) {
                uzhVar = uzh.u;
            } else {
                if (iOrdinal2 != 2) {
                    qp3.c();
                    return null;
                }
                uzhVar = uzh.v;
            }
            uzh uzhVar2 = uzhVar;
            mvhVar2.x = 1;
            objD = this.b.d(n0iVar, uzhVar2, i, z, mvhVar2);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objD);
        }
        z2b z2bVar = (z2b) objD;
        Iterable iterable = (Iterable) z2bVar.a;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(tl8.S((nzh) it.next()));
        }
        return new o73(arrayList, z2bVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object e(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        fwh fwhVar;
        List list;
        if (la3Var instanceof fwh) {
            fwhVar = (fwh) la3Var;
            int i = fwhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fwhVar.x = i - Integer.MIN_VALUE;
            } else {
                fwhVar = new fwh(this, la3Var);
            }
        } else {
            fwhVar = new fwh(this, la3Var);
        }
        Object obj = fwhVar.v;
        int i2 = fwhVar.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                int iOrdinal = wh9Var.ordinal();
                jc3 jc3Var = jc3.q;
                if (iOrdinal == 0) {
                    b2i b2iVar = this.d;
                    fwhVar.x = 1;
                    Object objH = b2iVar.h(str, fwhVar);
                    if (objH != jc3Var) {
                        obj = objH;
                        list = (List) obj;
                    }
                } else if (iOrdinal != 1) {
                    list = mp4Var;
                } else {
                    obi obiVar = this.e;
                    fwhVar.x = 2;
                    Object objY = obiVar.y(str, fwhVar);
                    if (objY != jc3Var) {
                        obj = objY;
                        list = (List) obj;
                    }
                }
                return jc3Var;
            }
            if (i2 == 1) {
                d26.N(obj);
                list = (List) obj;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                list = (List) obj;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e77.d0((gfi) it.next()));
            }
            return uh7.Y(this.h.k(), arrayList);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4Var;
        }
    }

    @Override // defpackage.w73
    public final Object f(x73 x73Var, ja3 ja3Var) {
        x73 x73Var2 = x73.q;
        ki6 ki6Var = this.b;
        return x73Var == x73Var2 ? ki6Var.b((la3) ja3Var) : ki6Var.c((la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r11 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (r11 == r0) goto L30;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r9, defpackage.wh9 r10, defpackage.ja3 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.kvh
            if (r0 == 0) goto L14
            r0 = r11
            kvh r0 = (defpackage.kvh) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.y = r1
        L12:
            r6 = r0
            goto L1c
        L14:
            kvh r0 = new kvh
            la3 r11 = (defpackage.la3) r11
            r0.<init>(r8, r11)
            goto L12
        L1c:
            java.lang.Object r11 = r6.w
            int r0 = r6.y
            r7 = 0
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L3b
            if (r0 == r2) goto L35
            if (r0 != r1) goto L2f
            wh9 r10 = r6.v
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> Lad
            goto L8a
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r7
        L35:
            wh9 r10 = r6.v
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> Lad
            goto L64
        L3b:
            defpackage.d26.N(r11)
            wh9 r11 = defpackage.wh9.t     // Catch: java.lang.Exception -> Lad
            x9i r8 = r8.g     // Catch: java.lang.Exception -> Lad
            jc3 r0 = defpackage.jc3.q
            if (r10 != r11) goto L6b
            r6.v = r10     // Catch: java.lang.Exception -> Lad
            r6.y = r2     // Catch: java.lang.Exception -> Lad
            bm2 r1 = r8.a     // Catch: java.lang.Exception -> Lad
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> Lad
            java.lang.String r3 = "movies/{id}/stats"
            i9i r4 = new i9i     // Catch: java.lang.Exception -> Lad
            r8 = 12
            r4.<init>(r9, r8)     // Catch: java.lang.Exception -> Lad
            s9i r5 = new s9i     // Catch: java.lang.Exception -> Lad
            r8 = 25
            r5.<init>(r1, r8)     // Catch: java.lang.Exception -> Lad
            java.lang.Object r11 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lad
            if (r11 == r0) goto L89
        L64:
            pbd r11 = (defpackage.pbd) r11     // Catch: java.lang.Exception -> Lad
            java.lang.Object r8 = r11.d     // Catch: java.lang.Exception -> Lad
            q0i r8 = (defpackage.q0i) r8     // Catch: java.lang.Exception -> Lad
            goto L90
        L6b:
            r6.v = r10     // Catch: java.lang.Exception -> Lad
            r6.y = r1     // Catch: java.lang.Exception -> Lad
            bm2 r1 = r8.a     // Catch: java.lang.Exception -> Lad
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> Lad
            java.lang.String r3 = "shows/{id}/stats"
            i9i r4 = new i9i     // Catch: java.lang.Exception -> Lad
            r8 = 9
            r4.<init>(r9, r8)     // Catch: java.lang.Exception -> Lad
            t9i r5 = new t9i     // Catch: java.lang.Exception -> Lad
            r8 = 26
            r5.<init>(r1, r8)     // Catch: java.lang.Exception -> Lad
            java.lang.Object r11 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lad
            if (r11 != r0) goto L8a
        L89:
            return r0
        L8a:
            pbd r11 = (defpackage.pbd) r11     // Catch: java.lang.Exception -> Lad
            java.lang.Object r8 = r11.d     // Catch: java.lang.Exception -> Lad
            q0i r8 = (defpackage.q0i) r8     // Catch: java.lang.Exception -> Lad
        L90:
            if (r8 == 0) goto Lac
            id9 r0 = new id9     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r1 = r8.e()     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r2 = r8.d()     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r3 = r8.a()     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r4 = r8.b()     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r5 = r8.c()     // Catch: java.lang.Exception -> Lad
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> Lad
            return r0
        Lac:
            return r7
        Lad:
            r0 = move-exception
            r8 = r0
            r8.getMessage()
            java.util.Objects.toString(r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.g(java.lang.String, wh9, ja3):java.lang.Object");
    }

    @Override // defpackage.w73
    public final Object h(cte cteVar, pye pyeVar) {
        Object objE = ((ff9) this.f.getValue()).e(cteVar, pyeVar);
        return objE == jc3.q ? objE : woi.a;
    }

    @Override // defpackage.w73
    public final boolean k(ty1 ty1Var) {
        wv0 wv0Var = wv0.u;
        Set set = gw0.b;
        return this.a.b(wv0Var, ty1Var, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object m(zb4 zb4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        ovh ovhVar;
        jc3 jc3Var;
        if (ja3Var instanceof ovh) {
            ovhVar = (ovh) ja3Var;
            int i2 = ovhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ovhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ovhVar = new ovh(this, (la3) ja3Var);
            }
        } else {
            ovhVar = new ovh(this, (la3) ja3Var);
        }
        ovh ovhVar2 = ovhVar;
        Object objF = ovhVar2.v;
        int i3 = ovhVar2.x;
        if (i3 == 0) {
            d26.N(objF);
            zb4Var.getClass();
            int iOrdinal = zb4Var.ordinal();
            tbi tbiVar = tbi.t;
            switch (iOrdinal) {
                case 0:
                case 9:
                case 10:
                case 11:
                case 12:
                    List list = ga4Var.a;
                    List list2 = ga4Var.b;
                    rc5 rc5Var = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list, list2, rc5Var, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 1:
                    tbiVar = tbi.u;
                    List list3 = ga4Var.a;
                    List list4 = ga4Var.b;
                    rc5 rc5Var2 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list3, list4, rc5Var2, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 2:
                    tbiVar = tbi.v;
                    List list5 = ga4Var.a;
                    List list6 = ga4Var.b;
                    rc5 rc5Var3 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list5, list6, rc5Var3, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 3:
                    tbiVar = tbi.w;
                    List list7 = ga4Var.a;
                    List list8 = ga4Var.b;
                    rc5 rc5Var4 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list7, list8, rc5Var4, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 4:
                    tbiVar = tbi.x;
                    List list9 = ga4Var.a;
                    List list10 = ga4Var.b;
                    rc5 rc5Var5 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list9, list10, rc5Var5, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 5:
                    tbiVar = tbi.y;
                    List list11 = ga4Var.a;
                    List list12 = ga4Var.b;
                    rc5 rc5Var6 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list11, list12, rc5Var6, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 6:
                    tbiVar = tbi.z;
                    List list13 = ga4Var.a;
                    List list14 = ga4Var.b;
                    rc5 rc5Var7 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list13, list14, rc5Var7, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 7:
                    tbiVar = tbi.A;
                    List list15 = ga4Var.a;
                    List list16 = ga4Var.b;
                    rc5 rc5Var8 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list15, list16, rc5Var8, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                case 8:
                    tbiVar = tbi.B;
                    List list17 = ga4Var.a;
                    List list18 = ga4Var.b;
                    rc5 rc5Var9 = ga4Var.c;
                    ovhVar2.x = 1;
                    objF = this.b.f(tbiVar, i, list17, list18, rc5Var9, z, ovhVar2);
                    jc3Var = jc3.q;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    break;
                default:
                    qp3.c();
                    return null;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        z2b z2bVar = (z2b) objF;
        Iterable iterable = (Iterable) z2bVar.a;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(e77.f0((hai) it.next()));
        }
        return new o73(arrayList, z2bVar.b);
    }

    @Override // defpackage.w73
    public final Object n(x73 x73Var, ja3 ja3Var) {
        ki6 ki6Var = this.b;
        return ki6Var.c.y(new ai6(ki6Var, null, (byte) 1), (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object o(String str, wh9 wh9Var, ja3 ja3Var) {
        svh svhVar;
        List list;
        if (ja3Var instanceof svh) {
            svhVar = (svh) ja3Var;
            int i = svhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                svhVar.x = i - Integer.MIN_VALUE;
            } else {
                svhVar = new svh(this, (la3) ja3Var);
            }
        } else {
            svhVar = new svh(this, (la3) ja3Var);
        }
        Object obj = svhVar.v;
        int i2 = svhVar.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                int iOrdinal = wh9Var.ordinal();
                jc3 jc3Var = jc3.q;
                if (iOrdinal == 0) {
                    b2i b2iVar = this.d;
                    svhVar.x = 1;
                    Object objI = b2iVar.i(str, svhVar);
                    if (objI != jc3Var) {
                        obj = objI;
                        list = (List) obj;
                    }
                } else if (iOrdinal != 1) {
                    list = mp4Var;
                } else {
                    obi obiVar = this.e;
                    svhVar.x = 2;
                    Object objJ = obiVar.j(str, svhVar);
                    if (objJ != jc3Var) {
                        obj = objJ;
                        list = (List) obj;
                    }
                }
                return jc3Var;
            }
            if (i2 == 1) {
                d26.N(obj);
                list = (List) obj;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                list = (List) obj;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e77.a0((nzh) it.next(), true));
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return mp4Var;
        }
    }

    @Override // defpackage.w73
    public final Object p(la3 la3Var, String str, boolean z) {
        return this.d.e(str, la3Var);
    }

    @Override // defpackage.w73
    public final wv0 q() {
        return wv0.u;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d2 A[PHI: r4 r7 r9 r10 r11
      0x00d2: PHI (r4v4 p8i) = (r4v3 p8i), (r4v10 p8i) binds: [B:29:0x00d0, B:20:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r7v2 int) = (r7v1 int), (r7v6 int) binds: [B:29:0x00d0, B:20:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r9v3 java.lang.Integer) = (r9v2 java.lang.Integer), (r9v6 java.lang.Integer) binds: [B:29:0x00d0, B:20:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v6 java.lang.String) binds: [B:29:0x00d0, B:20:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r11v2 java.util.List) = (r11v1 java.util.List), (r11v4 java.util.List) binds: [B:29:0x00d0, B:20:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x0120  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139 A[LOOP:0: B:41:0x0133->B:43:0x0139, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Override // defpackage.w73
    public final Object r(int i, la3 la3Var, Integer num, String str) {
        cwh cwhVar;
        Integer num2;
        String str2;
        p8i p8iVar;
        List list;
        ff9 ff9Var;
        int i2;
        p8i p8iVar2;
        String str3;
        List list2;
        Serializable serializableQ;
        Object obj;
        List list3;
        String str4;
        String str5;
        ArrayList arrayList;
        Iterator it;
        int i3 = i;
        Integer num3 = num;
        String str6 = str;
        if (la3Var instanceof cwh) {
            cwhVar = (cwh) la3Var;
            int i4 = cwhVar.F;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cwhVar.F = i4 - Integer.MIN_VALUE;
            } else {
                cwhVar = new cwh(this, la3Var);
            }
        } else {
            cwhVar = new cwh(this, la3Var);
        }
        cwh cwhVar2 = cwhVar;
        Object objQ = cwhVar2.D;
        int i5 = cwhVar2.F;
        obi obiVar = this.e;
        Serializable serializable = jc3.q;
        if (i5 == 0) {
            d26.N(objQ);
            cwhVar2.v = str6;
            cwhVar2.w = num3;
            cwhVar2.C = i3;
            cwhVar2.F = 1;
            objQ = obiVar.q(i3, cwhVar2, num3, str6);
            if (objQ != serializable) {
            }
            return serializable;
        }
        if (i5 == 1) {
            i3 = cwhVar2.C;
            num3 = cwhVar2.w;
            str6 = cwhVar2.v;
            d26.N(objQ);
        } else {
            if (i5 == 2) {
                i3 = cwhVar2.C;
                p8i p8iVar3 = cwhVar2.x;
                Integer num4 = cwhVar2.w;
                String str7 = cwhVar2.v;
                d26.N(objQ);
                num2 = num4;
                str2 = str7;
                p8iVar = p8iVar3;
                list = (List) objQ;
                ff9Var = (ff9) this.f.getValue();
                cwhVar2.v = str2;
                cwhVar2.w = num2;
                cwhVar2.x = p8iVar;
                cwhVar2.y = list;
                cwhVar2.C = i3;
                cwhVar2.F = 3;
                i2 = i3;
                if (ff9Var.g(i2, cwhVar2, num2, str2, list) != serializable) {
                    cwhVar2.v = str2;
                    cwhVar2.w = null;
                    cwhVar2.x = p8iVar;
                    cwhVar2.y = null;
                    cwhVar2.C = i2;
                    cwhVar2.F = 4;
                    objQ = this.e.B(i2, cwhVar2, num2, str2, list);
                    if (objQ != serializable) {
                        p8iVar2 = p8iVar;
                        str3 = str2;
                        list2 = (List) objQ;
                        cwhVar2.v = null;
                        cwhVar2.w = null;
                        cwhVar2.x = null;
                        cwhVar2.y = null;
                        cwhVar2.z = p8iVar2;
                        cwhVar2.A = str3;
                        cwhVar2.B = list2;
                        cwhVar2.C = i2;
                        cwhVar2.F = 5;
                        serializableQ = Q(str3, cwhVar2);
                        if (serializableQ != serializable) {
                            String str8 = str3;
                            obj = serializableQ;
                            list3 = list2;
                            str4 = str8;
                        }
                    }
                }
                return serializable;
            }
            if (i5 == 3) {
                int i6 = cwhVar2.C;
                List list4 = cwhVar2.y;
                p8iVar = cwhVar2.x;
                Integer num5 = cwhVar2.w;
                String str9 = cwhVar2.v;
                d26.N(objQ);
                i2 = i6;
                list = list4;
                num2 = num5;
                str2 = str9;
                cwhVar2.v = str2;
                cwhVar2.w = null;
                cwhVar2.x = p8iVar;
                cwhVar2.y = null;
                cwhVar2.C = i2;
                cwhVar2.F = 4;
                objQ = this.e.B(i2, cwhVar2, num2, str2, list);
                if (objQ != serializable) {
                    p8iVar2 = p8iVar;
                    str3 = str2;
                    list2 = (List) objQ;
                    cwhVar2.v = null;
                    cwhVar2.w = null;
                    cwhVar2.x = null;
                    cwhVar2.y = null;
                    cwhVar2.z = p8iVar2;
                    cwhVar2.A = str3;
                    cwhVar2.B = list2;
                    cwhVar2.C = i2;
                    cwhVar2.F = 5;
                    serializableQ = Q(str3, cwhVar2);
                    if (serializableQ != serializable) {
                        String str10 = str3;
                        obj = serializableQ;
                        list3 = list2;
                        str4 = str10;
                    }
                }
                return serializable;
            }
            if (i5 == 4) {
                int i7 = cwhVar2.C;
                p8iVar2 = cwhVar2.x;
                String str11 = cwhVar2.v;
                d26.N(objQ);
                i2 = i7;
                str3 = str11;
                list2 = (List) objQ;
                cwhVar2.v = null;
                cwhVar2.w = null;
                cwhVar2.x = null;
                cwhVar2.y = null;
                cwhVar2.z = p8iVar2;
                cwhVar2.A = str3;
                cwhVar2.B = list2;
                cwhVar2.C = i2;
                cwhVar2.F = 5;
                serializableQ = Q(str3, cwhVar2);
                if (serializableQ != serializable) {
                    String str12 = str3;
                    obj = serializableQ;
                    list3 = list2;
                    str4 = str12;
                }
                return serializable;
            }
            if (i5 != 5) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list3 = cwhVar2.B;
            String str13 = cwhVar2.A;
            p8iVar2 = cwhVar2.z;
            d26.N(objQ);
            str4 = str13;
            obj = objQ;
        }
        str5 = (String) obj;
        p8i p8iVar4 = p8iVar2;
        int iG = p8iVar4.g();
        String strJ = p8iVar4.j();
        String strH = p8iVar4.h();
        bzh bzhVarF = p8iVar4.f();
        String strB = bzhVarF != null ? bzhVarF.b() : null;
        arrayList = new ArrayList(rl2.t0(list3, 10));
        it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(e77.Z((zwh) it.next(), str5));
        }
        Integer numB = p8iVar4.b();
        String strValueOf = String.valueOf(p8iVar4.e().a);
        gu3 gu3Var = gu3.a;
        return new sud(str4, iG, strJ, strH, strB, arrayList, numB, strValueOf, gu3.a(p8iVar4.d(), str5), p8iVar4.i());
        p8i p8iVar5 = (p8i) objQ;
        cwhVar2.v = str6;
        cwhVar2.w = num3;
        cwhVar2.x = p8iVar5;
        cwhVar2.C = i3;
        cwhVar2.F = 2;
        Object objP = obiVar.p(i3, cwhVar2, str6);
        if (objP != serializable) {
            num2 = num3;
            str2 = str6;
            p8iVar = p8iVar5;
            objQ = objP;
            list = (List) objQ;
            ff9Var = (ff9) this.f.getValue();
            cwhVar2.v = str2;
            cwhVar2.w = num2;
            cwhVar2.x = p8iVar;
            cwhVar2.y = list;
            cwhVar2.C = i3;
            cwhVar2.F = 3;
            i2 = i3;
            if (ff9Var.g(i2, cwhVar2, num2, str2, list) != serializable) {
                cwhVar2.v = str2;
                cwhVar2.w = null;
                cwhVar2.x = p8iVar;
                cwhVar2.y = null;
                cwhVar2.C = i2;
                cwhVar2.F = 4;
                objQ = this.e.B(i2, cwhVar2, num2, str2, list);
                if (objQ != serializable) {
                    p8iVar2 = p8iVar;
                    str3 = str2;
                    list2 = (List) objQ;
                    cwhVar2.v = null;
                    cwhVar2.w = null;
                    cwhVar2.x = null;
                    cwhVar2.y = null;
                    cwhVar2.z = p8iVar2;
                    cwhVar2.A = str3;
                    cwhVar2.B = list2;
                    cwhVar2.C = i2;
                    cwhVar2.F = 5;
                    serializableQ = Q(str3, cwhVar2);
                    if (serializableQ != serializable) {
                        String str14 = str3;
                        obj = serializableQ;
                        list3 = list2;
                        str4 = str14;
                        str5 = (String) obj;
                        p8i p8iVar6 = p8iVar2;
                        int iG2 = p8iVar6.g();
                        String strJ2 = p8iVar6.j();
                        String strH2 = p8iVar6.h();
                        bzh bzhVarF2 = p8iVar6.f();
                        if (bzhVarF2 != null) {
                        }
                        arrayList = new ArrayList(rl2.t0(list3, 10));
                        it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(e77.Z((zwh) it.next(), str5));
                        }
                        Integer numB2 = p8iVar6.b();
                        String strValueOf2 = String.valueOf(p8iVar6.e().a);
                        gu3 gu3Var2 = gu3.a;
                        return new sud(str4, iG2, strJ2, strH2, strB, arrayList, numB2, strValueOf2, gu3.a(p8iVar6.d(), str5), p8iVar6.i());
                    }
                }
            }
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r6 != r7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r6 == r7) goto L28;
     */
    @Override // defpackage.w73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.la3 r6, defpackage.wh9 r7, java.lang.String r8) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.vvh
            if (r0 == 0) goto L13
            r0 = r6
            vvh r0 = (defpackage.vvh) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            vvh r0 = new vvh
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.d26.N(r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            goto L4a
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            return r4
        L2f:
            defpackage.d26.N(r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            goto L58
        L33:
            defpackage.d26.N(r6)
            int r6 = r7.ordinal()     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            jc3 r7 = defpackage.jc3.q
            if (r6 == 0) goto L4d
            if (r6 != r3) goto L5f
            obi r5 = r5.e     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            r0.x = r2     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            java.lang.Object r6 = r5.v(r8, r0)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            if (r6 == r7) goto L57
        L4a:
            lxh r6 = (defpackage.lxh) r6     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            goto L5a
        L4d:
            b2i r5 = r5.d     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            r0.x = r3     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            java.lang.Object r6 = r5.f(r8, r0)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            if (r6 != r7) goto L58
        L57:
            return r7
        L58:
            lxh r6 = (defpackage.lxh) r6     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
        L5a:
            kf9 r5 = defpackage.qqh.q(r6)     // Catch: java.lang.Exception -> L5f java.util.concurrent.CancellationException -> L60
            return r5
        L5f:
            return r4
        L60:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwh.s(la3, wh9, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d A[LOOP:0: B:23:0x0077->B:25:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object w(int i, la3 la3Var, Integer num, String str) {
        dwh dwhVar;
        String str2;
        ArrayList arrayList;
        Iterator it;
        if (la3Var instanceof dwh) {
            dwhVar = (dwh) la3Var;
            int i2 = dwhVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dwhVar.B = i2 - Integer.MIN_VALUE;
            } else {
                dwhVar = new dwh(this, la3Var);
            }
        } else {
            dwhVar = new dwh(this, la3Var);
        }
        Object objQ = dwhVar.z;
        int i3 = dwhVar.B;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objQ);
            dwhVar.v = str;
            dwhVar.w = num;
            dwhVar.y = i;
            dwhVar.B = 1;
            objQ = Q(str, dwhVar);
            if (objQ != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            i = dwhVar.y;
            num = dwhVar.w;
            str = dwhVar.v;
            d26.N(objQ);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = dwhVar.x;
            d26.N(objQ);
        }
        Iterable iterable = (Iterable) objQ;
        arrayList = new ArrayList(rl2.t0(iterable, 10));
        it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(e77.Z((zwh) it.next(), str2));
        }
        return arrayList;
        String str3 = (String) objQ;
        dwhVar.v = null;
        dwhVar.w = null;
        dwhVar.x = str3;
        dwhVar.y = i;
        dwhVar.B = 2;
        Object objO = this.e.o(i, dwhVar, num, str);
        if (objO != jc3Var) {
            objQ = objO;
            str2 = str3;
            Iterable iterable2 = (Iterable) objQ;
            arrayList = new ArrayList(rl2.t0(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList.add(e77.Z((zwh) it.next(), str2));
            }
            return arrayList;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object y(String str, la3 la3Var) {
        tvh tvhVar;
        if (la3Var instanceof tvh) {
            tvhVar = (tvh) la3Var;
            int i = tvhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tvhVar.x = i - Integer.MIN_VALUE;
            } else {
                tvhVar = new tvh(this, la3Var);
            }
        } else {
            tvhVar = new tvh(this, la3Var);
        }
        Object objR = tvhVar.v;
        int i2 = tvhVar.x;
        try {
            if (i2 == 0) {
                d26.N(objR);
                tvhVar.x = 1;
                objR = R(str, tvhVar);
                Object obj = jc3.q;
                if (objR == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objR);
            }
            return (teb) objR;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }
}
