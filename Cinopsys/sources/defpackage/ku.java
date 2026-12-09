package defpackage;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ku implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ku(qnc qncVar, snc sncVar, et5 et5Var, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 4;
        this.t = qncVar;
        this.v = sncVar;
        this.u = et5Var;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    @Override // defpackage.et5
    public final Object b() {
        String strB;
        int iOrdinal;
        Object obj = null;
        switch (this.q) {
            case 0:
                ((y64) this.t).g((et5) this.u, (v64) this.v, (eh7) this.w, (w04) this.x);
                return woi.a;
            case 1:
                eg egVar = (eg) this.t;
                a6a a6aVar = (a6a) this.u;
                gt5 gt5Var = (gt5) this.v;
                wt5 wt5Var = (wt5) this.w;
                gt5 gt5Var2 = (gt5) this.x;
                gg ggVar = egVar.c;
                String str = egVar.d;
                int iOrdinal2 = ggVar.ordinal();
                if (iOrdinal2 == 0) {
                    rh9.a(a6aVar, egVar.d, wh9.t, egVar.f, false, egVar.g, egVar.h, egVar.i, null, null, null, null, null, null, null, null, egVar.e, null, null, false, 491400);
                    gt5Var.j(str);
                } else if (iOrdinal2 == 1) {
                    rh9.a(a6aVar, egVar.d, wh9.u, egVar.f, false, egVar.g, egVar.h, egVar.i, null, null, null, null, null, null, null, null, egVar.e, null, null, false, 491400);
                    gt5Var2.j(str);
                } else {
                    if (iOrdinal2 != 2) {
                        qp3.c();
                        return null;
                    }
                    Integer num = egVar.j;
                    Integer num2 = egVar.k;
                    if (num != null && num2 != null) {
                        wt5Var.n(str, num, num2, egVar.e);
                    }
                }
                return woi.a;
            case 2:
                vkc vkcVar = (vkc) this.t;
                Date date = (Date) this.u;
                Set set = (Set) this.v;
                ujc ujcVar = (ujc) this.w;
                j27 j27Var = (j27) this.x;
                vkcVar.p(date, set, set, ujcVar);
                ((o69) ((oj8) j27Var.u).u).j(ujcVar);
                return woi.a;
            case 3:
                rnc rncVar = (rnc) this.t;
                qnc qncVar = (qnc) this.u;
                snc sncVar = (snc) this.v;
                e4a e4aVar = (e4a) this.w;
                e4a e4aVar2 = (e4a) this.x;
                if (rncVar.b) {
                    e4aVar.setValue(Boolean.TRUE);
                    e4aVar2.setValue(Boolean.FALSE);
                } else {
                    vbb.G0(qncVar, sncVar);
                }
                return woi.a;
            case 4:
                qnc qncVar2 = (qnc) this.t;
                snc sncVar2 = (snc) this.v;
                et5 et5Var = (et5) this.u;
                e4a e4aVar3 = (e4a) this.w;
                e4a e4aVar4 = (e4a) this.x;
                if (vbb.t0(qncVar2, sncVar2, true)) {
                    Boolean bool = Boolean.TRUE;
                    e4aVar3.setValue(bool);
                    e4aVar4.setValue(bool);
                } else {
                    et5Var.b();
                }
                return woi.a;
            case 5:
                poh pohVar = (poh) this.t;
                String str2 = (String) this.u;
                gt5 gt5Var3 = (gt5) this.v;
                gt5 gt5Var4 = (gt5) this.w;
                String str3 = (String) this.x;
                if (pohVar == null || str2 == null) {
                    gt5Var4.j(str3);
                } else {
                    gt5Var3.j(str2);
                }
                return woi.a;
            case 6:
                e4a e4aVar5 = (e4a) this.t;
                rah rahVar = (rah) this.u;
                e4a e4aVar6 = (e4a) this.v;
                e4a e4aVar7 = (e4a) this.w;
                e4a e4aVar8 = (e4a) this.x;
                Long l = (Long) e4aVar5.getValue();
                if (l != null) {
                    long jLongValue = l.longValue();
                    gu3 gu3Var = gu3.a;
                    int iH = rahVar.u.h();
                    int iH2 = rahVar.v.h();
                    o37 o37Var = o37.u;
                    ea8 ea8VarA = rn3.b0(rn3.z(jLongValue), vah.b).a();
                    LocalDate localDate = ea8VarA.q;
                    String string = rn3.a0(new oa8(localDate.getYear(), gk7.x(ea8VarA.c()), localDate.getDayOfMonth(), iH, iH2), gu3.J()).toString();
                    String strH = gu3.h(rn3.b0(rn3.z(jLongValue), bf3.o()).a(), gu3.v());
                    int iH3 = rahVar.u.h();
                    int iH4 = rahVar.v.h();
                    String str4 = gu3.c ? "HH:mm" : "h:mm a";
                    gu3.b.getClass();
                    String str5 = LocalTime.of(iH3, iH4).format(DateTimeFormatter.ofPattern(str4, hu.b));
                    str5.getClass();
                    b1j b1jVar = new b1j(string, strH, str5);
                    e4aVar6.setValue(b1jVar);
                    e4aVar7.setValue(b1jVar);
                    e4aVar8.setValue(Boolean.FALSE);
                }
                return woi.a;
            default:
                nk8 nk8Var = (nk8) this.t;
                boolean[] zArr = (boolean[]) this.u;
                vt5 vt5Var = (vt5) this.v;
                e4a e4aVar9 = (e4a) this.w;
                e4a e4aVar10 = (e4a) this.x;
                boolean z = ((f1j) e4aVar9.getValue()) instanceof d1j;
                f1j f1jVar = (f1j) e4aVar9.getValue();
                if (f1jVar instanceof c1j) {
                    gu3 gu3Var2 = gu3.a;
                    strB = gu3.B();
                } else if (f1jVar instanceof d1j) {
                    strB = ((d1j) f1jVar).a;
                } else if (f1jVar instanceof b1j) {
                    strB = ((b1j) f1jVar).a;
                } else {
                    if (!(f1jVar instanceof e1j)) {
                        qp3.c();
                        return null;
                    }
                    strB = "unknown";
                }
                if (nk8Var != null && (iOrdinal = ((cpd) e4aVar10.getValue()).ordinal()) != 0) {
                    if (iOrdinal == 1) {
                        obj = pk8.a;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        obj = ok8.a;
                    }
                }
                zArr[0] = true;
                vt5Var.g(strB, Boolean.valueOf(z), obj);
                return woi.a;
        }
    }

    public /* synthetic */ ku(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }
}
