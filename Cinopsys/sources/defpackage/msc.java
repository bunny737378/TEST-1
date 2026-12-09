package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class msc extends pzi {
    public final wv0 b;
    public final vrc c;
    public final lxc d;
    public final ae0 e;
    public final er4 f;
    public final w1 g;
    public final String h;
    public final boolean i;
    public final co3 j;
    public final n5g k;
    public final oyc l;
    public p4g m;
    public p4g n;
    public p4g o;
    public p4g p;

    public msc(wv0 wv0Var, vrc vrcVar, lxc lxcVar, ae0 ae0Var, er4 er4Var, w1 w1Var) {
        Object value;
        Object value2;
        deb debVar;
        List listAsList;
        this.b = wv0Var;
        this.c = vrcVar;
        this.d = lxcVar;
        this.e = ae0Var;
        this.f = er4Var;
        this.g = w1Var;
        String str = vrcVar.a;
        this.h = str;
        byte b = 0;
        boolean z = str == null;
        this.i = z;
        this.j = z ? co3.q : co3.t;
        lrc lrcVar = lrc.t;
        a3b a3bVar = new a3b();
        a3b a3bVar2 = new a3b();
        a3b a3bVar3 = new a3b();
        a3b a3bVar4 = new a3b();
        a3b a3bVar5 = new a3b();
        deb debVar2 = deb.v;
        wv0.Companion.getClass();
        wv0 wv0Var2 = wv0.q;
        dvf dvfVar = dvf.t;
        n5g n5gVarA = o5g.a(new csc(z, lrcVar, a3bVar, a3bVar2, a3bVar3, a3bVar4, a3bVar5, dvfVar, debVar2, false, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, false, null, false, wv0Var2));
        this.k = n5gVarA;
        this.l = rn3.s(n5gVarA);
        Integer num = vrcVar.b;
        if (num != null) {
            int iIntValue = num.intValue();
            do {
                value2 = n5gVarA.getValue();
                Integer[] numArr = {Integer.valueOf(iIntValue)};
                debVar = deb.v;
                listAsList = Arrays.asList(numArr);
                listAsList.getClass();
            } while (!n5gVarA.i(value2, csc.a((csc) value2, null, null, null, null, null, null, null, debVar.f(listAsList), false, null, null, null, null, null, false, null, false, null, 1048319)));
        }
        lrc lrcVar2 = this.c.c;
        if (lrcVar2 != null) {
            n5g n5gVar = this.k;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, csc.a((csc) value, lrcVar2, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048573)));
        }
        ual.Q(new kh5(new ba0(this.b, (byte) 7), new dsc(this, null, b), (byte) 2), e9e.r(this));
        g(false);
    }

    public final Object e(List list, ojg ojgVar) {
        return this.g.i0(list, this.i, ojgVar);
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, csc.a((csc) value, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 589823)));
    }

    public final void g(boolean z) {
        int iOrdinal = this.j.ordinal();
        byte b = 1;
        ja3 ja3Var = null;
        if (iOrdinal == 0) {
            i53.A(e9e.r(this), null, null, new dsc(this, ja3Var, b), 3);
            i(z);
            k(z);
            j(z);
            h(z);
            return;
        }
        if (iOrdinal != 1) {
            qp3.c();
            return;
        }
        m();
        i53.A(e9e.r(this), null, null, new hsc(this, z, ja3Var, (byte) 0), 3);
        i(z);
        k(z);
        j(z);
        h(z);
    }

    public final void h(boolean z) {
        ja3 ja3Var = null;
        if (!this.i) {
            m();
            i53.A(e9e.r(this), null, null, new hsc(this, z, ja3Var, (byte) 1), 3);
        } else {
            p4g p4gVar = this.p;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.p = i53.A(e9e.r(this), null, null, new jsc(this, z, ja3Var, (byte) 0), 3);
        }
    }

    public final void i(boolean z) {
        ja3 ja3Var = null;
        if (!this.i) {
            m();
            i53.A(e9e.r(this), null, null, new hsc(this, z, ja3Var, (byte) 2), 3);
        } else {
            p4g p4gVar = this.m;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.m = i53.A(e9e.r(this), null, null, new jsc(this, z, ja3Var, (byte) 1), 3);
        }
    }

    public final void j(boolean z) {
        byte b = 3;
        ja3 ja3Var = null;
        if (!this.i) {
            m();
            i53.A(e9e.r(this), null, null, new hsc(this, z, ja3Var, b), 3);
        } else {
            p4g p4gVar = this.o;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.o = i53.A(e9e.r(this), null, null, new jsc(this, z, ja3Var, (byte) 2), 3);
        }
    }

    public final void k(boolean z) {
        byte b = 3;
        ja3 ja3Var = null;
        if (!this.i) {
            m();
            i53.A(e9e.r(this), null, null, new hsc(this, z, ja3Var, (byte) 4), 3);
        } else {
            p4g p4gVar = this.n;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.n = i53.A(e9e.r(this), null, null, new jsc(this, z, ja3Var, b), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(jrc jrcVar) {
        Object value;
        Object value2;
        Object value3;
        b3b b3bVar;
        Integer numC;
        b3b b3bVar2;
        Integer numC2;
        b3b b3bVar3;
        Integer numC3;
        b3b b3bVar4;
        Integer numC4;
        b3b b3bVar5;
        Integer numC5;
        Object value4;
        boolean z = jrcVar instanceof arc;
        boolean z2 = this.i;
        byte b = 3;
        boolean z3 = false;
        Object[] objArr = 0;
        ja3 ja3Var = null;
        n5g n5gVar = this.k;
        if (z) {
            lrc lrcVar = ((arc) jrcVar).a;
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, csc.a((csc) value4, lrcVar, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048573)));
            int iOrdinal = lrcVar.ordinal();
            if (iOrdinal == 0) {
                if (z2 || !((csc) n5gVar.getValue()).c.a.isEmpty() || ((csc) n5gVar.getValue()).c.b) {
                    return;
                }
                m();
                i53.A(e9e.r(this), null, null, new hsc(this, z3, ja3Var, objArr == true ? 1 : 0), 3);
                return;
            }
            if (iOrdinal == 1) {
                if (!((csc) n5gVar.getValue()).d.a.isEmpty() || ((csc) n5gVar.getValue()).d.b) {
                    return;
                }
                i(false);
                return;
            }
            if (iOrdinal == 2) {
                if (!((csc) n5gVar.getValue()).e.a.isEmpty() || ((csc) n5gVar.getValue()).e.b) {
                    return;
                }
                k(false);
                return;
            }
            if (iOrdinal == 3) {
                if (!((csc) n5gVar.getValue()).f.a.isEmpty() || ((csc) n5gVar.getValue()).f.b) {
                    return;
                }
                j(false);
                return;
            }
            if (iOrdinal != 4) {
                qp3.c();
                return;
            } else {
                if (!((csc) n5gVar.getValue()).g.a.isEmpty() || ((csc) n5gVar.getValue()).g.b) {
                    return;
                }
                h(false);
                return;
            }
        }
        if (jrcVar instanceof drc) {
            lrc lrcVar2 = ((drc) jrcVar).a;
            if (this.j != co3.q) {
                int iOrdinal2 = lrcVar2.ordinal();
                if (iOrdinal2 == 0) {
                    m();
                    a3b a3bVar = ((csc) n5gVar.getValue()).c;
                    if (!a3bVar.b() || (b3bVar = a3bVar.f) == null || (numC = b3bVar.c()) == null) {
                        return;
                    }
                    int iIntValue = numC.intValue();
                    deb debVar = ((csc) n5gVar.getValue()).i;
                    i53.A(e9e.r(this), null, null, new ksc(this, iIntValue, !debVar.isEmpty() ? debVar : null, ja3Var, (byte) 0), 3);
                    return;
                }
                if (iOrdinal2 == 1) {
                    m();
                    a3b a3bVar2 = ((csc) n5gVar.getValue()).d;
                    if (!a3bVar2.b() || (b3bVar2 = a3bVar2.f) == null || (numC2 = b3bVar2.c()) == null) {
                        return;
                    }
                    int iIntValue2 = numC2.intValue();
                    deb debVar2 = ((csc) n5gVar.getValue()).i;
                    i53.A(e9e.r(this), null, null, new ksc(this, iIntValue2, !debVar2.isEmpty() ? debVar2 : null, ja3Var, (byte) 2), 3);
                    return;
                }
                if (iOrdinal2 == 2) {
                    m();
                    a3b a3bVar3 = ((csc) n5gVar.getValue()).e;
                    if (!a3bVar3.b() || (b3bVar3 = a3bVar3.f) == null || (numC3 = b3bVar3.c()) == null) {
                        return;
                    }
                    int iIntValue3 = numC3.intValue();
                    deb debVar3 = ((csc) n5gVar.getValue()).i;
                    i53.A(e9e.r(this), null, null, new ksc(this, iIntValue3, !debVar3.isEmpty() ? debVar3 : null, ja3Var, (byte) 4), 3);
                    return;
                }
                if (iOrdinal2 == 3) {
                    m();
                    a3b a3bVar4 = ((csc) n5gVar.getValue()).f;
                    if (!a3bVar4.b() || (b3bVar4 = a3bVar4.f) == null || (numC4 = b3bVar4.c()) == null) {
                        return;
                    }
                    int iIntValue4 = numC4.intValue();
                    deb debVar4 = ((csc) n5gVar.getValue()).i;
                    i53.A(e9e.r(this), null, null, new ksc(this, iIntValue4, !debVar4.isEmpty() ? debVar4 : null, ja3Var, (byte) 3), 3);
                    return;
                }
                if (iOrdinal2 != 4) {
                    qp3.c();
                    return;
                }
                m();
                a3b a3bVar5 = ((csc) n5gVar.getValue()).g;
                if (!a3bVar5.b() || (b3bVar5 = a3bVar5.f) == null || (numC5 = b3bVar5.c()) == null) {
                    return;
                }
                int iIntValue5 = numC5.intValue();
                deb debVar5 = ((csc) n5gVar.getValue()).i;
                i53.A(e9e.r(this), null, null, new ksc(this, iIntValue5, !debVar5.isEmpty() ? debVar5 : null, ja3Var, (byte) 1), 3);
                return;
            }
            return;
        }
        if (jrcVar instanceof frc) {
            g(false);
            return;
        }
        if (jrcVar instanceof hrc) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, csc.a((csc) value3, null, null, null, null, null, null, null, null, true, null, null, null, null, null, false, null, false, null, 1048063)));
            return;
        }
        if (jrcVar instanceof crc) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, csc.a((csc) value2, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048063)));
            return;
        }
        if (jrcVar instanceof zqc) {
            deb debVarM0 = ayc.m0(((zqc) jrcVar).a);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, csc.a((csc) value, null, null, null, null, null, null, null, debVarM0, false, null, null, null, null, null, false, null, false, null, 1047807)));
            if (z2) {
                o();
                return;
            } else {
                g(true);
                return;
            }
        }
        if (!(jrcVar instanceof grc)) {
            if (jrcVar instanceof brc) {
                f();
                return;
            }
            if (jrcVar instanceof irc) {
                irc ircVar = (irc) jrcVar;
                src srcVar = ircVar.a;
                double d = ircVar.b;
                i53.A(e9e.r(this), null, null, new lsc(this, srcVar, ul8.Q(d), d % 1.0d == 0.0d ? null : Double.valueOf(d), d, null), 3);
                return;
            }
            if (jrcVar instanceof erc) {
                i53.A(e9e.r(this), null, null, new sec(b, ja3Var, this, ((erc) jrcVar).a), 3);
                return;
            } else {
                qp3.c();
                return;
            }
        }
        src srcVar2 = ((grc) jrcVar).a;
        while (true) {
            Object value5 = n5gVar.getValue();
            src srcVar3 = srcVar2;
            if (n5gVar.i(value5, csc.a((csc) value5, null, null, null, null, null, null, null, null, false, null, null, null, null, null, true, srcVar3, false, null, 851967))) {
                return;
            } else {
                srcVar2 = srcVar3;
            }
        }
    }

    public final void m() {
        if (this.j == co3.t) {
            return;
        }
        ds.r("Remote ratings loader must not run for own profile");
    }

    public final void n() {
        n5g n5gVar;
        Object value;
        csc cscVar;
        ArrayList arrayList;
        if (this.i) {
            do {
                n5gVar = this.k;
                value = n5gVar.getValue();
                cscVar = (csc) value;
                v2 v2Var = cscVar.d.a;
                v2 v2Var2 = cscVar.e.a;
                v2 v2Var3 = cscVar.f.a;
                v2 v2Var4 = cscVar.g.a;
                this.e.getClass();
                v2Var.getClass();
                v2Var2.getClass();
                v2Var3.getClass();
                v2Var4.getClass();
                ArrayList arrayListF1 = ql2.f1(ql2.f1(ql2.f1(v2Var, v2Var2), v2Var3), v2Var4);
                HashSet hashSet = new HashSet();
                arrayList = new ArrayList();
                int size = arrayListF1.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListF1.get(i);
                    i++;
                    if (hashSet.add(((src) obj).j())) {
                        arrayList.add(obj);
                    }
                }
            } while (!n5gVar.i(value, csc.a(cscVar, null, null, null, null, null, null, ayc.h0(ql2.n1(arrayList, new pk5((byte) 16))), null, false, null, null, null, null, null, false, null, false, null, 1048447)));
            o();
        }
    }

    public final void o() {
        n5g n5gVar;
        Object value;
        csc cscVar;
        deb debVar;
        mx6 mx6Var;
        if (this.i) {
            do {
                n5gVar = this.k;
                value = n5gVar.getValue();
                cscVar = (csc) value;
                debVar = cscVar.i;
                mx6Var = cscVar.h;
                this.f.getClass();
            } while (!n5gVar.i(value, csc.a(cscVar, null, null, null, null, null, null, null, null, false, ayc.h0(er4.m(mx6Var, debVar)), ayc.h0(er4.m(ql2.y1(cscVar.d.a), debVar)), ayc.h0(er4.m(ql2.y1(cscVar.e.a), debVar)), ayc.h0(er4.m(ql2.y1(cscVar.f.a), debVar)), ayc.h0(er4.m(ql2.y1(cscVar.g.a), debVar)), false, null, false, null, 1016831)));
        }
    }

    public final void p(src srcVar, Double d) {
        n5g n5gVar;
        Object value;
        csc cscVarA;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
            csc cscVar = (csc) value;
            if (srcVar instanceof orc) {
                a3b a3bVar = cscVar.d;
                v2<Object> v2Var = a3bVar.a;
                ArrayList arrayList = new ArrayList(rl2.t0(v2Var, 10));
                for (Object objK : v2Var) {
                    orc orcVar = (orc) objK;
                    orcVar.getClass();
                    if (e77.i(orcVar.c, ((orc) srcVar).c)) {
                        orcVar.getClass();
                        objK = orc.k(orcVar, d);
                    }
                    arrayList.add(objK);
                }
                a3b a3bVarA = a3b.a(a3bVar, ayc.k0(arrayList), false, false, false, null, null, 62);
                a3b a3bVar2 = cscVar.c;
                v2<Object> v2Var2 = a3bVar2.a;
                ArrayList arrayList2 = new ArrayList(rl2.t0(v2Var2, 10));
                for (Object objK2 : v2Var2) {
                    if (objK2 instanceof orc) {
                        orc orcVar2 = (orc) objK2;
                        if (e77.i(orcVar2.c, ((orc) srcVar).c)) {
                            objK2 = orc.k(orcVar2, d);
                        }
                    }
                    arrayList2.add(objK2);
                }
                cscVarA = csc.a(cscVar, null, a3b.a(a3bVar2, ayc.k0(arrayList2), false, false, false, null, null, 62), a3bVarA, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048563);
            } else if (srcVar instanceof qrc) {
                a3b a3bVar3 = cscVar.e;
                v2<Object> v2Var3 = a3bVar3.a;
                ArrayList arrayList3 = new ArrayList(rl2.t0(v2Var3, 10));
                for (Object objK3 : v2Var3) {
                    qrc qrcVar = (qrc) objK3;
                    qrcVar.getClass();
                    if (e77.i(qrcVar.c, ((qrc) srcVar).c)) {
                        qrcVar.getClass();
                        objK3 = qrc.k(qrcVar, d);
                    }
                    arrayList3.add(objK3);
                }
                a3b a3bVarA2 = a3b.a(a3bVar3, ayc.k0(arrayList3), false, false, false, null, null, 62);
                a3b a3bVar4 = cscVar.c;
                v2<Object> v2Var4 = a3bVar4.a;
                ArrayList arrayList4 = new ArrayList(rl2.t0(v2Var4, 10));
                for (Object objK4 : v2Var4) {
                    if (objK4 instanceof qrc) {
                        qrc qrcVar2 = (qrc) objK4;
                        if (e77.i(qrcVar2.c, ((qrc) srcVar).c)) {
                            objK4 = qrc.k(qrcVar2, d);
                        }
                    }
                    arrayList4.add(objK4);
                }
                cscVarA = csc.a(cscVar, null, a3b.a(a3bVar4, ayc.k0(arrayList4), false, false, false, null, null, 62), null, a3bVarA2, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048555);
            } else if (srcVar instanceof prc) {
                a3b a3bVar5 = cscVar.f;
                v2<Object> v2Var5 = a3bVar5.a;
                ArrayList arrayList5 = new ArrayList(rl2.t0(v2Var5, 10));
                for (Object objK5 : v2Var5) {
                    prc prcVar = (prc) objK5;
                    prcVar.getClass();
                    prc prcVar2 = (prc) srcVar;
                    if (e77.i(prcVar.c, prcVar2.c) && prcVar.d == prcVar2.d) {
                        prcVar.getClass();
                        objK5 = prc.k(prcVar, d);
                    }
                    arrayList5.add(objK5);
                }
                a3b a3bVarA3 = a3b.a(a3bVar5, ayc.k0(arrayList5), false, false, false, null, null, 62);
                a3b a3bVar6 = cscVar.c;
                v2<Object> v2Var6 = a3bVar6.a;
                ArrayList arrayList6 = new ArrayList(rl2.t0(v2Var6, 10));
                for (Object objK6 : v2Var6) {
                    if (objK6 instanceof prc) {
                        prc prcVar3 = (prc) objK6;
                        prc prcVar4 = (prc) srcVar;
                        if (e77.i(prcVar3.c, prcVar4.c) && prcVar3.d == prcVar4.d) {
                            objK6 = prc.k(prcVar3, d);
                        }
                    }
                    arrayList6.add(objK6);
                }
                cscVarA = csc.a(cscVar, null, a3b.a(a3bVar6, ayc.k0(arrayList6), false, false, false, null, null, 62), null, null, a3bVarA3, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048539);
            } else {
                if (!(srcVar instanceof nrc)) {
                    qp3.c();
                    return;
                }
                njc njcVar = new njc(srcVar, (byte) 7);
                a3b a3bVar7 = cscVar.g;
                v2<Object> v2Var7 = a3bVar7.a;
                ArrayList arrayList7 = new ArrayList(rl2.t0(v2Var7, 10));
                for (Object objK7 : v2Var7) {
                    if (((Boolean) njcVar.j(objK7)).booleanValue()) {
                        nrc nrcVar = (nrc) objK7;
                        nrcVar.getClass();
                        objK7 = nrc.k(nrcVar, d);
                    }
                    arrayList7.add(objK7);
                }
                a3b a3bVarA4 = a3b.a(a3bVar7, ayc.k0(arrayList7), false, false, false, null, null, 62);
                a3b a3bVar8 = cscVar.c;
                v2<Object> v2Var8 = a3bVar8.a;
                ArrayList arrayList8 = new ArrayList(rl2.t0(v2Var8, 10));
                for (Object objK8 : v2Var8) {
                    if ((objK8 instanceof nrc) && ((Boolean) njcVar.j(objK8)).booleanValue()) {
                        objK8 = nrc.k((nrc) objK8, d);
                    }
                    arrayList8.add(objK8);
                }
                cscVarA = csc.a(cscVar, null, a3b.a(a3bVar8, ayc.k0(arrayList8), false, false, false, null, null, 62), null, null, null, a3bVarA4, null, null, false, null, null, null, null, null, false, null, false, null, 1048507);
            }
        } while (!n5gVar.i(value, cscVarA));
    }
}
