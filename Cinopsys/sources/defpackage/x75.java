package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class x75 extends pzi {
    public final wv0 b;
    public final k65 c;
    public final ixb d;
    public final cd9 e;
    public final gui f;
    public final gw0 g;
    public final String h;
    public final boolean i;
    public final ef8 j;
    public final n5g k;
    public final oyc l;
    public List m;
    public final LinkedHashMap n;
    public p4g o;
    public final LinkedHashMap p;

    public x75(wv0 wv0Var, w55 w55Var, k65 k65Var, ixb ixbVar, cd9 cd9Var, gui guiVar, gw0 gw0Var, zj zjVar) {
        vgl vglVar = k65Var.a;
        this.b = wv0Var;
        this.c = k65Var;
        this.d = ixbVar;
        this.e = cd9Var;
        this.f = guiVar;
        this.g = gw0Var;
        String str = w55Var.a;
        this.h = str;
        byte b = 0;
        byte b2 = 1;
        boolean z = str == null;
        this.i = z;
        this.j = new ef8("FavouritesVM");
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        g75 g75Var = g75.q;
        boolean z2 = z;
        n5g n5gVarA = o5g.a(new h75(vdbVar, ayc.W(g75Var), g75Var, e75.q, d75.q, true, false, null, null, 0, 0, z2, false, null, false, null, false, false, true, false, false, false, false, false, false, ""));
        this.k = n5gVarA;
        this.l = rn3.s(n5gVarA);
        this.m = mp4.q;
        this.n = new LinkedHashMap();
        this.p = new LinkedHashMap();
        ja3 ja3Var = null;
        if (z2) {
            c83 c83VarI = k65Var.i();
            c83 c83VarK = k65Var.k();
            m45 m45Var = (m45) vglVar.t;
            ual.Q(new kh5(bv3.o(c83VarI, c83VarK, jn4.D(m45Var.a, new String[]{"favourite_items"}, new i45(m45Var, ja3Var, b2)), bv3.p(k65Var.j(), k65Var.h(), jn4.D(((m45) vglVar.t).a, new String[]{"favourite_items", "people"}, new mu4(ja3Var, (byte) 8)), u75.z), new v75(5, ja3Var, b)), new w75(this, null), (byte) 2), e9e.r(this));
            ual.Q(new kh5(new ba1(di5.b(new ba0(wv0Var, (byte) 7), new yq(ja3Var, (Object) this, (byte) 3)), (byte) 16), new t75(this, ja3Var, b2), (byte) 2), e9e.r(this));
        } else {
            i();
        }
        ual.Q(new kh5(zjVar.b, new q75(this, ja3Var, (byte) 3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new ba0(wv0Var, (byte) 7), new t75(this, ja3Var, b), (byte) 2), e9e.r(this));
    }

    public static f75 n(esa esaVar) {
        List list = esaVar.a;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            arrayList.add(q((rvb) obj, i2));
            i = i2;
        }
        return new f75(22, ayc.k0(arrayList), esaVar.b != null);
    }

    public static String p(g75 g75Var) {
        int iOrdinal = g75Var.ordinal();
        if (iOrdinal == 0) {
            return "all";
        }
        if (iOrdinal == 1) {
            return "movies";
        }
        if (iOrdinal == 2) {
            return "shows";
        }
        if (iOrdinal == 3) {
            return "seasons";
        }
        if (iOrdinal == 4) {
            return "episodes";
        }
        if (iOrdinal == 5) {
            return "people";
        }
        qp3.c();
        return null;
    }

    public static w35 q(rvb rvbVar, int i) {
        return new w35(rvbVar.a, rvbVar.i, rvbVar.l ? wh9.u : wh9.t, rvbVar.b, rvbVar.c, rvbVar.d, rvbVar.e, rvbVar.h, rvbVar.g, rvbVar.f, "", null, i, null, rvbVar.o, null, null, null, false, false, false, null, null, 8364032);
    }

    public static h75 s(h75 h75Var, g75 g75Var, gt5 gt5Var) {
        tdb tdbVar = h75Var.a;
        f75 f75Var = (f75) tdbVar.get(g75Var);
        if (f75Var == null) {
            f75Var = new f75(31, null, false);
        }
        return h75.a(h75Var, tdbVar.i(g75Var, gt5Var.j(f75Var)), null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108862);
    }

    public final void e(Exception exc) {
        n5g n5gVar;
        Object value;
        h75 h75Var;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
            h75Var = (h75) value;
        } while (!n5gVar.i(value, ((l2) h75Var.a).isEmpty() ? h75.a(h75Var, null, null, null, null, null, false, false, gk7.L(exc), null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108639) : h75.a(h75Var, null, null, null, null, null, false, false, null, gk7.L(exc), 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108511)));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r12 != r7) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r12 == r7) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.util.ArrayList r10, java.util.List r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x75.f(java.util.ArrayList, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Serializable g(g75 g75Var, h75 h75Var, la3 la3Var) {
        l75 l75Var;
        String str;
        String str2;
        hai haiVar;
        w35 w35Var;
        String str3;
        String strA;
        String str4;
        String strA2;
        if (la3Var instanceof l75) {
            l75Var = (l75) la3Var;
            int i = l75Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l75Var.x = i - Integer.MIN_VALUE;
            } else {
                l75Var = new l75(this, la3Var);
            }
        } else {
            l75Var = new l75(this, la3Var);
        }
        l75 l75Var2 = l75Var;
        Object objG = l75Var2.v;
        int i2 = l75Var2.x;
        if (i2 == 0) {
            d26.N(objG);
            String str5 = this.h;
            str5.getClass();
            String strP = p(g75Var);
            int iOrdinal = h75Var.d.ordinal();
            if (iOrdinal == 0) {
                str = "rank";
            } else if (iOrdinal == 1) {
                str = "added";
            } else if (iOrdinal == 2) {
                str = "title";
            } else if (iOrdinal == 3) {
                str = "percentage";
            } else if (iOrdinal == 4) {
                str = "released";
            } else {
                if (iOrdinal != 5) {
                    qp3.c();
                    return null;
                }
                str = "runtime";
            }
            String str6 = str;
            int iOrdinal2 = h75Var.e.ordinal();
            if (iOrdinal2 == 0) {
                str2 = "asc";
            } else {
                if (iOrdinal2 != 1) {
                    qp3.c();
                    return null;
                }
                str2 = "desc";
            }
            String str7 = str2;
            l75Var2.x = 1;
            objG = this.c.g(str5, strP, str6, str7, l75Var2);
            jc3 jc3Var = jc3.q;
            if (objG == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objG);
        }
        ArrayList arrayList = new ArrayList();
        for (z35 z35Var : (Iterable) objG) {
            String str8 = z35Var.e;
            if (e77.i(str8, "movie")) {
                l1i l1iVar = z35Var.f;
                if (l1iVar != null) {
                    bzh bzhVar = l1iVar.u;
                    yyh yyhVar = l1iVar.c;
                    String strValueOf = String.valueOf(yyhVar.a);
                    Integer num = yyhVar.d;
                    wh9 wh9Var = wh9.t;
                    String str9 = l1iVar.a;
                    Integer num2 = l1iVar.b;
                    if (bzhVar != null) {
                        String strB = bzhVar.b();
                        strA2 = bzhVar.a();
                        str4 = strB;
                    } else {
                        str4 = null;
                        strA2 = null;
                    }
                    w35Var = new w35(strValueOf, num, wh9Var, str9, num2, str4, strA2, l1iVar.k, l1iVar.f, l1iVar.e, z35Var.c, z35Var.d, z35Var.a, null, l1iVar.w, null, null, null, false, false, false, null, null, 8364032);
                } else {
                    w35Var = null;
                }
            } else if (!e77.i(str8, "show") || (haiVar = z35Var.g) == null) {
                w35Var = null;
            } else {
                bzh bzhVar2 = haiVar.u;
                yyh yyhVar2 = haiVar.c;
                String strValueOf2 = String.valueOf(yyhVar2.a);
                Integer num3 = yyhVar2.d;
                wh9 wh9Var2 = wh9.u;
                String str10 = haiVar.a;
                Integer num4 = haiVar.b;
                if (bzhVar2 != null) {
                    String strB2 = bzhVar2.b();
                    strA = bzhVar2.a();
                    str3 = strB2;
                } else {
                    str3 = null;
                    strA = null;
                }
                w35Var = new w35(strValueOf2, num3, wh9Var2, str10, num4, str3, strA, haiVar.k, haiVar.f, haiVar.e, z35Var.c, z35Var.d, z35Var.a, null, haiVar.w, null, null, null, false, false, false, null, null, 8364032);
            }
            if (w35Var != null) {
                arrayList.add(w35Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r9 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r9 == r6) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return r6;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0073 -> B:25:0x0076). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.g75 r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.o75
            if (r0 == 0) goto L13
            r0 = r9
            o75 r0 = (defpackage.o75) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            o75 r0 = new o75
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 0
            java.lang.String r3 = r7.h
            ixb r7 = r7.d
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r5) goto L37
            if (r1 != r4) goto L31
            g75 r8 = r0.v
            defpackage.d26.N(r9)
            goto L76
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L37:
            g75 r8 = r0.v
            defpackage.d26.N(r9)
            goto L55
        L3d:
            defpackage.d26.N(r9)
            r3.getClass()
            java.lang.String r9 = p(r8)
            r0.v = r8
            r0.y = r5
            xyb r1 = r7.f()
            java.lang.Object r9 = r1.l(r3, r9, r2, r0)
            if (r9 == r6) goto L75
        L55:
            esa r9 = (defpackage.esa) r9
        L57:
            java.util.List r1 = r9.a
            java.lang.String r2 = r9.b
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L79
            if (r2 == 0) goto L79
            java.lang.String r9 = p(r8)
            r0.v = r8
            r0.y = r4
            xyb r1 = r7.f()
            java.lang.Object r9 = r1.l(r3, r9, r2, r0)
            if (r9 != r6) goto L76
        L75:
            return r6
        L76:
            esa r9 = (defpackage.esa) r9
            goto L57
        L79:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x75.h(g75, la3):java.lang.Object");
    }

    public final void i() {
        p4g p4gVar = this.o;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        LinkedHashMap linkedHashMap = this.n;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((u97) it.next()).l(null);
        }
        linkedHashMap.clear();
        this.p.clear();
        this.o = i53.A(e9e.r(this), null, null, new k62(this, ja3Var, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object j(la3 la3Var) {
        p75 p75Var;
        Object value;
        g75 g75Var;
        Object value2;
        h75 h75Var;
        tdb tdbVarL0;
        v2 v2VarK0;
        g75 g75Var2;
        if (la3Var instanceof p75) {
            p75Var = (p75) la3Var;
            int i = p75Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                p75Var.x = i - Integer.MIN_VALUE;
            } else {
                p75Var = new p75(this, la3Var);
            }
        } else {
            p75Var = new p75(this, la3Var);
        }
        Object objQ = p75Var.v;
        int i2 = p75Var.x;
        n5g n5gVar = this.k;
        woi woiVar = woi.a;
        try {
            if (i2 == 0) {
                d26.N(objQ);
                r75 r75Var = new r75(this, null);
                p75Var.x = 1;
                objQ = bv3.q(p75Var, r75Var);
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
            Map map = (Map) objQ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                g75Var = g75.q;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                g75 g75Var3 = (g75) entry.getKey();
                esa esaVar = (esa) entry.getValue();
                if (g75Var3 == g75Var || !esaVar.a.isEmpty()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = this.p;
            linkedHashMap2.clear();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                g75 g75Var4 = (g75) entry2.getKey();
                String str = ((esa) entry2.getValue()).b;
                if (str != null) {
                    linkedHashMap2.put(g75Var4, str);
                }
            }
            do {
                value2 = n5gVar.getValue();
                h75Var = (h75) value2;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    linkedHashMap3.put(entry3.getKey(), n((esa) entry3.getValue()));
                }
                tdbVarL0 = ayc.l0(linkedHashMap3);
                v2VarK0 = ayc.k0(linkedHashMap.keySet());
                g75Var2 = h75Var.c;
                if (!linkedHashMap.containsKey(g75Var2)) {
                    g75Var2 = null;
                }
            } while (!n5gVar.i(value2, h75.a(h75Var, tdbVarL0, v2VarK0, g75Var2 == null ? g75Var : g75Var2, null, null, false, false, null, null, ((esa) jk8.R(g75Var, linkedHashMap)).a.size(), 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 54525208)));
        } catch (dyb unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, h75.a((h75) value, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, true, false, null, 62914335)));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.j.a, bjb.p("loadRemoteFavourites failed for ", this.h), e2);
            e(e2);
            return woiVar;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(la3 la3Var) {
        s75 s75Var;
        Object value;
        h75 h75VarA;
        if (la3Var instanceof s75) {
            s75Var = (s75) la3Var;
            int i = s75Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s75Var.x = i - Integer.MIN_VALUE;
            } else {
                s75Var = new s75(this, la3Var);
            }
        } else {
            s75Var = new s75(this, la3Var);
        }
        Object objG = s75Var.v;
        int i2 = s75Var.x;
        g75 g75Var = g75.q;
        woi woiVar = woi.a;
        n5g n5gVar = this.k;
        try {
            if (i2 == 0) {
                d26.N(objG);
                h75 h75Var = (h75) n5gVar.getValue();
                s75Var.x = 1;
                objG = g(g75Var, h75Var, s75Var);
                Object obj = jc3.q;
                if (objG == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objG);
            }
            List list = (List) objG;
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(g75Var);
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((w35) it.next()).c == wh9.t) {
                        pw7VarW.add(g75.t);
                        break;
                    }
                }
            }
            if (list == null || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((w35) it2.next()).c == wh9.u) {
                        pw7VarW.add(g75.u);
                        break;
                    }
                }
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            do {
                value = n5gVar.getValue();
                h75 h75Var2 = (h75) value;
                tdb tdbVarX = ayc.X(new k3b(g75Var, new f75(30, ayc.k0(list), false)));
                v2 v2VarK0 = ayc.k0(pw7VarN);
                g75 g75Var2 = h75Var2.c;
                if (!pw7VarN.contains(g75Var2)) {
                    g75Var2 = null;
                }
                if (g75Var2 == null) {
                    g75Var2 = g75Var;
                }
                h75VarA = h75.a(h75Var2, tdbVarX, v2VarK0, g75Var2, null, null, false, false, null, null, list.size(), 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108120);
            } while (!n5gVar.i(value, h75VarA));
            m(h75VarA.c);
            return woiVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.j.a, bjb.p("loadRemoteFavourites failed for ", this.h), e2);
            e(e2);
            return woiVar;
        }
    }

    public final void l(g75 g75Var) {
        Object value;
        n5g n5gVar = this.k;
        if (((h75) n5gVar.getValue()).h != null || ((h75) n5gVar.getValue()).f) {
            return;
        }
        LinkedHashMap linkedHashMap = this.n;
        u97 u97Var = (u97) linkedHashMap.get(g75Var);
        ja3 ja3Var = null;
        if (u97Var != null) {
            u97Var.l(null);
        }
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, s((h75) value, g75Var, new fw4((byte) 8))));
        linkedHashMap.put(g75Var, i53.A(e9e.r(this), null, null, new cr((byte) 10, ja3Var, this, g75Var), 3));
    }

    public final void m(g75 g75Var) {
        if (this.i) {
            return;
        }
        f75 f75Var = (f75) ((h75) this.k.getValue()).a.get(g75Var);
        yd9 yd9Var = null;
        if ((f75Var != null ? f75Var.a : null) == null) {
            if (f75Var != null) {
                if (f75Var.b) {
                    return;
                } else {
                    yd9Var = f75Var.c;
                }
            }
            if (yd9Var == null) {
                l(g75Var);
            }
        }
    }

    public final void o() {
        Object value;
        vdb vdbVar;
        Object value2;
        boolean z = this.i;
        n5g n5gVar = this.k;
        if (z) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, r((h75) value2)));
            return;
        }
        if (((h75) n5gVar.getValue()).x) {
            return;
        }
        LinkedHashMap linkedHashMap = this.n;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((u97) it.next()).l(null);
        }
        linkedHashMap.clear();
        do {
            value = n5gVar.getValue();
            vdbVar = vdb.v;
            vdbVar.getClass();
        } while (!n5gVar.i(value, h75.a((h75) value, vdbVar, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108862)));
        l(((h75) n5gVar.getValue()).c);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final h75 r(h75 h75Var) {
        int i;
        int i2;
        List listN1;
        ArrayList arrayList;
        boolean zContains;
        if (!this.i) {
            return h75Var;
        }
        List list = this.m;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((w35) it.next()).c);
        }
        ws4 ws4Var = g75.w;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (true) {
            h75 h75Var2 = null;
            int i3 = 5;
            int i4 = 4;
            byte b = 1;
            if (!g2Var.hasNext()) {
                int iQ = kk8.Q(rl2.t0(arrayListU, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                int size = arrayListU.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayListU.get(i5);
                    i5++;
                    h75 h75Var3 = h75Var2;
                    List list2 = this.m;
                    int iOrdinal = ((g75) obj).ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            arrayList = new ArrayList();
                            for (Object obj2 : list2) {
                                if (((w35) obj2).c == wh9.t) {
                                    arrayList.add(obj2);
                                }
                            }
                        } else if (iOrdinal == 2) {
                            arrayList = new ArrayList();
                            for (Object obj3 : list2) {
                                if (((w35) obj3).c == wh9.u) {
                                    arrayList.add(obj3);
                                }
                            }
                        } else if (iOrdinal == 3) {
                            arrayList = new ArrayList();
                            for (Object obj4 : list2) {
                                if (((w35) obj4).c == wh9.v) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else if (iOrdinal == i4) {
                            arrayList = new ArrayList();
                            for (Object obj5 : list2) {
                                if (((w35) obj5).c == wh9.w) {
                                    arrayList.add(obj5);
                                }
                            }
                        } else {
                            if (iOrdinal != i3) {
                                qp3.c();
                                return h75Var3;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj6 : list2) {
                                if (((w35) obj6).c == wh9.z) {
                                    arrayList2.add(obj6);
                                }
                            }
                            list2 = arrayList2;
                        }
                        list2 = arrayList;
                    }
                    boolean z = h75Var.e == d75.q;
                    int iOrdinal2 = h75Var.d.ordinal();
                    if (iOrdinal2 != 0) {
                        i2 = 4;
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                listN1 = z ? ql2.n1(list2, new m75(h75Var, (byte) 0)) : ql2.n1(list2, new m75(h75Var, b));
                            } else if (iOrdinal2 != 3) {
                                if (iOrdinal2 != 4) {
                                    if (iOrdinal2 != 5) {
                                        qp3.c();
                                        return h75Var3;
                                    }
                                    listN1 = z ? ql2.n1(list2, new n75((byte) 2)) : ql2.n1(list2, new n75((byte) 6));
                                } else if (z) {
                                    listN1 = ql2.n1(list2, new n75((byte) 0));
                                } else {
                                    i2 = 4;
                                    listN1 = ql2.n1(list2, new n75((byte) 4));
                                }
                                i = 5;
                                i2 = 4;
                            } else {
                                listN1 = z ? ql2.n1(list2, new pk5((byte) 29)) : ql2.n1(list2, new n75((byte) 3));
                            }
                            i = 5;
                        } else if (z) {
                            listN1 = ql2.n1(list2, new n75((byte) 1));
                            i = 5;
                        } else {
                            i = 5;
                            listN1 = ql2.n1(list2, new n75((byte) 5));
                        }
                    } else {
                        i = 5;
                        i2 = 4;
                        s7 s7Var = lyb.T;
                        if (z) {
                            listN1 = ql2.n1(list2, s7Var);
                        } else {
                            Comparator comparatorReversed = s7Var.reversed();
                            comparatorReversed.getClass();
                            listN1 = ql2.n1(list2, comparatorReversed);
                        }
                    }
                    linkedHashMap.put(obj, new f75(30, ayc.k0(listN1), false));
                    i3 = i;
                    i4 = i2;
                    h75Var2 = h75Var3;
                }
                h75 h75Var4 = h75Var2;
                tdb tdbVarL0 = ayc.l0(linkedHashMap);
                v2 v2VarK0 = ayc.k0(arrayListU);
                g75 g75Var = h75Var.c;
                Object obj7 = arrayListU.contains(g75Var) ? g75Var : h75Var4;
                if (obj7 == null) {
                    obj7 = g75.q;
                }
                return h75.a(h75Var, tdbVarL0, v2VarK0, obj7, null, null, false, false, null, null, this.m.size(), 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108312);
            }
            Object next = g2Var.next();
            int iOrdinal3 = ((g75) next).ordinal();
            if (iOrdinal3 == 0) {
                zContains = true;
            } else if (iOrdinal3 == 1) {
                zContains = hashSet.contains(wh9.t);
            } else if (iOrdinal3 == 2) {
                zContains = hashSet.contains(wh9.u);
            } else if (iOrdinal3 != 3) {
                if (iOrdinal3 != 4) {
                    if (iOrdinal3 != 5) {
                        qp3.c();
                        return null;
                    }
                    if (h75Var.v && hashSet.contains(wh9.z)) {
                        zContains = true;
                    } else {
                        zContains = false;
                    }
                } else if (h75Var.u && hashSet.contains(wh9.w)) {
                    zContains = true;
                } else {
                    zContains = false;
                }
            } else if (h75Var.t && hashSet.contains(wh9.v)) {
                zContains = true;
            } else {
                zContains = false;
            }
            if (zContains) {
                arrayListU.add(next);
            }
        }
    }
}
