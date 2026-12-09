package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class wgj implements w73 {
    public final gw0 a;
    public final rcj b;
    public final zmh c;
    public final hhi d;
    public final b4k e;
    public final yy0 f;
    public final ate g;
    public final mv9 h;
    public final ne4 i;
    public final nd3 j;
    public final ld8 k;
    public final rji l;
    public final rji m;
    public final rji n;
    public final rji o;
    public final rji p;
    public final rji q;
    public final rji r;
    public final LinkedHashMap s;
    public final v4a t;

    public wgj(gw0 gw0Var, rcj rcjVar, zmh zmhVar, hhi hhiVar, b4k b4kVar, yy0 yy0Var, ate ateVar, mv9 mv9Var, ne4 ne4Var, nd3 nd3Var, ld8 ld8Var) {
        gw0Var.getClass();
        rcjVar.getClass();
        zmhVar.getClass();
        hhiVar.getClass();
        b4kVar.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        ne4Var.getClass();
        nd3Var.getClass();
        ld8Var.getClass();
        this.a = gw0Var;
        this.b = rcjVar;
        this.c = zmhVar;
        this.d = hhiVar;
        this.e = b4kVar;
        this.f = yy0Var;
        this.g = ateVar;
        this.h = mv9Var;
        this.i = ne4Var;
        this.j = nd3Var;
        this.k = ld8Var;
        new ef8("WetrakrContentSource");
        this.l = new rji(300000L);
        this.m = new rji(300000L);
        this.n = new rji(300000L);
        this.o = new rji(300000L);
        this.p = new rji(300000L);
        this.q = new rji(300000L);
        this.r = new rji(1, 86400000L);
        this.s = new LinkedHashMap();
        this.t = new v4a();
        ov0 ov0Var = wv0.Companion;
    }

    public static String W(wh9 wh9Var) {
        int iOrdinal = wh9Var.ordinal();
        if (iOrdinal == 0) {
            return "movies";
        }
        if (iOrdinal != 1) {
            return null;
        }
        return "shows";
    }

    public static bo6 X() {
        return new bo6(hi2.c(404));
    }

    public static Object Y(pbd pbdVar, String str) {
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        w46.i(str, " returned an empty body", "WeTrakr ");
        return null;
    }

    public static String f0(wh9 wh9Var) {
        return wh9Var == wh9.t ? "movie" : "show";
    }

    @Override // defpackage.w73
    public final Object A(la3 la3Var, wh9 wh9Var, Integer num, String str) {
        return a0("credits", new gp9(this, wh9Var, str, null), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object C(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        fgj fgjVar;
        if (la3Var instanceof fgj) {
            fgjVar = (fgj) la3Var;
            int i = fgjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fgjVar.x = i - Integer.MIN_VALUE;
            } else {
                fgjVar = new fgj(this, la3Var);
            }
        } else {
            fgjVar = new fgj(this, la3Var);
        }
        Object objA0 = fgjVar.v;
        int i2 = fgjVar.x;
        if (i2 == 0) {
            d26.N(objA0);
            gt5 mfjVar = new mfj(this, wh9Var, str, null, (byte) 1);
            fgjVar.x = 1;
            objA0 = a0("relatedMedia", mfjVar, fgjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA0);
        }
        List list = (List) objA0;
        return list == null ? mp4.q : list;
    }

    @Override // defpackage.w73
    public final Object D(na4 na4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        wv0 wv0Var = wv0.x;
        this.a.getClass();
        if (!gw0.d(wv0Var, na4Var)) {
            return new o73(mp4.q, null);
        }
        Set set = thj.a;
        gu3 gu3Var = gu3.a;
        return T("movie", thj.d(na4Var, i, ga4Var, gu3.N()), z, (ojg) ja3Var);
    }

    @Override // defpackage.w73
    public final Object F(int i, la3 la3Var) {
        return a0("resolvePerson", new wfj(this, i, null, (byte) 1), la3Var);
    }

    @Override // defpackage.w73
    public final Object G(String str, Integer num, ja3 ja3Var) {
        return a0("nextEpisode", new bgj(this, str, (ja3) null), ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Serializable H(String str, x73 x73Var, la3 la3Var) {
        jgj jgjVar;
        if (la3Var instanceof jgj) {
            jgjVar = (jgj) la3Var;
            int i = jgjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jgjVar.y = i - Integer.MIN_VALUE;
            } else {
                jgjVar = new jgj(this, la3Var);
            }
        } else {
            jgjVar = new jgj(this, la3Var);
        }
        jgj jgjVar2 = jgjVar;
        Object objE = jgjVar2.w;
        int i2 = jgjVar2.y;
        if (i2 == 0) {
            d26.N(objE);
            if (x73Var == x73.u || xcg.X0(str)) {
                return mp4.q;
            }
            String str2 = x73Var == x73.q ? "movie" : "show";
            String string = xcg.y1(str).toString();
            jgjVar2.v = this;
            jgjVar2.y = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "search", new rdi(str2, string, (byte) 7), new qcj(bm2Var, (byte) 9), jgjVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = jgjVar2.v;
            d26.N(objE);
        }
        this.getClass();
        Iterable iterable = (Iterable) Y((pbd) objE, "search");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            qh9 qh9VarU = bgd.U((r2k) it.next(), "US");
            if (qh9VarU != null) {
                arrayList.add(qh9VarU);
            }
        }
        return arrayList;
    }

    @Override // defpackage.w73
    public final Object I(String str, ja3 ja3Var) {
        return a0("personFilmography", new bgj(str, this, (ja3) null), ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object J(String str, wh9 wh9Var, ja3 ja3Var) {
        lfj lfjVar;
        if (ja3Var instanceof lfj) {
            lfjVar = (lfj) ja3Var;
            int i = lfjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lfjVar.x = i - Integer.MIN_VALUE;
            } else {
                lfjVar = new lfj(this, (la3) ja3Var);
            }
        } else {
            lfjVar = new lfj(this, (la3) ja3Var);
        }
        Object objA0 = lfjVar.v;
        int i2 = lfjVar.x;
        if (i2 == 0) {
            d26.N(objA0);
            gt5 mfjVar = new mfj(this, wh9Var, str, null, (byte) 0);
            lfjVar.x = 1;
            objA0 = a0("allLists", mfjVar, lfjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA0);
        }
        List list = (List) objA0;
        return list == null ? mp4.q : list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object L(zs6 zs6Var, String str, boolean z, la3 la3Var) {
        ggj ggjVar;
        if (la3Var instanceof ggj) {
            ggjVar = (ggj) la3Var;
            int i = ggjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ggjVar.x = i - Integer.MIN_VALUE;
            } else {
                ggjVar = new ggj(this, la3Var);
            }
        } else {
            ggjVar = new ggj(this, la3Var);
        }
        Object objS = ggjVar.v;
        int i2 = ggjVar.x;
        if (i2 == 0) {
            d26.N(objS);
            String strN = dq4.n(zs6Var);
            if (strN != null) {
                String strF0 = f0(z ? wh9.t : wh9.u);
                ggjVar.x = 1;
                objS = S(strN, str, strF0, ggjVar);
                Object obj = jc3.q;
                if (objS == obj) {
                    return obj;
                }
            }
            return dmh.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objS);
        Long l = (Long) objS;
        if (l != null) {
            return new cmh(String.valueOf(l.longValue()));
        }
        return dmh.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object M(cte cteVar, la3 la3Var) {
        xfj xfjVar;
        if (la3Var instanceof xfj) {
            xfjVar = (xfj) la3Var;
            int i = xfjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xfjVar.x = i - Integer.MIN_VALUE;
            } else {
                xfjVar = new xfj(this, la3Var);
            }
        } else {
            xfjVar = new xfj(this, la3Var);
        }
        Object objA0 = xfjVar.v;
        int i2 = xfjVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objA0);
            gt5 yfjVar = new yfj(this, cteVar, ja3Var, (byte) 0);
            xfjVar.x = 1;
            objA0 = a0("indexSeasons", yfjVar, xfjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA0);
        }
        return Boolean.valueOf(e77.i(objA0, Boolean.TRUE));
    }

    @Override // defpackage.w73
    public final Object N(nv9 nv9Var, g0a g0aVar) {
        Object objF = ((etj) this.i.getValue()).f(nv9Var, xuh.B(this.d, nv9Var.k()), g0aVar);
        return objF == jc3.q ? objF : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object O(cte cteVar, la3 la3Var) {
        ogj ogjVar;
        if (la3Var instanceof ogj) {
            ogjVar = (ogj) la3Var;
            int i = ogjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ogjVar.y = i - Integer.MIN_VALUE;
            } else {
                ogjVar = new ogj(this, la3Var);
            }
        } else {
            ogjVar = new ogj(this, la3Var);
        }
        Object objA0 = ogjVar.w;
        int i2 = ogjVar.y;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objA0);
            gt5 yfjVar = new yfj(this, cteVar, ja3Var, b);
            ogjVar.v = cteVar;
            ogjVar.y = 1;
            objA0 = a0("episodeRatings", yfjVar, ogjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cteVar = ogjVar.v;
            d26.N(objA0);
        }
        Map map = (Map) objA0;
        if (map == null) {
            return cteVar.n();
        }
        List<d0e> listN = cteVar.n();
        ArrayList arrayList = new ArrayList(rl2.t0(listN, 10));
        for (d0e d0eVar : listN) {
            List listE = (List) bjb.g(d0eVar.h(), map);
            if (listE == null) {
                listE = d0eVar.e();
            }
            arrayList.add(d0e.a(d0eVar, null, null, listE, 1983));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0060 -> B:21:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object Q(defpackage.la3 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.kfj
            if (r0 == 0) goto L13
            r0 = r10
            kfj r0 = (defpackage.kfj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            kfj r0 = new kfj
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.x
            int r1 = r0.z
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L2a
            int r1 = r0.w
            java.util.ArrayList r3 = r0.v
            defpackage.d26.N(r10)
            r8 = r0
            goto L62
        L2a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L31:
            java.util.ArrayList r10 = defpackage.tb2.v(r10)
            r8 = r0
            r1 = r2
        L37:
            r0 = 11
            if (r1 >= r0) goto L7d
            r8.v = r10
            r8.w = r1
            r8.z = r2
            rcj r0 = r9.b
            bm2 r3 = r0.a
            qo6 r4 = defpackage.qo6.b
            r0f r6 = new r0f
            r0 = 15
            r6.<init>(r1, r0)
            xdi r7 = new xdi
            r0 = 22
            r7.<init>(r3, r0)
            java.lang.String r5 = "genres"
            java.lang.Object r0 = r3.e(r4, r5, r6, r7, r8)
            jc3 r3 = defpackage.jc3.q
            if (r0 != r3) goto L60
            return r3
        L60:
            r3 = r10
            r10 = r0
        L62:
            pbd r10 = (defpackage.pbd) r10
            java.lang.String r0 = "genres"
            java.lang.Object r0 = Y(r10, r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            defpackage.vl2.x0(r3, r0)
            b3b r10 = defpackage.ayc.z(r10)
            boolean r10 = r10.b()
            if (r10 == 0) goto L7c
            int r1 = r1 + r2
            r10 = r3
            goto L37
        L7c:
            return r3
        L7d:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wgj.Q(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object R(long j, la3 la3Var, String str) {
        nfj nfjVar;
        String strA;
        if (la3Var instanceof nfj) {
            nfjVar = (nfj) la3Var;
            int i = nfjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nfjVar.x = i - Integer.MIN_VALUE;
            } else {
                nfjVar = new nfj(this, la3Var);
            }
        } else {
            nfjVar = new nfj(this, la3Var);
        }
        nfj nfjVar2 = nfjVar;
        Object objE = nfjVar2.v;
        int i2 = nfjVar2.x;
        if (i2 == 0) {
            d26.N(objE);
            nfjVar2.x = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, str + "/" + j + "/comments", new ryi((byte) 11), new xdi(bm2Var, (byte) 19), nfjVar2);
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
        if (!((pbd) objE).a()) {
            objE = null;
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar == null || (strA = pbdVar.c.a("X-Pagination-Item-Count")) == null) {
            return null;
        }
        return edg.G0(10, strA);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x0102  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c3, code lost:
    
        if (r2.c(r0) == r8) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(java.lang.String r10, java.lang.String r11, java.lang.String r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wgj.S(java.lang.String, java.lang.String, java.lang.String, la3):java.lang.Object");
    }

    public final Object T(String str, shj shjVar, boolean z, ojg ojgVar) {
        Map mapSingletonMap;
        Map mapSingletonMap2;
        Map mapB = shjVar.b();
        String strA = shjVar.a();
        if (mapB.isEmpty()) {
            mapSingletonMap = Collections.singletonMap("feed", strA);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(mapB);
            linkedHashMap.put("feed", strA);
            mapSingletonMap = linkedHashMap;
        }
        if (mapSingletonMap.isEmpty()) {
            mapSingletonMap2 = Collections.singletonMap("type", str);
            mapSingletonMap2.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapSingletonMap);
            linkedHashMap2.put("type", str);
            mapSingletonMap2 = linkedHashMap2;
        }
        return this.q.b(mapSingletonMap2, z, new hr(this, shjVar, str, null, (byte) 17), ojgVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0071 -> B:20:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object U(long r10, defpackage.la3 r12, java.lang.String r13) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.ufj
            if (r0 == 0) goto L13
            r0 = r12
            ufj r0 = (defpackage.ufj) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            ufj r0 = new ufj
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.z
            int r1 = r0.B
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L32
            int r10 = r0.y
            long r3 = r0.v
            java.util.ArrayList r11 = r0.x
            java.lang.String r13 = r0.w
            defpackage.d26.N(r12)
            r1 = r12
            r8 = r0
            r0 = r13
            r13 = r11
            r11 = r3
            goto L74
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L39:
            java.util.ArrayList r12 = defpackage.tb2.v(r12)
            r8 = r0
            r0 = r13
            r13 = r12
            r11 = r10
            r10 = r2
        L42:
            r1 = 4
            if (r10 >= r1) goto L8d
            r8.w = r0
            r8.x = r13
            r8.v = r11
            r8.y = r10
            r8.B = r2
            rcj r1 = r9.b
            bm2 r3 = r1.a
            qo6 r4 = defpackage.qo6.b
            java.lang.String r1 = "people/"
            java.lang.String r5 = "/"
            java.lang.String r5 = defpackage.b3.l(r11, r1, r5, r0)
            r0f r6 = new r0f
            r1 = 14
            r6.<init>(r10, r1)
            xdi r7 = new xdi
            r1 = 28
            r7.<init>(r3, r1)
            java.lang.Object r1 = r3.e(r4, r5, r6, r7, r8)
            jc3 r3 = defpackage.jc3.q
            if (r1 != r3) goto L74
            return r3
        L74:
            pbd r1 = (defpackage.pbd) r1
            java.lang.String r3 = "filmography"
            java.lang.Object r3 = Y(r1, r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            defpackage.vl2.x0(r13, r3)
            b3b r1 = defpackage.ayc.z(r1)
            boolean r1 = r1.b()
            if (r1 == 0) goto L8d
            int r10 = r10 + r2
            goto L42
        L8d:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wgj.U(long, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object V(teb tebVar, la3 la3Var) {
        vfj vfjVar;
        Integer numG0;
        String strC;
        if (la3Var instanceof vfj) {
            vfjVar = (vfj) la3Var;
            int i = vfjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                vfjVar.y = i - Integer.MIN_VALUE;
            } else {
                vfjVar = new vfj(this, la3Var);
            }
        } else {
            vfjVar = new vfj(this, la3Var);
        }
        Object objB = vfjVar.w;
        int i2 = vfjVar.y;
        Object[] objArr = 0;
        try {
            if (i2 == 0) {
                d26.N(objB);
                hhi hhiVar = this.d;
                if (!hhiVar.i()) {
                    return tebVar;
                }
                String str = (String) tebVar.d().get(zs6.v);
                if (str != null && (numG0 = edg.G0(10, str)) != null) {
                    int iIntValue = numG0.intValue();
                    rji rjiVar = this.o;
                    String str2 = iIntValue + hhiVar.k();
                    wfj wfjVar = new wfj(this, iIntValue, objArr == true ? 1 : 0, (byte) 0);
                    vfjVar.v = tebVar;
                    vfjVar.y = 1;
                    objB = rjiVar.b(str2, false, wfjVar, vfjVar);
                    jc3 jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                }
                return tebVar;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tebVar = vfjVar.v;
            d26.N(objB);
            thb thbVar = (thb) objB;
            String strB = thbVar.b();
            if (strB == null) {
                strB = tebVar.e();
            } else {
                if (xcg.X0(strB)) {
                    strB = null;
                }
                if (strB == null) {
                    strB = tebVar.e();
                }
            }
            String strA = thbVar.a();
            if (strA == null) {
                strA = tebVar.b();
            } else {
                if (xcg.X0(strA)) {
                    strA = null;
                }
                if (strA == null) {
                    strA = tebVar.b();
                }
            }
            String strC2 = thbVar.c();
            if (strC2 == null) {
                strC = tebVar.c();
            } else {
                strC = xcg.X0(strC2) ? null : strC2;
                if (strC == null) {
                    strC = tebVar.c();
                }
            }
            return teb.a(tebVar, strB, strA, strC);
        } catch (ifj unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(la3 la3Var, wh9 wh9Var, String str, String str2) {
        hgj hgjVar;
        long jLongValue;
        bgd bgdVar;
        r2k r2kVar;
        Object objW;
        r2k r2kVar2;
        if (la3Var instanceof hgj) {
            hgjVar = (hgj) la3Var;
            int i = hgjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                hgjVar.B = i - Integer.MIN_VALUE;
            } else {
                hgjVar = new hgj(this, la3Var);
            }
        } else {
            hgjVar = new hgj(this, la3Var);
        }
        Object objS = hgjVar.z;
        int i2 = hgjVar.B;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objS);
            String strF0 = f0(wh9Var);
            hgjVar.v = wh9Var;
            hgjVar.B = 1;
            objS = S(str, str2, strF0, hgjVar);
            if (objS != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            wh9Var = hgjVar.v;
            d26.N(objS);
        } else {
            if (i2 == 2) {
                long j = hgjVar.y;
                bgd bgdVar2 = hgjVar.w;
                d26.N(objS);
                bgdVar = bgdVar2;
                jLongValue = j;
                r2kVar = (r2k) objS;
                hgjVar.v = null;
                hgjVar.w = bgdVar;
                hgjVar.x = r2kVar;
                hgjVar.y = jLongValue;
                hgjVar.B = 3;
                objW = v76.W(this.k, this.j, hgjVar);
                if (objW != obj) {
                    objS = objW;
                    r2kVar2 = r2kVar;
                }
                return obj;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r2kVar2 = hgjVar.x;
            bgdVar = hgjVar.w;
            d26.N(objS);
        }
        bgdVar.getClass();
        return bgd.U(r2kVar2, (String) objS);
        Long l = (Long) objS;
        if (l == null) {
            return null;
        }
        jLongValue = l.longValue();
        bgd bgdVar3 = bgd.P;
        String strValueOf = String.valueOf(jLongValue);
        hgjVar.v = null;
        hgjVar.w = bgdVar3;
        hgjVar.y = jLongValue;
        hgjVar.B = 2;
        Object objC0 = c0(hgjVar, wh9Var, strValueOf);
        if (objC0 != obj) {
            bgdVar = bgdVar3;
            objS = objC0;
            r2kVar = (r2k) objS;
            hgjVar.v = null;
            hgjVar.w = bgdVar;
            hgjVar.x = r2kVar;
            hgjVar.y = jLongValue;
            hgjVar.B = 3;
            objW = v76.W(this.k, this.j, hgjVar);
            if (objW != obj) {
                objS = objW;
                r2kVar2 = r2kVar;
                bgdVar.getClass();
                return bgd.U(r2kVar2, (String) objS);
            }
        }
        return obj;
    }

    @Override // defpackage.w73
    public final Object a(la3 la3Var, String str, boolean z) {
        String strD0 = d0();
        if (strD0 == null) {
            strD0 = "";
        }
        return this.n.b(bjb.D(str, strD0), false, new agj(this, str, null, (byte) 1), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a0(String str, gt5 gt5Var, ja3 ja3Var) {
        igj igjVar;
        if (ja3Var instanceof igj) {
            igjVar = (igj) ja3Var;
            int i = igjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                igjVar.x = i - Integer.MIN_VALUE;
            } else {
                igjVar = new igj(this, ja3Var);
            }
        } else {
            igjVar = new igj(this, ja3Var);
        }
        Object obj = igjVar.v;
        int i2 = igjVar.x;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            igjVar.x = 1;
            Object objJ = gt5Var.j(igjVar);
            Object obj2 = jc3.q;
            return objJ == obj2 ? obj2 : objJ;
        } catch (bo6 e) {
            e.getMessage();
            return null;
        } catch (IOException e2) {
            e2.getMessage();
            return null;
        } catch (CancellationException e3) {
            throw e3;
        } catch (IllegalStateException e4) {
            e4.getMessage();
            return null;
        } catch (o9e e5) {
            e5.getMessage();
            return null;
        } catch (xvj e6) {
            e6.getMessage();
            return null;
        }
    }

    @Override // defpackage.w73
    public final Object b(zs6 zs6Var, String str, x73 x73Var, la3 la3Var) {
        List listN;
        String strN = dq4.n(zs6Var);
        if (strN == null || xcg.X0(str)) {
            return null;
        }
        int i = x73Var == null ? -1 : jfj.a[x73Var.ordinal()];
        if (i == -1) {
            listN = zs6Var == zs6.w ? bn1.N(wh9.u) : bn1.O(wh9.t, wh9.u);
        } else if (i == 1) {
            listN = bn1.N(wh9.t);
        } else {
            if (i != 2 && i != 3) {
                qp3.c();
                return null;
            }
            listN = bn1.N(wh9.u);
        }
        return a0("searchById(" + zs6Var + ")", new zla(listN, this, strN, str, (ja3) null), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[PHI: r1 r12 r13 r14
      0x00c0: PHI (r1v4 wh9) = (r1v2 wh9), (r1v7 wh9) binds: [B:41:0x00be, B:20:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r12v18 int) = (r12v13 int), (r12v25 int) binds: [B:41:0x00be, B:20:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r13v7 java.lang.Object) = (r13v4 java.lang.Object), (r13v22 java.lang.Object) binds: [B:41:0x00be, B:20:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00c0: PHI (r14v5 java.lang.String) = (r14v2 java.lang.String), (r14v8 java.lang.String) binds: [B:41:0x00be, B:20:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r12 != r9) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
    
        if (r12 != r9) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0123, code lost:
    
        if (r12 == r9) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b0(defpackage.la3 r12, defpackage.wh9 r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wgj.b0(la3, wh9, java.lang.String):java.lang.Object");
    }

    public final Object c0(la3 la3Var, wh9 wh9Var, String str) {
        String strW = W(wh9Var);
        if (strW == null) {
            throw X();
        }
        Long lJ0 = edg.J0(str);
        if (lJ0 == null) {
            throw X();
        }
        long jLongValue = lJ0.longValue();
        return this.l.b(strW + ":" + jLongValue, false, new tgj(this, strW, jLongValue, wh9Var, str, null), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object d(ma4 ma4Var, la4 la4Var, int i, boolean z, ja3 ja3Var) {
        rfj rfjVar;
        if (ja3Var instanceof rfj) {
            rfjVar = (rfj) ja3Var;
            int i2 = rfjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rfjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                rfjVar = new rfj(this, (la3) ja3Var);
            }
        } else {
            rfjVar = new rfj(this, (la3) ja3Var);
        }
        rfj rfjVar2 = rfjVar;
        Object objE = rfjVar2.v;
        int i3 = rfjVar2.x;
        if (i3 == 0) {
            d26.N(objE);
            String str = ma4Var == ma4.u ? "popular" : "trending";
            Map mapS = jk8.S(new k3b("limit", "20"), new k3b("page", String.valueOf(zsk.u(i, 1, 500))));
            rfjVar2.x = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "discover/".concat(str), new yj0(mapS, (byte) 8), new xdi(bm2Var, (byte) 13), rfjVar2);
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
        Iterable iterable = (Iterable) Y(pbdVar, "discover lists");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ka4 ka4VarR = bgd.r((kmj) it.next());
            if (ka4VarR != null) {
                arrayList.add(ka4VarR);
            }
        }
        b3b b3bVarZ = ayc.z(pbdVar);
        int i4 = b3bVarZ.c;
        return new o73(arrayList, b3b.a(b3bVarZ, i4 <= 500 ? i4 : 500));
    }

    public final String d0() {
        hhi hhiVar = this.d;
        String strK = hhiVar.k();
        if (hhiVar.i()) {
            return strK;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object e(String str, wh9 wh9Var, boolean z, la3 la3Var) {
        vgj vgjVar;
        if (la3Var instanceof vgj) {
            vgjVar = (vgj) la3Var;
            int i = vgjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vgjVar.x = i - Integer.MIN_VALUE;
            } else {
                vgjVar = new vgj(this, la3Var);
            }
        } else {
            vgjVar = new vgj(this, la3Var);
        }
        Object objA0 = vgjVar.v;
        int i2 = vgjVar.x;
        if (i2 == 0) {
            d26.N(objA0);
            gt5 sgjVar = new sgj(this, wh9Var, str, (ja3) null);
            vgjVar.x = 1;
            objA0 = a0("videos", sgjVar, vgjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA0);
        }
        List list = (List) objA0;
        return list == null ? mp4.q : list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e0(gt5 gt5Var, la3 la3Var) {
        ugj ugjVar;
        if (la3Var instanceof ugj) {
            ugjVar = (ugj) la3Var;
            int i = ugjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ugjVar.x = i - Integer.MIN_VALUE;
            } else {
                ugjVar = new ugj(this, la3Var);
            }
        } else {
            ugjVar = new ugj(this, la3Var);
        }
        Object objJ = ugjVar.v;
        int i2 = ugjVar.x;
        if (i2 == 0) {
            d26.N(objJ);
            ugjVar.x = 1;
            objJ = gt5Var.j(ugjVar);
            Object obj = jc3.q;
            if (objJ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objJ);
        }
        pbd pbdVar = (pbd) objJ;
        if (pbdVar.a == 404) {
            return null;
        }
        return Y(pbdVar, "TMDB detail");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object f(x73 x73Var, ja3 ja3Var) {
        pfj pfjVar;
        if (ja3Var instanceof pfj) {
            pfjVar = (pfj) ja3Var;
            int i = pfjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pfjVar.x = i - Integer.MIN_VALUE;
            } else {
                pfjVar = new pfj(this, (la3) ja3Var);
            }
        } else {
            pfjVar = new pfj(this, (la3) ja3Var);
        }
        Object objA0 = pfjVar.v;
        int i2 = pfjVar.x;
        ja3 ja3Var2 = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objA0);
            if (x73Var != x73.u) {
                gt5 qfjVar = new qfj(this, ja3Var2, b);
                pfjVar.x = 1;
                objA0 = a0("genres", qfjVar, pfjVar);
                Object obj = jc3.q;
                if (objA0 == obj) {
                    return obj;
                }
            }
            return mp4.q;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objA0);
        List list = (List) objA0;
        if (list != null) {
            return list;
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object g(String str, wh9 wh9Var, ja3 ja3Var) {
        ofj ofjVar;
        if (ja3Var instanceof ofj) {
            ofjVar = (ofj) ja3Var;
            int i = ofjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ofjVar.x = i - Integer.MIN_VALUE;
            } else {
                ofjVar = new ofj(this, (la3) ja3Var);
            }
        } else {
            ofjVar = new ofj(this, (la3) ja3Var);
        }
        Object objA0 = ofjVar.v;
        int i2 = ofjVar.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(objA0);
            ofjVar.x = 1;
            objA0 = a0("stats", new dgj(this, wh9Var, str, ja3Var2, (byte) 2), ofjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA0);
        }
        t0k t0kVar = (t0k) objA0;
        if (t0kVar != null) {
            return bgd.m(t0kVar);
        }
        return null;
    }

    @Override // defpackage.w73
    public final Object h(cte cteVar, pye pyeVar) {
        Object objG = ((etj) this.i.getValue()).g(cteVar, xuh.B(this.d, cteVar.q()), pyeVar);
        return objG == jc3.q ? objG : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object i(String str, ja3 ja3Var) {
        lgj lgjVar;
        if (ja3Var instanceof lgj) {
            lgjVar = (lgj) ja3Var;
            int i = lgjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lgjVar.y = i - Integer.MIN_VALUE;
            } else {
                lgjVar = new lgj(this, (la3) ja3Var);
            }
        } else {
            lgjVar = new lgj(this, (la3) ja3Var);
        }
        lgj lgjVar2 = lgjVar;
        Object objE = lgjVar2.w;
        int i2 = lgjVar2.y;
        if (i2 == 0) {
            d26.N(objE);
            if (xcg.X0(str)) {
                return mp4.q;
            }
            String string = xcg.y1(str).toString();
            lgjVar2.v = this;
            lgjVar2.y = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "search", new i9i(string, (byte) 25), new qcj(bm2Var, (byte) 8), lgjVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = lgjVar2.v;
            d26.N(objE);
        }
        this.getClass();
        Iterable iterable = (Iterable) Y((pbd) objE, "person search");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if9 if9VarK = bgd.K((buj) it.next());
            if (if9VarK != null) {
                arrayList.add(if9VarK);
            }
        }
        return arrayList;
    }

    @Override // defpackage.w73
    public final boolean k(ty1 ty1Var) {
        wv0 wv0Var = wv0.x;
        Set set = gw0.b;
        return this.a.b(wv0Var, ty1Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.w73
    public final Object l(String str, ja3 ja3Var) {
        kgj kgjVar;
        if (ja3Var instanceof kgj) {
            kgjVar = (kgj) ja3Var;
            int i = kgjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                kgjVar.y = i - Integer.MIN_VALUE;
            } else {
                kgjVar = new kgj(this, (la3) ja3Var);
            }
        } else {
            kgjVar = new kgj(this, (la3) ja3Var);
        }
        kgj kgjVar2 = kgjVar;
        Object objE = kgjVar2.w;
        int i2 = kgjVar2.y;
        if (i2 == 0) {
            d26.N(objE);
            if (xcg.X0(str)) {
                return mp4.q;
            }
            String string = xcg.y1(str).toString();
            kgjVar2.v = this;
            kgjVar2.y = 1;
            bm2 bm2Var = this.b.a;
            objE = bm2Var.e(qo6.b, "search", new i9i(string, (byte) 27), new qcj(bm2Var, (byte) 7), kgjVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = kgjVar2.v;
            d26.N(objE);
        }
        this.getClass();
        Iterable iterable = (Iterable) Y((pbd) objE, "list search");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ka4 ka4VarR = bgd.r((kmj) it.next());
            if (ka4VarR != null) {
                arrayList.add(ka4VarR);
            }
        }
        return arrayList;
    }

    @Override // defpackage.w73
    public final Object m(zb4 zb4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        wv0 wv0Var = wv0.x;
        this.a.getClass();
        if (!gw0.e(wv0Var, zb4Var)) {
            return new o73(mp4.q, null);
        }
        Set set = thj.a;
        gu3 gu3Var = gu3.a;
        return T("show", thj.g(zb4Var, i, ga4Var, gu3.N()), z, (ojg) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object o(String str, wh9 wh9Var, ja3 ja3Var) {
        cgj cgjVar;
        if (ja3Var instanceof cgj) {
            cgjVar = (cgj) ja3Var;
            int i = cgjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgjVar.x = i - Integer.MIN_VALUE;
            } else {
                cgjVar = new cgj(this, (la3) ja3Var);
            }
        } else {
            cgjVar = new cgj(this, (la3) ja3Var);
        }
        Object objA0 = cgjVar.v;
        int i2 = cgjVar.x;
        if (i2 == 0) {
            d26.N(objA0);
            gt5 dgjVar = new dgj(wh9Var, this, str, null);
            cgjVar.x = 1;
            objA0 = a0("officialLists", dgjVar, cgjVar);
            Object obj = jc3.q;
            if (objA0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA0);
        }
        List list = (List) objA0;
        return list == null ? mp4.q : list;
    }

    @Override // defpackage.w73
    public final Object p(la3 la3Var, String str, boolean z) {
        String strD0 = d0();
        if (strD0 == null) {
            strD0 = "";
        }
        return this.m.b(bjb.D(str, strD0), false, new agj(this, str, null, (byte) 0), la3Var);
    }

    @Override // defpackage.w73
    public final wv0 q() {
        return wv0.x;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w73
    public final Object r(int i, la3 la3Var, Integer num, String str) {
        ngj ngjVar;
        b4k b4kVar;
        int i2;
        b4k b4kVar2;
        int i3;
        Object objI;
        if (la3Var instanceof ngj) {
            ngjVar = (ngj) la3Var;
            int i4 = ngjVar.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ngjVar.B = i4 - Integer.MIN_VALUE;
            } else {
                ngjVar = new ngj(this, la3Var);
            }
        } else {
            ngjVar = new ngj(this, la3Var);
        }
        Object obj = ngjVar.z;
        int i5 = ngjVar.B;
        byte b = 2;
        ja3 ja3Var = null;
        Object obj2 = jc3.q;
        if (i5 == 0) {
            d26.N(obj);
            b4kVar = this.e;
            if (num == null) {
                ngjVar.v = b4kVar;
                ngjVar.w = str;
                ngjVar.x = i;
                ngjVar.y = i;
                ngjVar.B = 1;
                Object objA0 = a0("tmdbId", new agj(this, str, ja3Var, b), ngjVar);
                if (objA0 != obj2) {
                    b4kVar2 = b4kVar;
                    obj = objA0;
                    i3 = i;
                }
            } else {
                i2 = i;
                ngjVar.v = null;
                ngjVar.w = null;
                ngjVar.x = i;
                ngjVar.B = 2;
                objI = b4kVar.i(i2, ngjVar, num, str);
                if (objI != obj2) {
                    return objI;
                }
            }
            return obj2;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = ngjVar.y;
        i3 = ngjVar.x;
        str = ngjVar.w;
        b4kVar2 = ngjVar.v;
        d26.N(obj);
        int i6 = i;
        i = i3;
        i2 = i6;
        b4k b4kVar3 = b4kVar2;
        num = (Integer) obj;
        b4kVar = b4kVar3;
        ngjVar.v = null;
        ngjVar.w = null;
        ngjVar.x = i;
        ngjVar.B = 2;
        objI = b4kVar.i(i2, ngjVar, num, str);
        if (objI != obj2) {
            return obj2;
        }
        return objI;
    }

    @Override // defpackage.w73
    public final Object s(la3 la3Var, wh9 wh9Var, String str) {
        return a0("ratings", new dgj(this, wh9Var, str, null, (byte) 1), la3Var);
    }

    @Override // defpackage.w73
    public final Object t(String str, int i, zw4 zw4Var) {
        return a0("season comments", new mgj(this, str, i, null), zw4Var);
    }

    @Override // defpackage.w73
    public final boolean v() {
        return true;
    }

    @Override // defpackage.w73
    public final Object x(String str, int i, int i2, dzd dzdVar) {
        return a0("episode comments", new sfj(this, str, i, i2, null), dzdVar);
    }

    @Override // defpackage.w73
    public final Object y(String str, la3 la3Var) {
        return a0("personDetail", new egj(str, this, null), la3Var);
    }

    @Override // defpackage.w73
    public final boolean z() {
        return false;
    }
}
