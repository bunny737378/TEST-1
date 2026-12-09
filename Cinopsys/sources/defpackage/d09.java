package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d09 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d09(boolean z, w7f w7fVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.y = z;
        this.z = w7fVar;
        this.A = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((d09) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.A;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new d09((p09) obj2, (w1) obj, this.y, ja3Var, (byte) 0);
            case 1:
                return new d09((kie) obj2, (wv0) obj, this.y, ja3Var, (byte) 1);
            default:
                return new d09(this.y, (w7f) obj2, (String) obj, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:101:0x027b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0282  */
    /* JADX WARN: Code duplicated, block: B:138:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:57:0x0153  */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x0204  */
    /* JADX WARN: Code duplicated, block: B:91:0x0225  */
    /* JADX WARN: Code duplicated, block: B:96:0x0232  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        xl5 xl5Var;
        yaf yafVar;
        Object objE;
        Object objA;
        pbd pbdVar;
        e4f e4fVar;
        iqf iqfVar;
        xaf xafVar;
        String str;
        Double d;
        List list;
        List list2;
        List list3;
        ArrayList arrayList;
        Iterator it;
        Double d2;
        Double d3;
        wkf wkfVar;
        wkf wkfVar2;
        String strH;
        wkf wkfVar3;
        pbd pbdVar2;
        ngf ngfVar;
        iqf iqfVar2;
        xaf xafVar2;
        String str2;
        Double d4;
        List list4;
        List list5;
        List list6;
        ArrayList arrayList2;
        Iterator it2;
        Double d5;
        Double d6;
        Object objE0;
        wkf wkfVar4;
        wkf wkfVar5;
        String strH2;
        wkf wkfVar6;
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                w1 w1Var = (w1) obj2;
                p09 p09Var = (p09) obj3;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    this.x = (byte) 1;
                    List list7 = p09.p;
                    if (p09Var.i(w1Var, z, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.x = (byte) 2;
                List list8 = p09.p;
                if (p09Var.k(w1Var, z, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 1:
                wv0 wv0Var = (wv0) obj2;
                kie kieVar = (kie) obj3;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    xv0 xv0Var = (xv0) jk8.R(wv0Var, kieVar.r);
                    this.x = (byte) 1;
                    if (xv0Var.a(this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (!z || (xl5Var = (xl5) kieVar.s.get(wv0Var)) == null) {
                    return woiVar;
                }
                this.x = (byte) 2;
                if (xl5Var.c(this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                w7f w7fVar = (w7f) obj3;
                fff fffVar = w7fVar.d;
                String str3 = (String) obj2;
                byte b4 = this.x;
                zaf zafVar = zaf.u;
                yaf yafVar2 = yaf.u;
                zaf zafVar2 = zaf.t;
                yaf yafVar3 = yaf.t;
                List list9 = mp4.q;
                if (b4 == 0) {
                    d26.N(obj);
                    m6f m6fVar = w7fVar.a;
                    if (z) {
                        this.x = (byte) 1;
                        objA = m6fVar.a(str3, null, this);
                        if (objA == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar = (pbd) objA;
                        if (pbdVar.a()) {
                            e4fVar = (e4f) pbdVar.d;
                            if (e4fVar != null) {
                                iqfVar = e4fVar.v;
                                xafVar = e4fVar.w;
                                str = e4fVar.b;
                                q8f q8fVar = q8f.a;
                                if (q8f.c(str3, xafVar, str)) {
                                    fffVar.getClass();
                                    String strD = fff.d(xafVar);
                                    String strA = wl6.a(e4fVar.a);
                                    Integer num = e4fVar.d;
                                    String strF = fff.f(e4fVar.q);
                                    String strY = c6e.Y(yafVar3, e4fVar.s, zafVar2);
                                    List listP = bn1.P(c6e.Y(yafVar2, e4fVar.t, zafVar));
                                    if (iqfVar != null) {
                                        d = null;
                                    } else {
                                        d = null;
                                    }
                                    z1d z1dVar = fmf.a;
                                    Integer numB = fmf.b(e4fVar.j);
                                    ea8 ea8VarB = fff.b(e4fVar.e);
                                    String strG = e4fVar.g();
                                    list = e4fVar.r;
                                    if (list == null) {
                                        list2 = list9;
                                    } else {
                                        list2 = list;
                                    }
                                    list3 = e4fVar.u;
                                    if (list3 != null) {
                                        list9 = list3;
                                    }
                                    arrayList = new ArrayList();
                                    it = list9.iterator();
                                    while (it.hasNext()) {
                                        strH = fff.h((aqf) it.next());
                                        if (strH != null) {
                                            arrayList.add(strH);
                                        }
                                    }
                                    String str4 = e4fVar.m;
                                    String strF2 = fff.f(e4fVar.c);
                                    String str5 = e4fVar.l;
                                    zi8 zi8VarA = fff.a(xafVar);
                                    if (iqfVar != null) {
                                        d2 = null;
                                    } else {
                                        d2 = null;
                                    }
                                    if (iqfVar != null) {
                                        d3 = null;
                                    } else {
                                        d3 = null;
                                    }
                                    return new nv9(strD, strA, num, strF, strY, listP, d, null, numB, ea8VarB, strG, list2, arrayList, str4, null, null, null, null, null, strF2, str5, zi8VarA, d2, d3, null, fff.j(e4fVar.A), fffVar.c(e4fVar.z), null, 150994944);
                                }
                                vm4.n(tb2.t("Simkl anime detail identity mismatch for ", str3, ": type=", str, " simkl="), xafVar.a);
                            } else {
                                ds.r("Simkl anime detail empty body");
                            }
                        } else {
                            w46.h(bjb.C(pbdVar.a, "Simkl anime detail failed: "));
                        }
                        return null;
                    }
                    this.x = (byte) 2;
                    bm2 bm2Var = m6fVar.a;
                    yafVar = yafVar3;
                    objE = bm2Var.e(qo6.b, "movies/{id}", new sq3(str3, null, (byte) 12), new s69(bm2Var, (byte) 24), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    pbdVar2 = (pbd) objE;
                    if (pbdVar2.a()) {
                        ngfVar = (ngf) pbdVar2.d;
                        if (ngfVar != null) {
                            iqfVar2 = ngfVar.n;
                            xafVar2 = ngfVar.o;
                            str2 = ngfVar.b;
                            q8f q8fVar2 = q8f.a;
                            if (q8f.b(str3, xafVar2, str2)) {
                                fffVar.getClass();
                                String strD2 = fff.d(xafVar2);
                                String strA2 = wl6.a(ngfVar.a);
                                Integer num2 = ngfVar.c;
                                String strF3 = fff.f(ngfVar.i);
                                String strY2 = c6e.Y(yafVar, ngfVar.k, zafVar2);
                                List listP2 = bn1.P(c6e.Y(yafVar2, ngfVar.l, zafVar));
                                if (iqfVar2 != null) {
                                    d4 = null;
                                } else {
                                    d4 = null;
                                }
                                z1d z1dVar2 = fmf.a;
                                Integer numB2 = fmf.b(ngfVar.e);
                                ea8 ea8VarB2 = fff.b(ngfVar.d);
                                String str6 = ngfVar.f;
                                list4 = ngfVar.j;
                                if (list4 == null) {
                                    list5 = list9;
                                } else {
                                    list5 = list4;
                                }
                                list6 = ngfVar.m;
                                if (list6 != null) {
                                    list9 = list6;
                                }
                                arrayList2 = new ArrayList();
                                it2 = list9.iterator();
                                while (it2.hasNext()) {
                                    strH2 = fff.h((aqf) it2.next());
                                    if (strH2 != null) {
                                        arrayList2.add(strH2);
                                    }
                                }
                                String str7 = ngfVar.g;
                                zi8 zi8VarA2 = fff.a(xafVar2);
                                if (iqfVar2 != null) {
                                    d5 = null;
                                } else {
                                    d5 = null;
                                }
                                if (iqfVar2 != null) {
                                    d6 = null;
                                } else {
                                    d6 = null;
                                }
                                nv9 nv9Var = new nv9(strD2, strA2, num2, strF3, strY2, listP2, d4, null, numB2, ea8VarB2, str6, list5, arrayList2, str7, null, null, null, null, null, null, null, zi8VarA2, d5, d6, null, fff.j(ngfVar.p), null, null, 219152384);
                                this.x = (byte) 3;
                                objE0 = w7fVar.e0(nv9Var, this);
                                if (objE0 == jc3Var) {
                                    return jc3Var;
                                }
                                return (nv9) objE0;
                            }
                            vm4.n(tb2.t("Simkl movie detail identity mismatch for ", str3, ": type=", str2, " simkl="), xafVar2.a);
                        } else {
                            ds.r("Simkl movie detail empty body");
                        }
                    } else {
                        w46.h(bjb.C(pbdVar2.a, "Simkl movie detail failed: "));
                    }
                    return null;
                }
                if (b4 == 1) {
                    d26.N(obj);
                    objA = obj;
                    pbdVar = (pbd) objA;
                    if (pbdVar.a()) {
                        e4fVar = (e4f) pbdVar.d;
                        if (e4fVar != null) {
                            iqfVar = e4fVar.v;
                            xafVar = e4fVar.w;
                            str = e4fVar.b;
                            q8f q8fVar3 = q8f.a;
                            if (q8f.c(str3, xafVar, str)) {
                                fffVar.getClass();
                                String strD3 = fff.d(xafVar);
                                String strA3 = wl6.a(e4fVar.a);
                                Integer num3 = e4fVar.d;
                                String strF4 = fff.f(e4fVar.q);
                                String strY3 = c6e.Y(yafVar3, e4fVar.s, zafVar2);
                                List listP3 = bn1.P(c6e.Y(yafVar2, e4fVar.t, zafVar));
                                if (iqfVar != null || (wkfVar3 = iqfVar.a) == null) {
                                    d = null;
                                } else {
                                    d = wkfVar3.a;
                                }
                                z1d z1dVar3 = fmf.a;
                                Integer numB3 = fmf.b(e4fVar.j);
                                ea8 ea8VarB3 = fff.b(e4fVar.e);
                                String strG2 = e4fVar.g();
                                list = e4fVar.r;
                                if (list == null) {
                                    list2 = list9;
                                } else {
                                    list2 = list;
                                }
                                list3 = e4fVar.u;
                                if (list3 != null) {
                                    list9 = list3;
                                }
                                arrayList = new ArrayList();
                                it = list9.iterator();
                                while (it.hasNext()) {
                                    strH = fff.h((aqf) it.next());
                                    if (strH != null) {
                                        arrayList.add(strH);
                                    }
                                }
                                String str8 = e4fVar.m;
                                String strF5 = fff.f(e4fVar.c);
                                String str9 = e4fVar.l;
                                zi8 zi8VarA3 = fff.a(xafVar);
                                if (iqfVar != null || (wkfVar2 = iqfVar.b) == null) {
                                    d2 = null;
                                } else {
                                    d2 = wkfVar2.a;
                                }
                                if (iqfVar != null || (wkfVar = iqfVar.c) == null) {
                                    d3 = null;
                                } else {
                                    d3 = wkfVar.a;
                                }
                                return new nv9(strD3, strA3, num3, strF4, strY3, listP3, d, null, numB3, ea8VarB3, strG2, list2, arrayList, str8, null, null, null, null, null, strF5, str9, zi8VarA3, d2, d3, null, fff.j(e4fVar.A), fffVar.c(e4fVar.z), null, 150994944);
                            }
                            vm4.n(tb2.t("Simkl anime detail identity mismatch for ", str3, ": type=", str, " simkl="), xafVar.a);
                        } else {
                            ds.r("Simkl anime detail empty body");
                        }
                    } else {
                        w46.h(bjb.C(pbdVar.a, "Simkl anime detail failed: "));
                    }
                } else if (b4 == 2) {
                    d26.N(obj);
                    objE = obj;
                    yafVar = yafVar3;
                    pbdVar2 = (pbd) objE;
                    if (pbdVar2.a()) {
                        ngfVar = (ngf) pbdVar2.d;
                        if (ngfVar != null) {
                            iqfVar2 = ngfVar.n;
                            xafVar2 = ngfVar.o;
                            str2 = ngfVar.b;
                            q8f q8fVar4 = q8f.a;
                            if (q8f.b(str3, xafVar2, str2)) {
                                fffVar.getClass();
                                String strD4 = fff.d(xafVar2);
                                String strA4 = wl6.a(ngfVar.a);
                                Integer num4 = ngfVar.c;
                                String strF6 = fff.f(ngfVar.i);
                                String strY4 = c6e.Y(yafVar, ngfVar.k, zafVar2);
                                List listP4 = bn1.P(c6e.Y(yafVar2, ngfVar.l, zafVar));
                                if (iqfVar2 != null || (wkfVar6 = iqfVar2.a) == null) {
                                    d4 = null;
                                } else {
                                    d4 = wkfVar6.a;
                                }
                                z1d z1dVar4 = fmf.a;
                                Integer numB4 = fmf.b(ngfVar.e);
                                ea8 ea8VarB4 = fff.b(ngfVar.d);
                                String str10 = ngfVar.f;
                                list4 = ngfVar.j;
                                if (list4 == null) {
                                    list5 = list9;
                                } else {
                                    list5 = list4;
                                }
                                list6 = ngfVar.m;
                                if (list6 != null) {
                                    list9 = list6;
                                }
                                arrayList2 = new ArrayList();
                                it2 = list9.iterator();
                                while (it2.hasNext()) {
                                    strH2 = fff.h((aqf) it2.next());
                                    if (strH2 != null) {
                                        arrayList2.add(strH2);
                                    }
                                }
                                String str11 = ngfVar.g;
                                zi8 zi8VarA4 = fff.a(xafVar2);
                                if (iqfVar2 != null || (wkfVar5 = iqfVar2.b) == null) {
                                    d5 = null;
                                } else {
                                    d5 = wkfVar5.a;
                                }
                                if (iqfVar2 != null || (wkfVar4 = iqfVar2.c) == null) {
                                    d6 = null;
                                } else {
                                    d6 = wkfVar4.a;
                                }
                                nv9 nv9Var2 = new nv9(strD4, strA4, num4, strF6, strY4, listP4, d4, null, numB4, ea8VarB4, str10, list5, arrayList2, str11, null, null, null, null, null, null, null, zi8VarA4, d5, d6, null, fff.j(ngfVar.p), null, null, 219152384);
                                this.x = (byte) 3;
                                objE0 = w7fVar.e0(nv9Var2, this);
                                if (objE0 == jc3Var) {
                                    return jc3Var;
                                }
                                return (nv9) objE0;
                            }
                            vm4.n(tb2.t("Simkl movie detail identity mismatch for ", str3, ": type=", str2, " simkl="), xafVar2.a);
                        } else {
                            ds.r("Simkl movie detail empty body");
                        }
                    } else {
                        w46.h(bjb.C(pbdVar2.a, "Simkl movie detail failed: "));
                    }
                } else {
                    if (b4 == 3) {
                        d26.N(obj);
                        objE0 = obj;
                        return (nv9) objE0;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d09(Object obj, Object obj2, boolean z, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.y = z;
    }
}
