package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d8c implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ d8c(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() {
        Object obj;
        et5 et5Var;
        Object value;
        Object value2;
        byte b = this.q;
        boolean z = false;
        byte b2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                w48 w48Var = (w48) obj3;
                w48Var.c.setValue((i38) obj2);
                w48Var.a(null);
                return woiVar;
            case 1:
                gt5 gt5Var = (gt5) obj3;
                int iOrdinal = ((u3c) obj2).ordinal();
                if (iOrdinal == 0) {
                    obj = h2c.a;
                } else if (iOrdinal == 1) {
                    obj = e2c.a;
                } else if (iOrdinal == 2) {
                    obj = u1c.a;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    obj = n2c.a;
                }
                gt5Var.j(obj);
                return woiVar;
            case 2:
                ((yec) obj3).B(new p2c((th9) obj2));
                return woiVar;
            case 3:
                ((yec) obj3).B(new m0c(((Integer) obj2).intValue()));
                return woiVar;
            case 4:
                ((yec) obj3).T = (dwg) obj2;
                return woiVar;
            case 5:
                return (th9) ql2.N0(((c4b) ((qx3) obj2).e.u).h(), (List) obj3);
            case 6:
                ((gt5) obj3).j((z2c) obj2);
                return woiVar;
            case 7:
                ((xzc) obj3).m((pl3) obj2);
                return woiVar;
            case 8:
                ujc ujcVar = (ujc) obj2;
                ((vic) obj3).a(ujcVar, ujcVar.q == wjc.PurchaseCancelledError);
                return woiVar;
            case 9:
                ((s78) obj3).a((ujc) ((zbd) ((bcd) obj2)).a, false);
                return woiVar;
            case 10:
                c4b c4bVar = (c4b) obj2;
                ((et5) obj3).b();
                c4bVar.i(c4bVar.h() + 1);
                return woiVar;
            case 11:
                qnc qncVar = (qnc) obj2;
                ((l76) obj3).a(0);
                qncVar.l.a(l52.a, e9e.r(qncVar));
                return woiVar;
            case 12:
                qmc qmcVar = (qmc) obj2;
                et5 et5Var2 = qmcVar.e;
                if (!(((ish) obj3) instanceof hsh) || (et5Var = qmcVar.g) == null) {
                    et5Var2.b();
                } else {
                    et5Var.b();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4a e4aVar = (e4a) obj2;
                if (((csc) e4aVar.getValue()).d((lrc) obj3).b() && !((csc) e4aVar.getValue()).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                ((msc) obj3).l(new drc((lrc) obj2));
                return woiVar;
            case 15:
                ((msc) obj3).l(new erc((src) obj2));
                return woiVar;
            case 16:
                ((gt5) obj3).j((iyc) obj2);
                return woiVar;
            case 17:
                return ((z1d) obj3).a(0, (String) obj2);
            case 18:
                ((e4a) obj2).setValue((eed) obj3);
                return woiVar;
            case 19:
                zld zldVar = (zld) ((cmd) obj2);
                String strValueOf = String.valueOf(zldVar.a.c.a);
                ixh ixhVar = zldVar.b;
                ((vt5) obj3).g(strValueOf, Integer.valueOf(ixhVar.a), Integer.valueOf(ixhVar.b));
                return woiVar;
            case 20:
                xld xldVar = (xld) obj3;
                et5 et5Var3 = (et5) obj2;
                et5Var3.getClass();
                n5g n5gVar = xldVar.f;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, rld.a((rld) value, null, null, null, null, true, false, null, 351)));
                i53.A(e9e.r(xldVar), null, null, new epc(b2, objArr == true ? 1 : 0, xldVar, et5Var3), 3);
                return woiVar;
            case 21:
                e4a e4aVar2 = (e4a) obj2;
                rab rabVar = (rab) e4aVar2.getValue();
                rab rabVar2 = ((sab) obj3).a;
                e4aVar2.setValue(rabVar != rabVar2 ? rabVar2 : null);
                return woiVar;
            case 22:
                e1g e1gVar = (e1g) obj3;
                xtd xtdVar = (xtd) obj2;
                if (e1gVar != null) {
                    ((e04) e1gVar).a();
                }
                xtdVar.f(fsd.a);
                return woiVar;
            case 23:
                ((gt5) obj3).j((sui) obj2);
                return woiVar;
            case 24:
                ((xtd) obj3).q = (dwg) obj2;
                return woiVar;
            case 25:
                ((gt5) obj3).j((ol2) obj2);
                return woiVar;
            case 26:
                z3e z3eVar = (z3e) obj3;
                ((e4a) obj2).setValue(Boolean.FALSE);
                n5g n5gVar2 = z3eVar.J;
                p2e p2eVar = (p2e) n5gVar2.getValue();
                if (p2eVar.P && !p2eVar.J && !p2eVar.Q.isEmpty()) {
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, p2e.a((p2e) value2, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, true, false, null, false, null, null, false, null, null, null, -1, 16367)));
                    i53.A(e9e.r(z3eVar), null, null, new y7a((byte) 11, objArr2 == true ? 1 : 0, z3eVar, p2eVar), 3);
                }
                return woiVar;
            case 27:
                ((mge) obj3).g.d.j((fge) obj2);
                return woiVar;
            case 28:
                ((kie) obj3).h(new ree(tl9.v));
                ((et5) obj2).b();
                return woiVar;
            default:
                ((e4a) obj2).setValue((wv0) obj3);
                return woiVar;
        }
    }
}
