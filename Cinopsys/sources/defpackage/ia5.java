package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class ia5 {
    public final vjk a;
    public final l7h b;
    public final ld8 c;
    public final nd3 d;
    public final hg7 e;
    public final n5g f;
    public final oyc g;
    public final oyc h;

    public ia5(vjk vjkVar, l7h l7hVar, ld8 ld8Var, nd3 nd3Var, hg7 hg7Var, hc3 hc3Var) {
        l7hVar.getClass();
        ld8Var.getClass();
        nd3Var.getClass();
        hg7Var.getClass();
        hc3Var.getClass();
        this.a = vjkVar;
        this.b = l7hVar;
        this.c = ld8Var;
        this.d = nd3Var;
        this.e = hg7Var;
        n5g n5gVarA = o5g.a(0);
        this.f = n5gVarA;
        ja3 ja3Var = null;
        ph5 ph5VarP = bv3.p(n5gVarA, nd3Var.c, hg7Var.f, new da5(this, null));
        jy1 jy1Var = nqe.a;
        oyc oycVarW = rn3.W(ph5VarP, hc3Var, jy1Var, null);
        this.g = oycVarW;
        this.h = rn3.W(new c83(oycVarW, l7hVar.b, new b9(3, ja3Var, (byte) 2), (byte) 1), hc3Var, jy1Var, null);
        i53.A(hc3Var, null, null, new ca5(this, ja3Var, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        ea5 ea5Var;
        m7h m7hVar;
        ia5 ia5Var;
        String str;
        Object objV;
        String str2;
        m7h m7hVar2;
        y95 y95VarG;
        ea8 ea8VarN;
        Object objV2;
        y95 y95Var;
        ea8 ea8Var;
        String str3;
        ea8 ea8Var2;
        String strQ1;
        Object acdVar;
        if (la3Var instanceof ea5) {
            ea5Var = (ea5) la3Var;
            int i = ea5Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ea5Var.A = i - Integer.MIN_VALUE;
            } else {
                ea5Var = new ea5(this, la3Var);
            }
        } else {
            ea5Var = new ea5(this, la3Var);
        }
        Object objW = ea5Var.y;
        int i2 = ea5Var.A;
        l7h l7hVar = this.b;
        int i3 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objW);
            oyc oycVar = l7hVar.b;
            mu4 mu4Var = new mu4(i3, ja3Var, (byte) 12);
            ea5Var.A = 1;
            objW = bf3.w(oycVar, mu4Var, ea5Var);
            if (objW != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objW);
        } else {
            if (i2 == 2) {
                ia5Var = (ia5) ea5Var.w;
                m7hVar = ea5Var.v;
                d26.N(objW);
                str = (String) objW;
                ba1 ba1Var = this.e.f;
                ea5Var.v = m7hVar;
                ea5Var.w = ia5Var;
                ea5Var.x = str;
                ea5Var.A = 3;
                objV = bf3.v(ba1Var, ea5Var);
                if (objV != jc3Var) {
                    objW = objV;
                    str2 = str;
                    m7hVar2 = m7hVar;
                    y95VarG = ia5Var.g(str2, (kb0) objW);
                    if (m7hVar2.f) {
                        gu3 gu3Var = gu3.a;
                        ea8VarN = gu3.N();
                        nwf nwfVar = l7hVar.g;
                        ea5Var.v = null;
                        ea5Var.w = y95VarG;
                        ea5Var.x = ea8VarN;
                        ea5Var.A = 4;
                        objV2 = bf3.v(nwfVar, ea5Var);
                        if (objV2 != jc3Var) {
                            y95Var = y95VarG;
                            ea8Var = ea8VarN;
                            objW = objV2;
                        }
                    }
                    return null;
                }
                return jc3Var;
            }
            if (i2 == 3) {
                str2 = (String) ea5Var.x;
                ia5Var = (ia5) ea5Var.w;
                m7hVar2 = ea5Var.v;
                d26.N(objW);
                y95VarG = ia5Var.g(str2, (kb0) objW);
                if (m7hVar2.f && y95VarG != null) {
                    gu3 gu3Var2 = gu3.a;
                    ea8VarN = gu3.N();
                    nwf nwfVar2 = l7hVar.g;
                    ea5Var.v = null;
                    ea5Var.w = y95VarG;
                    ea5Var.x = ea8VarN;
                    ea5Var.A = 4;
                    objV2 = bf3.v(nwfVar2, ea5Var);
                    if (objV2 != jc3Var) {
                        y95Var = y95VarG;
                        ea8Var = ea8VarN;
                        objW = objV2;
                    }
                    return jc3Var;
                }
                return null;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ea8Var = (ea8) ea5Var.x;
            y95Var = (y95) ea5Var.w;
            d26.N(objW);
        }
        str3 = (String) objW;
        if (str3 != null) {
            try {
                acdVar = ca8.b(ea8.Companion, xcg.t1(str3, '|'));
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            ea8Var2 = (ea8) acdVar;
        } else {
            ea8Var2 = null;
        }
        if (str3 != null) {
            strQ1 = xcg.q1('|', str3, "");
            if (strQ1.length() == 0) {
                strQ1 = null;
            }
        } else {
            strQ1 = null;
        }
        if (ea8Var2 != null || (ea8Var2.compareTo(ea8Var) <= 0 && (!ea8Var2.equals(ea8Var) || !e77.i(strQ1, y95Var.a)))) {
            return ea8Var + "|" + y95Var.a;
        }
        return null;
        m7h m7hVar3 = (m7h) objW;
        ba1 ba1Var2 = this.d.c;
        ea5Var.v = m7hVar3;
        ea5Var.w = this;
        ea5Var.A = 2;
        Object objV3 = bf3.v(ba1Var2, ea5Var);
        if (objV3 != jc3Var) {
            m7hVar = m7hVar3;
            objW = objV3;
            ia5Var = this;
            str = (String) objW;
            ba1 ba1Var3 = this.e.f;
            ea5Var.v = m7hVar;
            ea5Var.w = ia5Var;
            ea5Var.x = str;
            ea5Var.A = 3;
            objV = bf3.v(ba1Var3, ea5Var);
            if (objV != jc3Var) {
                objW = objV;
                str2 = str;
                m7hVar2 = m7hVar;
                y95VarG = ia5Var.g(str2, (kb0) objW);
                if (m7hVar2.f) {
                    gu3 gu3Var3 = gu3.a;
                    ea8VarN = gu3.N();
                    nwf nwfVar3 = l7hVar.g;
                    ea5Var.v = null;
                    ea5Var.w = y95VarG;
                    ea5Var.x = ea8VarN;
                    ea5Var.A = 4;
                    objV2 = bf3.v(nwfVar3, ea5Var);
                    if (objV2 != jc3Var) {
                        y95Var = y95VarG;
                        ea8Var = ea8VarN;
                        objW = objV2;
                        str3 = (String) objW;
                        if (str3 != null) {
                            acdVar = ca8.b(ea8.Companion, xcg.t1(str3, '|'));
                            if (acdVar instanceof acd) {
                                acdVar = null;
                            }
                            ea8Var2 = (ea8) acdVar;
                        } else {
                            ea8Var2 = null;
                        }
                        if (str3 != null) {
                            strQ1 = xcg.q1('|', str3, "");
                            if (strQ1.length() == 0) {
                                strQ1 = null;
                            }
                        } else {
                            strQ1 = null;
                        }
                        if (ea8Var2 != null) {
                        }
                        return ea8Var + "|" + y95Var.a;
                    }
                }
                return null;
            }
        }
        return jc3Var;
    }

    public final oyc b() {
        return this.h;
    }

    public final oyc c() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Object obj, gt5 gt5Var, la3 la3Var) {
        fa5 fa5Var;
        if (la3Var instanceof fa5) {
            fa5Var = (fa5) la3Var;
            int i = fa5Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                fa5Var.y = i - Integer.MIN_VALUE;
            } else {
                fa5Var = new fa5(this, la3Var);
            }
        } else {
            fa5Var = new fa5(this, la3Var);
        }
        Object obj2 = fa5Var.w;
        int i2 = fa5Var.y;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj3 = fa5Var.v;
                d26.N(obj2);
                return obj2;
            }
            d26.N(obj2);
            fa5Var.v = obj;
            fa5Var.y = 1;
            Object objJ = gt5Var.j(fa5Var);
            Object obj4 = jc3.q;
            return objJ == obj4 ? obj4 : objJ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            vc7 vc7Var = ef8.b;
            leg.g0("FestiveThemes", "festive opening: DataStore failed", e2);
            return obj;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var) {
        ga5 ga5Var;
        if (la3Var instanceof ga5) {
            ga5Var = (ga5) la3Var;
            int i = ga5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ga5Var.x = i - Integer.MIN_VALUE;
            } else {
                ga5Var = new ga5(this, la3Var);
            }
        } else {
            ga5Var = new ga5(this, la3Var);
        }
        Object obj = ga5Var.v;
        int i2 = ga5Var.x;
        ja3 ja3Var = null;
        Object obj2 = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return obj2;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        gt5 ha5Var = new ha5(this, ja3Var, (byte) 0);
        ga5Var.x = 1;
        Object objD = d(obj2, ha5Var, ga5Var);
        Object obj3 = jc3.q;
        return objD == obj3 ? obj3 : obj2;
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.f;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, Integer.valueOf(((Number) value).intValue() + 1)));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    public final y95 g(String str, kb0 kb0Var) {
        v85 v85Var;
        String str2;
        Long L;
        Object next;
        ve5 ve5VarD = ((oe5) this.a.q).h.d("festive_themes");
        r85 r85Var = null;
        a95 a95VarB = b95.b(ve5VarD.b == 0 ? null : ve5VarD.d());
        gu3 gu3Var = gu3.a;
        o37 o37VarE = q37.a.e();
        vah vahVarJ = gu3.J();
        String strX = v76.X(this.c, str);
        String str3 = kb0Var.t;
        o37VarE.getClass();
        if (a95VarB.a) {
            String upperCase = strX.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            s7 s7Var = new s7(new s7(new n75((byte) 8), (byte) 12), (byte) 11);
            List list = a95VarB.b;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ly1 ly1VarX = zr4.x((ba5) it.next(), vahVarJ);
                if (ly1VarX != null) {
                    arrayList.add(ly1VarX);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ly1 ly1Var = (ly1) obj;
                if (o37VarE.compareTo(ly1Var.b) >= 0 && o37VarE.compareTo(ly1Var.c) < 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                List list2 = ((ly1) obj2).a.g;
                if (!list2.isEmpty()) {
                    if (!list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            String upperCase2 = ((String) it2.next()).toUpperCase(Locale.ROOT);
                            upperCase2.getClass();
                            if (upperCase2.equals(upperCase)) {
                            }
                        }
                    }
                }
                arrayList3.add(obj2);
            }
            ly1 ly1Var2 = (ly1) ql2.c1(arrayList3, s7Var);
            if (ly1Var2 != null) {
                ba5 ba5Var = ly1Var2.a;
                ea8 ea8VarA = rn3.b0(o37VarE, vahVarJ).a();
                h95 h95Var = ba5Var.q;
                if (h95Var == null) {
                    v85Var = null;
                } else {
                    if (!h95Var.b.contains(ea8VarA.toString())) {
                        h95Var = null;
                    }
                    if (h95Var != null) {
                        Iterator it3 = v85.v.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (!((v85) next).q.equalsIgnoreCase(h95Var.a));
                        v85Var = (v85) next;
                    } else {
                        v85Var = null;
                    }
                }
                String str4 = ba5Var.a;
                Iterator it4 = ze0.s0(new String[]{str3, xcg.t1(xcg.t1(str3, '-'), '_'), "en"}).iterator();
                do {
                    if (!it4.hasNext()) {
                        str2 = null;
                        break;
                    }
                    str2 = (String) ba5Var.b.get((String) it4.next());
                    if (str2 == null || xcg.X0(str2)) {
                        str2 = null;
                    }
                } while (str2 == null);
                if (str2 == null) {
                    str2 = ba5Var.a;
                }
                String str5 = str2;
                o37 o37Var = ly1Var2.c;
                xw2 xw2Var = uk4.t;
                ea8 ea8VarA2 = rn3.b0(o37Var.b(bki.d0(1, yk4.SECONDS)), vahVarJ).a();
                u85 u85Var = ba5Var.i;
                if (u85Var != null && (L = zr4.L(u85Var.a)) != null) {
                    long jLongValue = L.longValue();
                    Long L2 = zr4.L(u85Var.b);
                    if (L2 != null) {
                        long jLongValue2 = L2.longValue();
                        if (ick.D(jLongValue, 4280427042L) >= 3.0d && ick.D(jLongValue2, 4294440951L) >= 3.0d) {
                            r85Var = new r85(new f4(jLongValue, ick.D(jLongValue, 4294967295L) >= ick.D(jLongValue, 4279900698L) ? 4294967295L : 4279900698L), new f4(jLongValue2, ick.D(jLongValue2, 4294967295L) >= ick.D(jLongValue2, 4279900698L) ? 4294967295L : 4279900698L));
                        }
                    }
                }
                r85 r85Var2 = r85Var;
                v85 v85Var2 = ly1Var2.d;
                m95 m95Var = ly1Var2.e;
                int iU = zsk.u(ba5Var.l, 0, 40);
                float fT = zsk.t(ba5Var.m, 0.0f, 180.0f);
                float fT2 = zsk.t(ba5Var.n, 0.0f, 1.0f);
                boolean z = ba5Var.o;
                List list3 = ba5Var.p;
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    Long L3 = zr4.L((String) it5.next());
                    if (L3 != null) {
                        arrayList4.add(L3);
                    }
                }
                return new y95(str4, str5, ea8VarA2, r85Var2, v85Var2, m95Var, iU, fT, fT2, z, ql2.q1(arrayList4, 8), v85Var);
            }
        }
        return null;
    }
}
