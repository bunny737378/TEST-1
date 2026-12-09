package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class qnc extends pzi {
    public final bpc b;
    public final x7j c;
    public final k65 d;
    public final ll2 e;
    public final lxc f;
    public final w6j g;
    public final cd9 h;
    public final o72 i;
    public final fy6 j;
    public final vd6 k;
    public final m62 l;
    public final kfa m;
    public final fpc n;
    public final jlb o;
    public final obi p;
    public final ne4 q;
    public final zj7 r;
    public final bch s;
    public final ff9 t;
    public final m7j u;
    public final oyc v;
    public final LinkedHashSet w;
    public final oyc x;
    public final LinkedHashSet y;

    public qnc(bpc bpcVar, x7j x7jVar, k65 k65Var, ll2 ll2Var, lxc lxcVar, w6j w6jVar, cd9 cd9Var, o72 o72Var, fy6 fy6Var, vd6 vd6Var, m62 m62Var, kfa kfaVar, fpc fpcVar, jlb jlbVar, zsg zsgVar, obi obiVar, ne4 ne4Var, zj7 zj7Var, bch bchVar, ff9 ff9Var, m7j m7jVar) {
        ne4Var.getClass();
        zj7Var.getClass();
        this.b = bpcVar;
        this.c = x7jVar;
        this.d = k65Var;
        this.e = ll2Var;
        this.f = lxcVar;
        this.g = w6jVar;
        this.h = cd9Var;
        this.i = o72Var;
        this.j = fy6Var;
        this.k = vd6Var;
        this.l = m62Var;
        this.m = kfaVar;
        this.n = fpcVar;
        this.o = jlbVar;
        this.p = obiVar;
        this.q = ne4Var;
        this.r = zj7Var;
        this.s = bchVar;
        this.t = ff9Var;
        this.u = m7jVar;
        this.v = bpcVar.o;
        this.w = new LinkedHashSet();
        this.x = m62Var.g;
        this.y = new LinkedHashSet();
    }

    public final void A(xni xniVar) {
        this.b.a(new njc(xniVar, (byte) 5));
    }

    public final void B(snc sncVar) {
        sncVar.getClass();
        String strF = sncVar.f();
        Integer numV = sncVar.v();
        if (numV != null) {
            i53.A(e9e.r(this), null, null, new mnc(this, strF, numV.intValue(), null, (byte) 2), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074 A[PHI: r1
      0x0074: PHI (r1v11 java.lang.String) = (r1v10 java.lang.String), (r1v61 java.lang.String) binds: [B:33:0x0052, B:43:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    public final snc C(snc sncVar, rb9 rb9Var) {
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        String str5;
        String str6;
        vth vthVar;
        String strM;
        String strG;
        String strO = sncVar.o();
        vth vthVar2 = null;
        if (strO != null) {
            str = strO;
        } else if (rb9Var != null) {
            strO = rb9Var.l();
            str = strO;
        } else {
            str = null;
        }
        String strR = sncVar.r();
        if (strR != null) {
            str2 = strR;
        } else if (rb9Var != null) {
            strR = rb9Var.n();
            str2 = strR;
        } else {
            str2 = null;
        }
        String strB = sncVar.b();
        if (strB != null) {
            str3 = strB;
        } else if (rb9Var != null) {
            strB = rb9Var.e();
            str3 = strB;
        } else {
            str3 = null;
        }
        Integer numU = sncVar.u();
        if (numU != null) {
            num = numU;
        } else if (rb9Var != null) {
            numU = rb9Var.p();
            num = numU;
        } else {
            num = null;
        }
        String strD = sncVar.d();
        if (strD != null) {
            str4 = strD;
        } else if (rb9Var != null) {
            strD = rb9Var.d();
            str4 = strD;
        } else {
            str4 = null;
        }
        String strT = sncVar.t();
        if (strT != null) {
            str5 = strT;
        } else {
            if (sncVar.F()) {
                if (rb9Var != null) {
                    strT = rb9Var.o();
                } else {
                    strT = null;
                }
            } else if (rb9Var != null) {
                strT = rb9Var.f();
            } else {
                strT = null;
            }
            if (strT == null || xcg.X0(strT)) {
                str5 = null;
            } else {
                str5 = strT;
            }
        }
        String strM2 = sncVar.m();
        if (strM2 != null) {
            str6 = strM2;
        } else if (rb9Var != null) {
            strM2 = rb9Var.k();
            str6 = strM2;
        } else {
            str6 = null;
        }
        List listI = sncVar.i();
        if (listI.isEmpty()) {
            listI = null;
        }
        if (listI == null) {
            if (rb9Var == null || (strG = rb9Var.g()) == null) {
                listI = null;
            } else {
                List listM1 = xcg.m1(strG, new String[]{","}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM1) {
                    if (!xcg.X0((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                listI = arrayList;
            }
            if (listI == null) {
                listI = mp4.q;
            }
        }
        List list = listI;
        vth vthVarE = sncVar.e();
        if (vthVarE == null) {
            if (rb9Var != null && (strM = rb9Var.m()) != null) {
                List listM2 = xcg.m1(strM, new String[]{","}, 6);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listM2) {
                    if (!xcg.X0((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    vthVar2 = new vth(arrayList2);
                }
            }
            vthVar = vthVar2;
        } else {
            vthVar = vthVarE;
        }
        return snc.a(sncVar, null, null, num, str4, list, str, str2, str3, vthVar, str6, 0, 0, false, null, null, null, null, sncVar.F() ? l(sncVar.c()) : o(sncVar.c()), sncVar.F() ? k(sncVar.c()) : n(sncVar.c()), str5, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, sncVar.F() ? p(sncVar.c()) : s(sncVar.c()), sncVar.F() ? q(sncVar.c()) : t(sncVar.c()), null, false, sncVar.F() ? r(sncVar.c()) : u(sncVar.c()), false, false, false, 0, 0, -24513, 2097151985, 63);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object D(snc sncVar, la3 la3Var) {
        onc oncVar;
        w73 w73Var;
        snc sncVar2;
        snc sncVar3;
        Double d;
        snc sncVar4 = sncVar;
        if (la3Var instanceof onc) {
            oncVar = (onc) la3Var;
            int i = oncVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                oncVar.y = i - Integer.MIN_VALUE;
            } else {
                oncVar = new onc(this, la3Var);
            }
        } else {
            oncVar = new onc(this, la3Var);
        }
        Object objP = oncVar.w;
        int i2 = oncVar.y;
        try {
            if (i2 == 0) {
                d26.N(objP);
                if (sncVar4.s() != null || (w73Var = (w73) ((Map) this.r.getValue()).get(((rnc) this.b.o.q.getValue()).C)) == null) {
                    return sncVar4;
                }
                try {
                    String strC = sncVar4.c();
                    wh9 wh9VarL = sncVar4.l();
                    boolean zA = sncVar4.A();
                    oncVar.v = sncVar4;
                    oncVar.y = 1;
                    objP = w73Var.P(strC, wh9VarL, zA, oncVar);
                    jc3 jc3Var = jc3.q;
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                    sncVar2 = sncVar4;
                } catch (Exception unused) {
                    sncVar3 = sncVar4;
                    d = null;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sncVar2 = oncVar.v;
                try {
                    d26.N(objP);
                } catch (Exception unused2) {
                    sncVar4 = sncVar2;
                    sncVar3 = sncVar4;
                    d = null;
                }
            }
            sncVar3 = sncVar2;
            d = (Double) objP;
            return snc.a(sncVar3, null, d, null, null, null, null, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -33, -1, 63);
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object E(snc sncVar, la3 la3Var) {
        pnc pncVar;
        snc sncVar2;
        if (la3Var instanceof pnc) {
            pncVar = (pnc) la3Var;
            int i = pncVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                pncVar.y = i - Integer.MIN_VALUE;
            } else {
                pncVar = new pnc(this, la3Var);
            }
        } else {
            pncVar = new pnc(this, la3Var);
        }
        Object objT = pncVar.w;
        int i2 = pncVar.y;
        if (i2 == 0) {
            d26.N(objT);
            if (((rnc) this.b.o.q.getValue()).C != wv0.x) {
                return sncVar;
            }
            String strO = sncVar.o();
            boolean z = (strO == null || xcg.X0(strO) || sncVar.i().isEmpty()) ? false : true;
            if (sncVar.s() != null && (sncVar.d() != null || !z)) {
                return sncVar;
            }
            etj etjVar = (etj) this.q.getValue();
            boolean zF = sncVar.F();
            String strC = sncVar.c();
            pncVar.v = sncVar;
            pncVar.y = 1;
            objT = etjVar.t(pncVar, strC, zF);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            sncVar2 = sncVar;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            snc sncVar3 = pncVar.v;
            d26.N(objT);
            sncVar2 = sncVar3;
        }
        asj asjVar = (asj) objT;
        if (asjVar == null) {
            return sncVar2;
        }
        Double dS = sncVar2.s();
        if (dS == null) {
            dS = asjVar.b();
        }
        Double d = dS;
        String strD = sncVar2.d();
        if (strD == null) {
            strD = asjVar.a();
        }
        return snc.a(sncVar2, null, d, null, strD, null, null, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -161, -1, 63);
    }

    public final void e(snc sncVar, String str, boolean z) {
        sncVar.getClass();
        String strF = sncVar.f();
        Integer numV = sncVar.v();
        if (numV != null) {
            int iIntValue = numV.intValue();
            Integer numG = sncVar.g();
            if (numG != null) {
                i53.A(e9e.r(this), null, null, new tmc(this, strF, iIntValue, numG.intValue(), str, sncVar, z, null), 3);
            }
        }
    }

    public final snc f(l1i l1iVar) {
        d3j d3jVar;
        List list;
        String str;
        String strValueOf = String.valueOf(l1iVar.c.a);
        strValueOf.getClass();
        bpc bpcVar = this.b;
        jsh jshVar = (jsh) ((rnc) bpcVar.o.q.getValue()).d.get(strValueOf);
        if (jshVar == null) {
            jshVar = jsh.q;
        }
        jsh jshVar2 = jshVar;
        Integer num = (Integer) ((rnc) bpcVar.o.q.getValue()).f.get(strValueOf);
        int iL = l(strValueOf);
        String strK = k(strValueOf);
        boolean zP = p(strValueOf);
        boolean zQ = q(strValueOf);
        boolean zR = r(strValueOf);
        int iOrdinal = jshVar2.ordinal();
        if (iOrdinal != 1) {
            d3jVar = iOrdinal != 3 ? d3j.q : d3j.u;
        } else {
            d3jVar = d3j.t;
        }
        d3j d3jVar2 = d3jVar;
        yyh yyhVar = l1iVar.c;
        bzh bzhVar = l1iVar.u;
        String strConcat = (bzhVar == null || (list = bzhVar.a) == null || (str = (String) ql2.M0(list)) == null) ? null : "https://".concat(str);
        String strB = bzhVar != null ? bzhVar.b() : null;
        String strValueOf2 = String.valueOf(yyhVar.a);
        wh9 wh9Var = wh9.t;
        String str2 = l1iVar.a;
        String str3 = l1iVar.A;
        Integer num2 = l1iVar.b;
        Double d = l1iVar.k;
        Integer num3 = l1iVar.f;
        String str4 = l1iVar.z;
        List list2 = l1iVar.r;
        if (list2 == null) {
            list2 = mp4.q;
        }
        return snc.a(new snc(strValueOf2, wh9Var, str2, str3, num2, d, num3, str4, list2, l1iVar.e, strB, strConcat == null ? strB : strConcat, l1iVar.v, null, null, false, yyhVar.d, yyhVar.c, yyhVar.b, null, null, null, null, null, null, jshVar2, num, d3jVar2, l1iVar.w, false, null, false, null, false, false, null, false, false, false, -1611104256, -10, 63), null, null, null, null, null, null, null, null, null, null, 0, 0, false, null, null, null, null, iL, strK, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, zP, zQ, null, false, zR, false, false, false, 0, 0, -1, 2097151993, 63);
    }

    public final snc g(hai haiVar) {
        d3j d3jVar;
        List list;
        String str;
        String strValueOf = String.valueOf(haiVar.c.a);
        strValueOf.getClass();
        bpc bpcVar = this.b;
        jsh jshVar = (jsh) ((rnc) bpcVar.o.q.getValue()).e.get(strValueOf);
        if (jshVar == null) {
            jshVar = jsh.q;
        }
        jsh jshVar2 = jshVar;
        Integer num = (Integer) ((rnc) bpcVar.o.q.getValue()).g.get(strValueOf);
        int iO = o(strValueOf);
        String strN = n(strValueOf);
        boolean zS = s(strValueOf);
        boolean zT = t(strValueOf);
        boolean zU = u(strValueOf);
        int iOrdinal = jshVar2.ordinal();
        if (iOrdinal != 1) {
            d3jVar = d3j.q;
            if (iOrdinal != 2 && iOrdinal == 3) {
                d3jVar = d3j.u;
            }
        } else {
            d3jVar = d3j.t;
        }
        d3j d3jVar2 = d3jVar;
        yyh yyhVar = haiVar.c;
        bzh bzhVar = haiVar.u;
        String strConcat = (bzhVar == null || (list = bzhVar.a) == null || (str = (String) ql2.M0(list)) == null) ? null : "https://".concat(str);
        String strB = bzhVar != null ? bzhVar.b() : null;
        String strValueOf2 = String.valueOf(yyhVar.a);
        wh9 wh9Var = wh9.u;
        String str2 = haiVar.a;
        String str3 = haiVar.B;
        Integer num2 = haiVar.b;
        Double d = haiVar.k;
        Integer num3 = haiVar.f;
        String str4 = haiVar.y;
        List list2 = haiVar.r;
        if (list2 == null) {
            list2 = mp4.q;
        }
        return snc.a(new snc(strValueOf2, wh9Var, str2, str3, num2, d, num3, str4, list2, haiVar.e, strB, strConcat == null ? strB : strConcat, haiVar.v, haiVar.x, haiVar.A, false, yyhVar.d, yyhVar.c, yyhVar.b, yyhVar.e, null, null, null, null, null, jshVar2, num, d3jVar2, haiVar.w, false, null, false, null, false, false, null, false, false, false, -1611661312, -10, 63), null, null, null, null, null, null, null, null, null, null, 0, 0, false, null, null, null, null, iO, strN, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, zS, zT, null, false, zU, false, false, false, 0, 0, -1, 2097151993, 63);
    }

    public final snc h(qh9 qh9Var) {
        Integer num;
        int iO;
        String strN;
        boolean zS;
        boolean zT;
        boolean zU;
        d3j d3jVar;
        String str = qh9Var.a;
        wh9 wh9Var = qh9Var.b;
        wh9 wh9Var2 = wh9.t;
        jsh jshVar = jsh.q;
        bpc bpcVar = this.b;
        if (wh9Var == wh9Var2) {
            str.getClass();
            jsh jshVar2 = (jsh) ((rnc) bpcVar.o.q.getValue()).d.get(str);
            if (jshVar2 != null) {
                jshVar = jshVar2;
            }
            num = (Integer) ((rnc) bpcVar.o.q.getValue()).f.get(str);
            iO = l(str);
            strN = k(str);
            zS = p(str);
            zT = q(str);
            zU = r(str);
        } else {
            str.getClass();
            jsh jshVar3 = (jsh) ((rnc) bpcVar.o.q.getValue()).e.get(str);
            if (jshVar3 != null) {
                jshVar = jshVar3;
            }
            num = (Integer) ((rnc) bpcVar.o.q.getValue()).g.get(str);
            iO = o(str);
            strN = n(str);
            zS = s(str);
            zT = t(str);
            zU = u(str);
        }
        boolean z = zU;
        Integer num2 = num;
        int i = iO;
        jsh jshVar4 = jshVar;
        String str2 = strN;
        boolean z2 = zS;
        boolean z3 = zT;
        int iOrdinal = jshVar4.ordinal();
        if (iOrdinal != 1) {
            d3jVar = iOrdinal != 3 ? d3j.q : d3j.u;
        } else {
            d3jVar = d3j.t;
        }
        d3j d3jVar2 = d3jVar;
        Map map = qh9Var.j;
        String str3 = qh9Var.a;
        wh9 wh9Var3 = qh9Var.b;
        String str4 = qh9Var.c;
        Integer num3 = qh9Var.d;
        Double d = qh9Var.h;
        Integer num4 = qh9Var.k;
        String str5 = qh9Var.l;
        List list = qh9Var.n;
        String str6 = qh9Var.e;
        String str7 = qh9Var.f;
        String str8 = qh9Var.g;
        if (str8 == null) {
            str8 = str7;
        }
        Integer num5 = qh9Var.q;
        String str9 = qh9Var.o;
        boolean z4 = qh9Var.i;
        String str10 = (String) map.get(zs6.v);
        Integer numG0 = str10 != null ? edg.G0(10, str10) : null;
        String str11 = (String) map.get(zs6.u);
        Integer num6 = numG0;
        String str12 = (String) map.get(zs6.z);
        String str13 = (String) map.get(zs6.w);
        return snc.a(new snc(str3, wh9Var3, str4, null, num3, d, num4, str5, list, str6, str7, str8, null, num5, str9, z4, num6, str11, str12, str13 != null ? edg.G0(10, str13) : null, null, null, null, null, null, jshVar4, num2, d3jVar2, qh9Var.m, false, null, false, null, false, false, null, false, false, false, -1611661304, -10, 63), null, null, null, null, null, null, null, null, null, null, 0, 0, false, null, null, null, null, i, str2, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, z2, z3, null, false, z, false, false, false, 0, 0, -1, 2097151993, 63);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r9 != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (r9 != r6) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.snc r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.fnc
            if (r0 == 0) goto L13
            r0 = r9
            fnc r0 = (defpackage.fnc) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            fnc r0 = new fnc
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.d26.N(r9)
            return r9
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L34:
            snc r8 = r0.v
            defpackage.d26.N(r9)
            goto L88
        L3a:
            snc r8 = r0.v
            defpackage.d26.N(r9)
            goto L69
        L40:
            defpackage.d26.N(r9)
            boolean r9 = r8.G()
            if (r9 != 0) goto La0
            boolean r9 = r8.C()
            if (r9 != 0) goto La0
            boolean r9 = r8.F()
            cd9 r1 = r7.h
            if (r9 == 0) goto L76
            java.lang.String r9 = r8.c()
            java.util.List r9 = defpackage.bn1.N(r9)
            r0.v = r8
            r0.y = r5
            java.io.Serializable r9 = r1.k(r9, r0)
            if (r9 == r6) goto L9e
        L69:
            java.util.Map r9 = (java.util.Map) r9
            java.lang.String r1 = r8.c()
            java.lang.Object r9 = r9.get(r1)
            rb9 r9 = (defpackage.rb9) r9
            goto L94
        L76:
            java.lang.String r9 = r8.c()
            java.util.List r9 = defpackage.bn1.N(r9)
            r0.v = r8
            r0.y = r4
            java.io.Serializable r9 = r1.l(r9, r0)
            if (r9 == r6) goto L9e
        L88:
            java.util.Map r9 = (java.util.Map) r9
            java.lang.String r1 = r8.c()
            java.lang.Object r9 = r9.get(r1)
            rb9 r9 = (defpackage.rb9) r9
        L94:
            r0.v = r2
            r0.y = r3
            snc r7 = r7.C(r8, r9)
            if (r7 != r6) goto L9f
        L9e:
            return r6
        L9f:
            return r7
        La0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qnc.i(snc, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d3, code lost:
    
        if (r11 != r8) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        if (r11 != r8) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.snc r10, defpackage.la3 r11) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qnc.j(snc, la3):java.lang.Object");
    }

    public final String k(String str) {
        str.getClass();
        return (String) ((rnc) this.b.o.q.getValue()).l.get(str);
    }

    public final int l(String str) {
        str.getClass();
        Integer num = (Integer) ((rnc) this.b.o.q.getValue()).j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(la3 la3Var, String str, boolean z) {
        hnc hncVar;
        rb9 rb9Var;
        rb9 rb9Var2;
        if (la3Var instanceof hnc) {
            hncVar = (hnc) la3Var;
            int i = hncVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hncVar.y = i - Integer.MIN_VALUE;
            } else {
                hncVar = new hnc(this, la3Var);
            }
        } else {
            hncVar = new hnc(this, la3Var);
        }
        Object obj = hncVar.w;
        int i2 = hncVar.y;
        if (i2 == 0) {
            d26.N(obj);
            jc3 jc3Var = jc3.q;
            cd9 cd9Var = this.h;
            if (z) {
                List listN = bn1.N(str);
                hncVar.v = str;
                hncVar.y = 1;
                Serializable serializableK = cd9Var.k(listN, hncVar);
                if (serializableK != jc3Var) {
                    obj = serializableK;
                    rb9Var = (rb9) ((Map) obj).get(str);
                    if (rb9Var != null) {
                        return rb9Var.l();
                    }
                }
            } else {
                List listN2 = bn1.N(str);
                hncVar.v = str;
                hncVar.y = 2;
                Serializable serializableL = cd9Var.l(listN2, hncVar);
                if (serializableL != jc3Var) {
                    obj = serializableL;
                    rb9Var2 = (rb9) ((Map) obj).get(str);
                    if (rb9Var2 != null) {
                        return rb9Var2.l();
                    }
                }
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str = hncVar.v;
            d26.N(obj);
            rb9Var = (rb9) ((Map) obj).get(str);
            if (rb9Var != null) {
                return rb9Var.l();
            }
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = hncVar.v;
            d26.N(obj);
            rb9Var2 = (rb9) ((Map) obj).get(str);
            if (rb9Var2 != null) {
                return rb9Var2.l();
            }
        }
        return null;
    }

    public final String n(String str) {
        str.getClass();
        return (String) ((rnc) this.b.o.q.getValue()).m.get(str);
    }

    public final int o(String str) {
        str.getClass();
        Integer num = (Integer) ((rnc) this.b.o.q.getValue()).k.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean p(String str) {
        str.getClass();
        return ((rnc) this.b.o.q.getValue()).s.contains(str);
    }

    public final boolean q(String str) {
        str.getClass();
        return ((rnc) this.b.o.q.getValue()).u.contains(str);
    }

    public final boolean r(String str) {
        str.getClass();
        return ((rnc) this.b.o.q.getValue()).w.contains(str);
    }

    public final boolean s(String str) {
        str.getClass();
        return ((rnc) this.b.o.q.getValue()).t.contains(str);
    }

    public final boolean t(String str) {
        str.getClass();
        return ((rnc) this.b.o.q.getValue()).v.contains(str);
    }

    public final boolean u(String str) {
        str.getClass();
        return ((rnc) this.b.o.q.getValue()).x.contains(str);
    }

    public final oyc v() {
        return this.i.c;
    }

    public final rg5 w(String str) {
        str.getClass();
        return this.t.c(str);
    }

    public final void x(u52 u52Var) {
        this.l.a(u52Var, e9e.r(this));
    }

    public final void y(snc sncVar) {
        sncVar.getClass();
        String strF = sncVar.f();
        Integer numV = sncVar.v();
        if (numV != null) {
            int iIntValue = numV.intValue();
            Integer numG = sncVar.g();
            if (numG != null) {
                i53.A(e9e.r(this), null, null, new jnc(this, strF, iIntValue, numG.intValue(), null, (byte) 0), 3);
            }
        }
    }

    public final void z(snc sncVar) {
        sncVar.getClass();
        String strF = sncVar.f();
        Integer numV = sncVar.v();
        Integer numG = sncVar.g();
        if (sncVar.G() || sncVar.B()) {
            return;
        }
        if (sncVar.C() && (numV == null || numG == null)) {
            return;
        }
        i53.A(e9e.r(this), null, null, new ha(this, sncVar, strF, numV, numG, null, (byte) 18), 3);
    }
}
