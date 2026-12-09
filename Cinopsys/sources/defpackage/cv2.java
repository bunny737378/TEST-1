package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cv2 extends pzi {
    public final sy1 b;
    public final gr2 c;
    public final iq2 d;
    public final bq2 e;
    public final fr2 f;
    public final ce5 g;
    public final wv0 h;
    public final ew0 i;
    public final mv9 j;
    public final ate k;
    public final n5g l;
    public final mr2 m;
    public final n5g n;
    public final LinkedHashSet o;
    public p4g p;
    public final oyc q;
    public su2 r;

    public cv2(sy1 sy1Var, gr2 gr2Var, iq2 iq2Var, bq2 bq2Var, fr2 fr2Var, ce5 ce5Var, wv0 wv0Var, ew0 ew0Var, mv9 mv9Var, ate ateVar) {
        mr2 lr2Var;
        this.b = sy1Var;
        this.c = gr2Var;
        this.d = iq2Var;
        this.e = bq2Var;
        this.f = fr2Var;
        this.g = ce5Var;
        this.h = wv0Var;
        this.i = ew0Var;
        this.j = mv9Var;
        this.k = ateVar;
        w1 w1VarB = gr2Var.b();
        br2 br2Var = br2.q;
        n5g n5gVarA = o5g.a(new qu2(br2Var, w1VarB));
        this.l = n5gVarA;
        ja3 ja3Var = null;
        if (sy1Var instanceof pr2) {
            lr2Var = new ir2(((pr2) sy1Var).k);
        } else if (sy1Var instanceof rr2) {
            lr2Var = new kr2(((rr2) sy1Var).k);
        } else if (sy1Var instanceof qr2) {
            qr2 qr2Var = (qr2) sy1Var;
            lr2Var = new jr2(qr2Var.k, qr2Var.l);
        } else if (sy1Var instanceof nr2) {
            nr2 nr2Var = (nr2) sy1Var;
            lr2Var = new hr2(nr2Var.l, nr2Var.m, nr2Var.k);
        } else {
            if (!(sy1Var instanceof or2)) {
                qp3.c();
                throw null;
            }
            or2 or2Var = (or2) sy1Var;
            lr2Var = new lr2(or2Var.k, or2Var.l);
        }
        this.m = lr2Var;
        wv0.Companion.getClass();
        wv0 wv0Var2 = wv0.q;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        deb debVar = deb.v;
        dvf dvfVar = dvf.t;
        n5g n5gVarA2 = o5g.a(new nu2(dvfVar, true, false, false, wq2.t, null, true, true, null, br2Var, wv0Var2, dvfVar, true, 1, true, null, false, vdbVar, vdbVar, null, vdbVar, debVar, debVar, null, hp2.i, "", false, null, null, false, false, false, null, null, false, false, null, null, false, false, true, null, 0));
        this.n = n5gVarA2;
        this.o = new LinkedHashSet();
        this.q = rn3.s(n5gVarA2);
        byte b = 1;
        byte b2 = 3;
        ual.Q(new kh5(di5.b(n5gVarA, new yq(ja3Var, this, b)), new ou2(this, ja3Var, b2), (byte) 2), e9e.r(this));
        byte b3 = 0;
        ual.Q(new kh5(di5.b(n5gVarA, new xu2(b2, ja3Var, b3)), new zu2(this, ja3Var, b3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(di5.b(n5gVarA, new xu2(b2, ja3Var, b)), new zu2(this, ja3Var, b), (byte) 2), e9e.r(this));
        i53.A(e9e.r(this), null, null, new ou2(this, ja3Var, b3), 3);
        i53.A(e9e.r(this), null, null, new pu2(this, (ja3) null), 3);
    }

    public static yth e(yth ythVar, long j, int i) {
        if (ythVar.a != j) {
            return ythVar;
        }
        int i2 = ythVar.i + i;
        if (i2 < 0) {
            i2 = 0;
        }
        return yth.a(ythVar, null, false, 0, i2, null, null, 65279);
    }

    public static v2 o(v2 v2Var, List list) {
        ArrayList arrayListA1 = ql2.A1(v2Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mz6 mz6Var = (mz6) it.next();
            int i = mz6Var.a;
            yth ythVar = (yth) mz6Var.b;
            if (!arrayListA1.isEmpty()) {
                int size = arrayListA1.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayListA1.get(i2);
                        i2++;
                        if (((yth) obj).a == ythVar.a) {
                        }
                    }
                }
            }
            int size2 = arrayListA1.size();
            if (i > size2) {
                i = size2;
            }
            arrayListA1.add(i, ythVar);
        }
        return ayc.k0(arrayListA1);
    }

    public final void f(long j) {
        n5g n5gVar;
        Object value;
        nu2 nu2Var;
        do {
            n5gVar = this.n;
            value = n5gVar.getValue();
            nu2Var = (nu2) value;
        } while (!n5gVar.i(value, nu2.a(nu2Var, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, nu2Var.w.d(Long.valueOf(j)), null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -4718593, 2047)));
    }

    public final void g() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.n;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, hp2.i, "", false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -385875969, 2039)));
    }

    public final void h(long j) {
        n5g n5gVar = this.n;
        if (((nu2) n5gVar.getValue()).w.contains(Long.valueOf(j))) {
            return;
        }
        byte b = 0;
        i53.A(e9e.r(this), null, null, new tu2(b, j, null, this, (iyc) ((nu2) n5gVar.getValue()).r.get(Long.valueOf(j))), 3);
    }

    public final void i() {
        Object next;
        yth ythVar;
        Object value;
        Object next2;
        n5g n5gVar = this.n;
        Long l = ((nu2) n5gVar.getValue()).H;
        if (l != null) {
            long jLongValue = l.longValue();
            if (((nu2) n5gVar.getValue()).I) {
                return;
            }
            Iterator<E> it = ((nu2) n5gVar.getValue()).a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((yth) next).a != jLongValue);
            yth ythVar2 = (yth) next;
            if (ythVar2 != null) {
                ythVar = ythVar2;
                break;
            }
            Iterator it2 = ((l2) ((nu2) n5gVar.getValue()).u).d().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    ythVar = null;
                    break;
                }
                Iterator<E> it3 = ((v2) it2.next()).iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (((yth) next2).a != jLongValue);
                ythVar2 = (yth) next2;
                if (ythVar2 != null) {
                    ythVar = ythVar2;
                    break;
                }
            }
            if (ythVar != null) {
                i53.A(e9e.r(this), null, null, new tu2(this, ythVar, jLongValue, (ja3) null), 3);
            } else {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, "comment_error_not_found", null, false, false, null, null, false, false, false, null, 0, -1, 2044)));
            }
        }
    }

    public final void j(long j, iyc iycVar, iyc iycVar2) {
        v2 v2VarK0;
        v2 v2Var;
        int i;
        int i2;
        tdb tdbVarBuild;
        v2 v2Var2;
        int i3;
        int i4 = (iycVar2 != null ? 1 : 0) - (iycVar != null ? 1 : 0);
        while (true) {
            n5g n5gVar = this.n;
            Object value = n5gVar.getValue();
            nu2 nu2Var = (nu2) value;
            if (i4 == 0) {
                v2VarK0 = nu2Var.a;
            } else {
                v2 v2Var3 = nu2Var.a;
                ArrayList arrayList = new ArrayList(rl2.t0(v2Var3, 10));
                Iterator<E> it = v2Var3.iterator();
                while (it.hasNext()) {
                    arrayList.add(e((yth) it.next(), j, i4));
                }
                v2VarK0 = ayc.k0(arrayList);
            }
            if (i4 == 0) {
                tdbVarBuild = nu2Var.u;
                v2Var = v2VarK0;
                i = 1;
                i2 = i4;
            } else {
                sdb sdbVarBuilder = nu2Var.u.builder();
                for (Map.Entry entry : ((l2) nu2Var.u).a()) {
                    long jLongValue = ((Number) entry.getKey()).longValue();
                    v2 v2Var4 = (v2) entry.getValue();
                    if (v2Var4 != null && v2Var4.isEmpty()) {
                        v2Var2 = v2VarK0;
                        i3 = i4;
                        break;
                        break;
                    }
                    Iterator<E> it2 = v2Var4.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            v2Var2 = v2VarK0;
                            i3 = i4;
                            break;
                        }
                        int i5 = i4;
                        if (((yth) it2.next()).a == j) {
                            Long lValueOf = Long.valueOf(jLongValue);
                            ArrayList arrayList2 = new ArrayList(rl2.t0(v2Var4, 10));
                            Iterator<E> it3 = v2Var4.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(e((yth) it3.next(), j, i5));
                                v2VarK0 = v2VarK0;
                            }
                            v2Var2 = v2VarK0;
                            i3 = i5;
                            sdbVarBuilder.put(lValueOf, ayc.k0(arrayList2));
                            break;
                        }
                        i4 = i5;
                    }
                    i4 = i3;
                    v2VarK0 = v2Var2;
                }
                v2Var = v2VarK0;
                i = 1;
                i2 = i4;
                tdbVarBuild = sdbVarBuilder.build();
            }
            tdb tdbVar = tdbVarBuild;
            tdb tdbVarI = nu2Var.s;
            p7i p7iVar = (p7i) tdbVarI.get(Long.valueOf(j));
            if (p7iVar != null) {
                Long lValueOf2 = Long.valueOf(j);
                LinkedHashMap linkedHashMapD0 = jk8.d0(p7iVar.c);
                if (iycVar != null) {
                    String str = iycVar.q;
                    Integer num = (Integer) linkedHashMapD0.get(str);
                    int iIntValue = (num != null ? num.intValue() : 0) - 1;
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    linkedHashMapD0.put(str, Integer.valueOf(iIntValue));
                }
                if (iycVar2 != null) {
                    String str2 = iycVar2.q;
                    Integer num2 = (Integer) linkedHashMapD0.get(str2);
                    linkedHashMapD0.put(str2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
                }
                int i6 = (iycVar2 != null ? i : 0) - (iycVar != null ? i : 0);
                int i7 = p7iVar.a + i6;
                if (i7 < 0) {
                    i7 = 0;
                }
                int i8 = p7iVar.b + i6;
                if (i8 < 0) {
                    i8 = 0;
                }
                tdbVarI = tdbVarI.i(lValueOf2, new p7i(i7, i8, linkedHashMapD0));
            }
            int i9 = i2;
            if (n5gVar.i(value, nu2.a(nu2Var, v2Var, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, tdbVarI, null, tdbVar, null, nu2Var.w.l(Long.valueOf(j)), null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -5505026, 2047))) {
                return;
            } else {
                i4 = i9;
            }
        }
    }

    public final xq2 k() {
        return ((qu2) this.l.getValue()).b;
    }

    public final void l() {
        p4g p4gVar = this.p;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.p = i53.A(e9e.r(this), null, null, new ou2(this, ja3Var, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(la3 la3Var) {
        uu2 uu2Var;
        Object acdVar;
        Object value;
        if (la3Var instanceof uu2) {
            uu2Var = (uu2) la3Var;
            int i = uu2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uu2Var.x = i - Integer.MIN_VALUE;
            } else {
                uu2Var = new uu2(this, la3Var);
            }
        } else {
            uu2Var = new uu2(this, la3Var);
        }
        Object objA = uu2Var.v;
        int i2 = uu2Var.x;
        n5g n5gVar = this.n;
        try {
            if (i2 == 0) {
                d26.N(objA);
                if (((nu2) n5gVar.getValue()).B == null) {
                    xq2 xq2VarK = k();
                    mr2 mr2Var = this.m;
                    uu2Var.x = 1;
                    objA = ((xq2) ((w1) xq2VarK).t).A(mr2Var, uu2Var);
                    jc3 jc3Var = jc3.q;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
            acdVar = (Integer) objA;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Integer num = (Integer) (acdVar instanceof acd ? null : acdVar);
        if (num != null) {
            int iIntValue = num.intValue();
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, new Integer(iIntValue), null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -134217729, 2047)));
        }
        return woi.a;
    }

    public final void n(it2 it2Var) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        nu2 nu2Var;
        Object value7;
        Object value8;
        Object value9;
        String str;
        Object value10;
        Object value11;
        Object value12;
        Object value13;
        Object value14;
        Object value15;
        Object value16;
        Object value17;
        Object value18;
        Object value19;
        Set setQ;
        Object value20;
        Object value21;
        boolean z = it2Var instanceof fs2;
        n5g n5gVar = this.n;
        if (z) {
            wq2 wq2Var = ((fs2) it2Var).a;
            if (wq2Var != ((nu2) n5gVar.getValue()).e) {
                do {
                    value21 = n5gVar.getValue();
                } while (!n5gVar.i(value21, nu2.a((nu2) value21, dvf.t, false, false, false, wq2Var, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -18, 2047)));
                l();
                return;
            }
            return;
        }
        ja3 ja3Var = null;
        if (it2Var instanceof es2) {
            String str2 = ((es2) it2Var).a;
            if (e77.i(str2, ((nu2) n5gVar.getValue()).f)) {
                return;
            }
            do {
                value20 = n5gVar.getValue();
            } while (!n5gVar.i(value20, nu2.a((nu2) value20, dvf.t, false, false, false, null, str2, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -34, 2047)));
            i53.A(e9e.r(this), null, null, new a0((byte) 25, ja3Var, (Object) this, (Object) str2), 3);
            l();
            return;
        }
        byte b = 1;
        if (!(it2Var instanceof ds2)) {
            if (it2Var.equals(ps2.a)) {
                nu2 nu2Var2 = (nu2) n5gVar.getValue();
                if (!nu2Var2.o || nu2Var2.c || nu2Var2.b) {
                    return;
                }
                this.p = i53.A(e9e.r(this), null, null, new p12(b, ja3Var, this, nu2Var2), 3);
                return;
            }
            if (it2Var.equals(ys2.a)) {
                l();
                return;
            }
            if (it2Var instanceof et2) {
                long j = ((et2) it2Var).a;
                if (((nu2) n5gVar.getValue()).r.containsKey(Long.valueOf(j))) {
                    h(j);
                    return;
                } else {
                    q(j, iyc.u);
                    return;
                }
            }
            if (it2Var instanceof zs2) {
                zs2 zs2Var = (zs2) it2Var;
                q(zs2Var.a, zs2Var.b);
                return;
            }
            if (it2Var instanceof ss2) {
                long j2 = ((ss2) it2Var).a;
                if (((xq2) ((w1) k()).t).E()) {
                    do {
                        value19 = n5gVar.getValue();
                    } while (!n5gVar.i(value19, nu2.a((nu2) value19, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, Long.valueOf(j2), null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -524289, 2047)));
                    p(j2);
                    return;
                }
                return;
            }
            if (it2Var.equals(ns2.a)) {
                do {
                    value18 = n5gVar.getValue();
                } while (!n5gVar.i(value18, nu2.a((nu2) value18, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -524289, 2047)));
                return;
            }
            if (it2Var instanceof xs2) {
                p(((xs2) it2Var).a);
                return;
            }
            if (it2Var instanceof qs2) {
                long j3 = ((qs2) it2Var).a;
                if (((nu2) n5gVar.getValue()).v.contains(Long.valueOf(j3)) || ((nu2) n5gVar.getValue()).u.containsKey(Long.valueOf(j3))) {
                    return;
                }
                i53.A(e9e.r(this), null, null, new vu2(this, j3, ja3Var, (byte) 0), 3);
                return;
            }
            if (it2Var instanceof gt2) {
                do {
                    value17 = n5gVar.getValue();
                } while (!n5gVar.i(value17, nu2.a((nu2) value17, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, ((gt2) it2Var).a, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -33554433, 2047)));
                return;
            }
            if (it2Var instanceof ht2) {
                do {
                    value16 = n5gVar.getValue();
                } while (!n5gVar.i(value16, nu2.a((nu2) value16, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, ((ht2) it2Var).a, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -67108865, 2047)));
                return;
            }
            if (it2Var.equals(rs2.a)) {
                do {
                    value15 = n5gVar.getValue();
                } while (!n5gVar.i(value15, nu2.a((nu2) value15, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, true, false, null, null, false, false, null, null, false, false, false, null, 0, -1073741825, 2047)));
                return;
            }
            if (it2Var.equals(ms2.a)) {
                do {
                    value14 = n5gVar.getValue();
                } while (!n5gVar.i(value14, nu2.a((nu2) value14, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1073741825, 2047)));
                return;
            }
            if (it2Var instanceof ts2) {
                do {
                    value13 = n5gVar.getValue();
                } while (!n5gVar.i(value13, nu2.a((nu2) value13, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, ((ts2) it2Var).a, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1342177281, 2047)));
                return;
            }
            if (it2Var.equals(us2.a)) {
                do {
                    value12 = n5gVar.getValue();
                } while (!n5gVar.i(value12, nu2.a((nu2) value12, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -268435457, 2047)));
                return;
            }
            if (it2Var.equals(ct2.a)) {
                nu2 nu2Var3 = (nu2) n5gVar.getValue();
                String string = xcg.y1(nu2Var3.z).toString();
                euh euhVar = nu2Var3.C;
                if ((string.length() == 0 && euhVar == null) || nu2Var3.F || ez1.F(nu2Var3.y, string, nu2Var3.A, euhVar)) {
                    return;
                }
                if (euhVar != null || zr2.a(((xq2) ((w1) k()).t).c0(), string)) {
                    i53.A(e9e.r(this), null, null, new ii(this, nu2Var3, string, euhVar, null, (byte) 2), 3);
                    return;
                } else {
                    do {
                        value11 = n5gVar.getValue();
                    } while (!n5gVar.i(value11, nu2.a((nu2) value11, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, "comment_min_words", null, false, false, null, null, false, false, false, null, 0, -1, 2046)));
                    return;
                }
            }
            if (it2Var instanceof bt2) {
                yth ythVar = ((bt2) it2Var).a;
                oei oeiVar = ythVar.m;
                if (oeiVar == null || (str = oeiVar.a) == null) {
                    return;
                }
                do {
                    value10 = n5gVar.getValue();
                } while (!n5gVar.i(value10, nu2.a((nu2) value10, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, new ip2(ythVar), lra.p("@", str, " "), false, null, null, false, false, false, null, null, false, false, null, null, true, true, false, null, 0, -385875969, 1855)));
                return;
            }
            if (it2Var instanceof at2) {
                yth ythVar2 = ((at2) it2Var).a;
                do {
                    value9 = n5gVar.getValue();
                } while (!n5gVar.i(value9, nu2.a((nu2) value9, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, new gp2(ythVar2), ythVar2.b, ythVar2.c, null, ythVar2.n, false, false, false, null, null, false, false, null, null, true, true, false, null, 0, -385875969, 1855)));
                return;
            }
            if (it2Var.equals(cs2.a)) {
                g();
                return;
            }
            if (it2Var instanceof ws2) {
                do {
                    value8 = n5gVar.getValue();
                } while (!n5gVar.i(value8, nu2.a((nu2) value8, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, Long.valueOf(((ws2) it2Var).a), false, false, null, null, false, false, false, null, 0, -1, 1981)));
                return;
            }
            if (it2Var.equals(ks2.a)) {
                i();
                return;
            }
            if (it2Var.equals(ls2.a)) {
                do {
                    value7 = n5gVar.getValue();
                } while (!n5gVar.i(value7, nu2.a((nu2) value7, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1, 2045)));
                return;
            }
            if (it2Var.equals(dt2.a)) {
                do {
                    value6 = n5gVar.getValue();
                    nu2Var = (nu2) value6;
                } while (!n5gVar.i(value6, nu2.a(nu2Var, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, !nu2Var.J, null, null, false, false, false, null, 0, -1, 2039)));
                return;
            }
            if (it2Var.equals(os2.a)) {
                do {
                    value5 = n5gVar.getValue();
                } while (!n5gVar.i(value5, nu2.a((nu2) value5, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1, 2046)));
                return;
            }
            if (it2Var.equals(js2.a)) {
                do {
                    value4 = n5gVar.getValue();
                } while (!n5gVar.i(value4, nu2.a((nu2) value4, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1, 1999)));
                return;
            }
            if (it2Var.equals(hs2.a)) {
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, nu2.a((nu2) value3, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1, 1983)));
                return;
            }
            if (e77.i(it2Var, gs2.a)) {
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nu2.a((nu2) value2, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1, 1919)));
                return;
            }
            if (it2Var instanceof vs2) {
                i53.A(e9e.r(this), null, null, new wu2(this, ((vs2) it2Var).a, false, null), 3);
                return;
            }
            if (it2Var instanceof bs2) {
                i53.A(e9e.r(this), null, null, new wu2(this, ((bs2) it2Var).a, true, null), 3);
                return;
            }
            if (e77.i(it2Var, as2.a)) {
                i53.A(e9e.r(this), null, null, new ou2(this, null, b), 3);
                return;
            }
            if (e77.i(it2Var, is2.a)) {
                this.r = null;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -1, 1535)));
                return;
            } else if (e77.i(it2Var, ft2.a)) {
                s();
                return;
            } else {
                qp3.c();
                return;
            }
        }
        br2 br2Var = ((ds2) it2Var).a;
        if (br2Var == ((nu2) n5gVar.getValue()).j) {
            return;
        }
        gr2 gr2Var = this.c;
        mr2 mr2Var = this.m;
        qu2 qu2Var = new qu2(br2Var, gr2Var.c(br2Var, mr2Var));
        n5g n5gVar2 = this.l;
        n5gVar2.getClass();
        n5gVar2.n(null, qu2Var);
        this.o.clear();
        while (true) {
            Object value22 = n5gVar.getValue();
            n5g n5gVar3 = n5gVar2;
            nu2 nu2Var4 = (nu2) value22;
            vdb vdbVar = vdb.v;
            vdbVar.getClass();
            vdbVar.getClass();
            vdbVar.getClass();
            deb debVar = deb.v;
            boolean zA = ((qu2) n5gVar3.getValue()).a();
            boolean z2 = ((qu2) n5gVar3.getValue()).a() && ((xq2) ((w1) k()).t).Y();
            boolean z3 = ((xq2) ((w1) k()).t).H() && !(this.b instanceof or2);
            boolean z4 = ((xq2) ((w1) k()).t).X() && ((setQ = ((xq2) ((w1) k()).t).q(mr2Var)) == null || !setQ.isEmpty());
            Set setQ2 = ((xq2) ((w1) k()).t).q(mr2Var);
            deb debVarM0 = setQ2 != null ? ayc.m0(setQ2) : null;
            mr2 mr2Var2 = mr2Var;
            br2 br2Var2 = br2Var;
            if (n5gVar.i(value22, nu2.a(nu2Var4, dvf.t, false, false, false, null, null, z3, z4, debVarM0, br2Var2, null, null, zA, 1, true, null, false, vdbVar, vdbVar, null, vdbVar, debVar, debVar, null, hp2.i, "", false, null, null, z2, false, false, null, null, false, false, null, null, false, false, false, null, 0, -2004775874, 2045))) {
                i53.A(e9e.r(this), null, null, new cr((byte) 7, ja3Var, this, br2Var2), 3);
                l();
                return;
            } else {
                br2Var = br2Var2;
                mr2Var = mr2Var2;
                n5gVar2 = n5gVar3;
            }
        }
    }

    public final void p(long j) {
        if (!((xq2) ((w1) k()).t).E() || ((nu2) this.n.getValue()).s.containsKey(Long.valueOf(j))) {
            return;
        }
        Long lValueOf = Long.valueOf(j);
        LinkedHashSet linkedHashSet = this.o;
        if (linkedHashSet.contains(lValueOf)) {
            return;
        }
        linkedHashSet.add(Long.valueOf(j));
        i53.A(e9e.r(this), null, null, new vu2(this, j, null, (byte) 1), 3);
    }

    public final void q(long j, iyc iycVar) {
        n5g n5gVar = this.n;
        if (((nu2) n5gVar.getValue()).w.contains(Long.valueOf(j))) {
            return;
        }
        if (!((xq2) ((w1) k()).t).E()) {
            iycVar = iyc.u;
        }
        iyc iycVar2 = iycVar;
        iyc iycVar3 = (iyc) ((nu2) n5gVar.getValue()).r.get(Long.valueOf(j));
        if (iycVar3 == iycVar2) {
            h(j);
        } else {
            i53.A(e9e.r(this), null, null, new av2(this, j, iycVar2, iycVar3, (ja3) null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012f A[Catch: Exception -> 0x0165, CancellationException -> 0x0166, TryCatch #2 {CancellationException -> 0x0166, Exception -> 0x0165, blocks: (B:15:0x002f, B:100:0x012b, B:102:0x012f, B:105:0x0137, B:20:0x003c, B:86:0x00ef, B:88:0x00f3, B:91:0x00fb, B:21:0x0041, B:75:0x00cf, B:77:0x00d3, B:22:0x0046, B:65:0x00b2, B:67:0x00b6, B:25:0x004e, B:27:0x0054, B:30:0x005b, B:56:0x0091, B:59:0x0098, B:63:0x00a2, B:69:0x00b9, B:73:0x00c1, B:80:0x00d7, B:83:0x00dd, B:93:0x0112, B:96:0x0118, B:107:0x015b, B:109:0x015f, B:110:0x0164, B:32:0x005f, B:34:0x0063, B:37:0x006a, B:40:0x0070, B:42:0x0074, B:45:0x007b, B:48:0x0081, B:50:0x0085, B:53:0x008b), top: B:115:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137 A[Catch: Exception -> 0x0165, CancellationException -> 0x0166, TryCatch #2 {CancellationException -> 0x0166, Exception -> 0x0165, blocks: (B:15:0x002f, B:100:0x012b, B:102:0x012f, B:105:0x0137, B:20:0x003c, B:86:0x00ef, B:88:0x00f3, B:91:0x00fb, B:21:0x0041, B:75:0x00cf, B:77:0x00d3, B:22:0x0046, B:65:0x00b2, B:67:0x00b6, B:25:0x004e, B:27:0x0054, B:30:0x005b, B:56:0x0091, B:59:0x0098, B:63:0x00a2, B:69:0x00b9, B:73:0x00c1, B:80:0x00d7, B:83:0x00dd, B:93:0x0112, B:96:0x0118, B:107:0x015b, B:109:0x015f, B:110:0x0164, B:32:0x005f, B:34:0x0063, B:37:0x006a, B:40:0x0070, B:42:0x0074, B:45:0x007b, B:48:0x0081, B:50:0x0085, B:53:0x008b), top: B:115:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3 A[Catch: Exception -> 0x0165, CancellationException -> 0x0166, TryCatch #2 {CancellationException -> 0x0166, Exception -> 0x0165, blocks: (B:15:0x002f, B:100:0x012b, B:102:0x012f, B:105:0x0137, B:20:0x003c, B:86:0x00ef, B:88:0x00f3, B:91:0x00fb, B:21:0x0041, B:75:0x00cf, B:77:0x00d3, B:22:0x0046, B:65:0x00b2, B:67:0x00b6, B:25:0x004e, B:27:0x0054, B:30:0x005b, B:56:0x0091, B:59:0x0098, B:63:0x00a2, B:69:0x00b9, B:73:0x00c1, B:80:0x00d7, B:83:0x00dd, B:93:0x0112, B:96:0x0118, B:107:0x015b, B:109:0x015f, B:110:0x0164, B:32:0x005f, B:34:0x0063, B:37:0x006a, B:40:0x0070, B:42:0x0074, B:45:0x007b, B:48:0x0081, B:50:0x0085, B:53:0x008b), top: B:115:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb A[Catch: Exception -> 0x0165, CancellationException -> 0x0166, TryCatch #2 {CancellationException -> 0x0166, Exception -> 0x0165, blocks: (B:15:0x002f, B:100:0x012b, B:102:0x012f, B:105:0x0137, B:20:0x003c, B:86:0x00ef, B:88:0x00f3, B:91:0x00fb, B:21:0x0041, B:75:0x00cf, B:77:0x00d3, B:22:0x0046, B:65:0x00b2, B:67:0x00b6, B:25:0x004e, B:27:0x0054, B:30:0x005b, B:56:0x0091, B:59:0x0098, B:63:0x00a2, B:69:0x00b9, B:73:0x00c1, B:80:0x00d7, B:83:0x00dd, B:93:0x0112, B:96:0x0118, B:107:0x015b, B:109:0x015f, B:110:0x0164, B:32:0x005f, B:34:0x0063, B:37:0x006a, B:40:0x0070, B:42:0x0074, B:45:0x007b, B:48:0x0081, B:50:0x0085, B:53:0x008b), top: B:115:0x0023 }] */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b0, code lost:
    
        if (r12 != r9) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00cd, code lost:
    
        if (r12 != r9) goto L75;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0137, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x00fb, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv2.r(la3):java.lang.Object");
    }

    public final void s() {
        su2 su2Var = this.r;
        if (su2Var == null) {
            return;
        }
        this.r = null;
        i53.A(e9e.r(this), null, null, new cr((byte) 8, null, su2Var, this), 3);
    }
}
