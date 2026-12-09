package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rh1 implements gt5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ String u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ rh1(ki1 ki1Var, p46 p46Var, k9d k9dVar, String str, Boolean bool, boolean z, Activity activity) {
        this.v = ki1Var;
        this.w = p46Var;
        this.x = k9dVar;
        this.u = str;
        this.y = bool;
        this.t = z;
        this.z = activity;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x032d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0342  */
    /* JADX WARN: Code duplicated, block: B:120:0x0347  */
    /* JADX WARN: Code duplicated, block: B:121:0x0352  */
    /* JADX WARN: Code duplicated, block: B:123:0x035c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0370  */
    /* JADX WARN: Code duplicated, block: B:125:0x037b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0385  */
    /* JADX WARN: Code duplicated, block: B:128:0x0399  */
    /* JADX WARN: Code duplicated, block: B:130:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:135:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x03df  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:141:0x040d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0418  */
    /* JADX WARN: Code duplicated, block: B:144:0x0422  */
    /* JADX WARN: Code duplicated, block: B:145:0x0432  */
    /* JADX WARN: Code duplicated, block: B:147:0x043c  */
    /* JADX WARN: Code duplicated, block: B:148:0x044f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0459  */
    /* JADX WARN: Code duplicated, block: B:151:0x046c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0476  */
    /* JADX WARN: Code duplicated, block: B:154:0x0480  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        bcd bcdVar;
        byte b;
        qe8 qe8Var;
        ec ecVar;
        se8 se8Var;
        String strL;
        String str;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        ArrayList arrayList;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        boolean z2;
        jtb jtbVar;
        ArrayList arrayList2;
        itb itbVar;
        List list;
        byte b2 = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        String str2 = this.u;
        Object obj5 = this.w;
        Object obj6 = this.v;
        boolean z3 = this.t;
        byte b3 = 5;
        switch (b2) {
            case 0:
                ki1 ki1Var = (ki1) obj6;
                p46 p46Var = (p46) obj5;
                k9d k9dVar = (k9d) obj4;
                Boolean bool = (Boolean) obj3;
                Activity activity = (Activity) obj2;
                ujc ujcVar = (ujc) obj;
                if (ujcVar != null) {
                    p26 p26VarK = ki1Var.k();
                    if (p26VarK == null) {
                        return woiVar;
                    }
                    p26VarK.t(ujcVar);
                    return woiVar;
                }
                if (!(p46Var instanceof n46)) {
                    if (p46Var instanceof o46) {
                        o46 o46Var = (o46) p46Var;
                        ArrayList arrayList3 = new ArrayList();
                        oj8 oj8VarA = eh1.a();
                        oj8VarA.I0(o46Var.e());
                        oj8VarA.K0(o46Var.d());
                        arrayList3.add(oj8VarA.g0());
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                        int size = arrayList4.size();
                        int i = 0;
                        while (i < size) {
                            Object obj7 = arrayList4.get(i);
                            i++;
                            o46 o46Var2 = (o46) obj7;
                            oj8 oj8VarA2 = eh1.a();
                            oj8VarA2.I0(o46Var2.e());
                            oj8VarA2.K0(o46Var2.d());
                            arrayList5.add(oj8VarA2.g0());
                        }
                        arrayList3.addAll(arrayList5);
                        dh1 dh1VarA = fh1.a();
                        dh1VarA.e(arrayList3);
                        if (k9dVar != null) {
                            String str3 = k9dVar.a.w;
                            l9d l9dVar = k9dVar.b;
                            rag ragVarB = tag.b(l9dVar);
                            if (ragVarB != null) {
                                b = ((uag) jk8.R(ragVarB, tag.a)).a;
                            } else {
                                if (l9dVar != null) {
                                    Log.e("[Purchases] - ERROR", "Got unidentified replacement mode");
                                }
                                b = 0;
                            }
                            if (TextUtils.isEmpty(str3)) {
                                ds.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                            } else {
                                m mVar = new m();
                                mVar.c = str3;
                                mVar.b = b;
                                dh1VarA.d = mVar;
                            }
                        }
                        if (z3) {
                            dh1VarA.b = ual.c0(str2);
                        }
                        if (bool != null) {
                            dh1VarA.a = bool.booleanValue();
                        }
                        bcdVar = new bcd(dh1VarA.a());
                    } else {
                        qp3.c();
                    }
                    return null;
                }
                oj8 oj8Var = new oj8((byte) 5, false);
                oj8Var.K0(((n46) p46Var).b);
                eh1 eh1VarG0 = oj8Var.g0();
                dh1 dh1VarA2 = fh1.a();
                dh1VarA2.e(bn1.N(eh1VarG0));
                dh1VarA2.b = ual.c0(str2);
                if (bool != null) {
                    dh1VarA2.a = bool.booleanValue();
                }
                bcdVar = new bcd(dh1VarA2.a());
                String str4 = (k9dVar == null || (list = k9dVar.a.t) == null) ? null : (String) ql2.M0(list);
                m64 m64Var = ki1Var.y;
                if (m64Var == null) {
                    fh1 fh1Var = (fh1) bcdVar.a;
                    if (activity.getIntent() == null) {
                        qe8Var = qe8.WARNING;
                        ecVar = new ec(qe8Var, (byte) 7);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                    str = (String) ecVar.b();
                                    Log.d(strL, str);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                    str = (String) ecVar.b();
                                    Log.d(strL, str);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                    str = (String) ecVar.b();
                                    Log.d(strL, str);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                    str = (String) ecVar.b();
                                    Log.d(strL, str);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                    }
                    ki1Var.D(new qh1(ki1Var, (byte) 1), new z(activity, fh1Var, (byte) 28));
                    return woiVar;
                }
                o46 o46Var3 = p46Var instanceof o46 ? (o46) p46Var : null;
                if (o46Var3 == null || (jtbVar = o46Var3.c) == null || (arrayList2 = jtbVar.j) == null) {
                    arrayList = null;
                } else {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    do {
                        if (i2 < size2) {
                            Object obj8 = arrayList2.get(i2);
                            i2++;
                            itbVar = (itb) obj8;
                        } else {
                            vbd.m("Collection contains no element matching the predicate.");
                        }
                    } while (!e77.i(itbVar.c, o46Var3.d));
                    arrayList = itbVar.d.b;
                }
                if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        z2 = false;
                    } else {
                        int size3 = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size3) {
                                Object obj9 = arrayList.get(i3);
                                i3++;
                                if (((gtb) obj9).b == 0) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z2);
                } else {
                    boolValueOf = null;
                }
                if (arrayList != null) {
                    List listH0 = ql2.H0(arrayList);
                    if (listH0.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it = listH0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                            } else if (((gtb) it.next()).b > 0) {
                                z = true;
                            }
                        }
                    }
                    boolValueOf2 = Boolean.valueOf(z);
                } else {
                    boolValueOf2 = null;
                }
                String strA = p46Var.a();
                strA.getClass();
                m64Var.c(e64.GOOGLE_PURCHASE_STARTED, zsk.F(jk8.S(new k3b("product_id", strA), new k3b("old_product_id", str4), new k3b("has_intro_trial", boolValueOf), new k3b("has_intro_price", boolValueOf2))));
                fh1 fh1Var2 = (fh1) bcdVar.a;
                if (activity.getIntent() == null) {
                    qe8Var = qe8.WARNING;
                    ecVar = new ec(qe8Var, (byte) 7);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str = (String) ecVar.b();
                                Log.d(strL, str);
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ecVar.b());
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                }
                ki1Var.D(new qh1(ki1Var, (byte) 1), new z(activity, fh1Var2, (byte) 28));
                return woiVar;
                return null;
            case 1:
                xqe xqeVar = (xqe) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                et5 et5Var = (et5) obj3;
                hc3 hc3Var = (hc3) obj2;
                l8e l8eVar = (l8e) obj;
                if (z3) {
                    j8e.b(l8eVar, str2, new ga(et5Var, (byte) 6));
                    if (xqeVar.d() == yqe.u) {
                        l8eVar.b(u7e.t, new k4(str5, new u01(xqeVar, hc3Var, xqeVar, (byte) 3)));
                    } else if (xqeVar.e()) {
                        l8eVar.b(u7e.u, new k4(str6, new km1(xqeVar, hc3Var)));
                    }
                }
                return woiVar;
            default:
                h38 h38Var = (h38) obj6;
                List list2 = (List) obj5;
                et5 et5Var2 = (et5) obj4;
                e4a e4aVar = (e4a) obj3;
                gt5 gt5Var = (gt5) obj2;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7.s0(nk7Var, null, new rw7((byte) 13), pyk.B, 5);
                if (z3) {
                    nk7.s0(nk7Var, null, new rw7((byte) 15), new cz2(44497534, true, new df2(str2, (byte) 8)), 5);
                }
                boolean z4 = h38Var.b;
                Collection collection = h38Var.e;
                if (z4) {
                    nk7.s0(nk7Var, null, new rw7((byte) 16), pyk.C, 5);
                } else if (h38Var.c) {
                    nk7.s0(nk7Var, null, new rw7((byte) 17), new cz2(-381634044, true, new k21(et5Var2, b3)), 5);
                } else {
                    k0 k0Var = (k0) collection;
                    if (!k0Var.isEmpty()) {
                        nk7.s0(nk7Var, null, new rw7((byte) 11), pyk.F, 5);
                        if (k0Var.b() > 12) {
                            nk7.s0(nk7Var, null, new rw7((byte) 12), new cz2(-248535425, true, new wb(e4aVar, (byte) 4)), 5);
                        }
                        nk7Var.t0(list2.size(), new gl5(new rw7((byte) 14), list2, (byte) 15), null, new h6(list2, (byte) 26), new cz2(-1117249557, true, new u21(list2, gt5Var, (byte) 5)));
                    } else if (h38Var.d && !z3) {
                        nk7.s0(nk7Var, null, new rw7((byte) 10), pyk.E, 5);
                    }
                }
                return woiVar;
        }
    }

    public /* synthetic */ rh1(et5 et5Var, gt5 gt5Var, h38 h38Var, e4a e4aVar, String str, List list, boolean z) {
        this.t = z;
        this.v = h38Var;
        this.w = list;
        this.u = str;
        this.x = et5Var;
        this.y = e4aVar;
        this.z = gt5Var;
    }

    public /* synthetic */ rh1(boolean z, xqe xqeVar, String str, String str2, String str3, et5 et5Var, hc3 hc3Var) {
        this.t = z;
        this.v = xqeVar;
        this.u = str;
        this.w = str2;
        this.x = str3;
        this.y = et5Var;
        this.z = hc3Var;
    }
}
