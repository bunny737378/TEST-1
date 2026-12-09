package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pw implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ pw(qnc qncVar, snc sncVar, et5 et5Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 4;
        this.u = qncVar;
        this.v = sncVar;
        this.t = et5Var;
        this.w = e4aVar;
        this.x = e4aVar2;
        this.y = e4aVar3;
    }

    @Override // defpackage.et5
    public final Object b() {
        ArrayList arrayList;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.y;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.t;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                ((nnb) obj6).o((et5) obj5, (rnb) obj4, (String) obj3, (eh7) obj2, (w04) obj);
                return woiVar;
            case 1:
                et5 et5Var = (et5) obj5;
                et5 et5Var2 = (et5) obj4;
                x01 x01Var = (x01) obj3;
                e4a e4aVar = (e4a) obj2;
                e4a e4aVar2 = (e4a) obj;
                wv0 wv0Var = ((hw0) obj6).a;
                int iOrdinal = c6e.y0(((rkg) e4aVar.getValue()).a(wv0Var), wv0Var == ((rkg) e4aVar.getValue()).a, ((rkg) e4aVar.getValue()).b(wv0Var)).ordinal();
                if (iOrdinal == 0) {
                    et5Var.b();
                    et5Var2.b();
                } else if (iOrdinal == 1) {
                    e4aVar2.setValue(wv0Var);
                } else if (iOrdinal == 2) {
                    et5Var.b();
                    x01Var.e(wv0Var);
                } else if (iOrdinal != 3 && iOrdinal != 4) {
                    qp3.c();
                    return null;
                }
                return woiVar;
            case 2:
                List list = (List) obj6;
                deb debVar = (deb) obj5;
                String str = (String) ((e4a) obj4).getValue();
                t48 t48Var = (t48) ((e4a) obj3).getValue();
                String str2 = (String) ((e4a) obj2).getValue();
                r58 r58Var = (r58) ((e4a) obj).getValue();
                if (!xcg.X0(str)) {
                    String lowerCase = xcg.y1(str).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj7 : list) {
                        String lowerCase2 = ((za8) obj7).e.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (xcg.K0(lowerCase2, lowerCase, false)) {
                            arrayList2.add(obj7);
                        }
                    }
                    list = arrayList2;
                }
                int iOrdinal2 = t48Var.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        arrayList = new ArrayList();
                        for (Object obj8 : list) {
                            if (debVar.contains(((za8) obj8).b)) {
                                arrayList.add(obj8);
                            }
                        }
                    } else {
                        if (iOrdinal2 != 2) {
                            qp3.c();
                            return null;
                        }
                        arrayList = new ArrayList();
                        for (Object obj9 : list) {
                            if (!debVar.contains(((za8) obj9).b)) {
                                arrayList.add(obj9);
                            }
                        }
                    }
                    list = arrayList;
                }
                if (str2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj10 : list) {
                        if (e77.i(((za8) obj10).g, str2)) {
                            arrayList3.add(obj10);
                        }
                    }
                    list = arrayList3;
                }
                int iOrdinal3 = r58Var.ordinal();
                if (iOrdinal3 == 0) {
                    return ql2.n1(list, new pk5((byte) 17));
                }
                if (iOrdinal3 == 1) {
                    return ql2.n1(list, new pk5((byte) 18));
                }
                if (iOrdinal3 == 2) {
                    return ql2.n1(list, new pk5((byte) 19));
                }
                qp3.c();
                return null;
            case 3:
                qnc qncVar = (qnc) obj5;
                snc sncVar = (snc) obj4;
                e4a e4aVar3 = (e4a) obj3;
                e4a e4aVar4 = (e4a) obj2;
                e4a e4aVar5 = (e4a) obj;
                if (((rnc) obj6).b) {
                    e4aVar3.setValue(Boolean.valueOf(!((Boolean) e4aVar3.getValue()).booleanValue()));
                    Boolean bool = Boolean.FALSE;
                    e4aVar4.setValue(bool);
                    e4aVar5.setValue(bool);
                } else {
                    vbb.H0(qncVar, sncVar);
                }
                return woiVar;
            case 4:
                et5 et5Var3 = (et5) obj5;
                e4a e4aVar6 = (e4a) obj3;
                e4a e4aVar7 = (e4a) obj2;
                e4a e4aVar8 = (e4a) obj;
                if (vbb.t0((qnc) obj6, (snc) obj4, true)) {
                    roc.n(e4aVar6, true);
                    e4aVar7.setValue(Boolean.TRUE);
                    e4aVar8.setValue(Boolean.FALSE);
                } else {
                    et5Var3.b();
                }
                return woiVar;
            default:
                Context context = (Context) obj5;
                cte cteVar = (cte) obj3;
                vt5 vt5Var = (vt5) obj2;
                nx4 nx4Var = (nx4) obj;
                ((bze) obj6).V(cve.a);
                wv0 wv0Var2 = ((nxe) ((e4a) obj4).getValue()).e;
                context.getClass();
                wv0Var2.getClass();
                if (yy1.q0(wv0Var2)) {
                    ez1.P(context, c6e.v0(cteVar));
                } else {
                    vt5Var.g(cteVar.a, Integer.valueOf(nx4Var.e), Integer.valueOf(nx4Var.a));
                }
                return woiVar;
        }
    }

    public /* synthetic */ pw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
    }
}
