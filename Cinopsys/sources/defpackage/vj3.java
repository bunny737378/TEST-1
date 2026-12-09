package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vj3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ vj3(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                r58 r58Var = (r58) obj;
                r58Var.getClass();
                e4aVar.setValue(r58Var);
                return woiVar;
            case 1:
                String str = (String) obj;
                str.getClass();
                e4aVar.setValue(str);
                return woiVar;
            case 2:
                gj0 gj0Var = (gj0) obj;
                gj0Var.getClass();
                e4aVar.setValue(gj0Var.b.d);
                return woiVar;
            case 3:
                u4h u4hVar = (u4h) obj;
                u4hVar.getClass();
                e4aVar.setValue(Boolean.valueOf(u4hVar.b.f > 1));
                return woiVar;
            case 4:
                cf4 cf4Var = (cf4) obj;
                float f = cf4Var.q;
                e4aVar.setValue(cf4Var);
                return woiVar;
            case 5:
                y9h y9hVar = (y9h) obj;
                y9hVar.getClass();
                ((gt5) e4aVar.getValue()).j(new d34(y9hVar));
                return woiVar;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                ArrayList arrayList = vc8.j;
                e4aVar.setValue(ul8.r(str2));
                return woiVar;
            case 7:
                String str3 = (String) obj;
                str3.getClass();
                ArrayList arrayList2 = vc8.j;
                e4aVar.setValue(ul8.y(160, str3));
                return woiVar;
            case 8:
                String str4 = (String) obj;
                str4.getClass();
                ArrayList arrayList3 = vc8.j;
                e4aVar.setValue(ul8.y(30, str4));
                return woiVar;
            case 9:
                ti2 ti2Var = (ti2) obj;
                ti2Var.getClass();
                e4aVar.setValue(ti2Var);
                return woiVar;
            case 10:
                e4aVar.setValue((k3b) obj);
                return woiVar;
            case 11:
                Integer num = (Integer) obj;
                g75 g75Var = (g75) ql2.N0(num.intValue(), (mx6) e4aVar.getValue());
                return g75Var != null ? g75Var : num;
            case 12:
                String str5 = (String) obj;
                str5.getClass();
                e4aVar.setValue(str5);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                a57 a57Var = (a57) obj;
                long j = a57Var.a;
                e4aVar.setValue(a57Var);
                return woiVar;
            case 14:
                gj0 gj0Var2 = (gj0) obj;
                gj0Var2.getClass();
                if (ysf.a(((ysf) e4aVar.getValue()).a, 0L)) {
                    long jH = gj0Var2.a.h();
                    ysf ysfVar = jH != 9205357640488583168L ? new ysf(jH) : null;
                    e4aVar.setValue(new ysf(ysfVar != null ? ysfVar.a : 0L));
                }
                return woiVar;
            case 15:
                return ((k3b) ((List) e4aVar.getValue()).get(((Integer) obj).intValue())).q;
            case 16:
                Integer num2 = (Integer) obj;
                z68 z68Var = (z68) ql2.N0(num2.intValue(), (mx6) e4aVar.getValue());
                return z68Var != null ? z68Var : num2;
            case 17:
                pgb pgbVar = (pgb) obj;
                pgbVar.getClass();
                e4aVar.setValue(pgbVar);
                return woiVar;
            case 18:
                String str6 = (String) obj;
                str6.getClass();
                e4aVar.setValue(str6);
                return woiVar;
            case 19:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                e4aVar.setValue(bool);
                return woiVar;
            case 20:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                e4aVar.setValue(qh9Var);
                return woiVar;
            case 21:
                pgb pgbVar2 = (pgb) obj;
                pgbVar2.getClass();
                e4aVar.setValue(pgbVar2);
                return woiVar;
            case 22:
                String str7 = (String) obj;
                str7.getClass();
                e4aVar.setValue(str7);
                return woiVar;
            case 23:
                c4h c4hVar = (c4h) obj;
                c4hVar.getClass();
                e4aVar.setValue(c4hVar);
                return woiVar;
            case 24:
                pl2 pl2Var = (pl2) obj;
                pl2Var.getClass();
                e4aVar.setValue(pl2Var);
                return woiVar;
            case 25:
                pl2 pl2Var2 = (pl2) obj;
                pl2Var2.getClass();
                e4aVar.setValue(pl2Var2);
                return woiVar;
            case 26:
                pl2 pl2Var3 = (pl2) obj;
                pl2Var3.getClass();
                ((ut5) e4aVar.getValue()).p(nxb.g(uyb.q, pl2Var3), null);
                return woiVar;
            case 27:
                pl2 pl2Var4 = (pl2) obj;
                pl2Var4.getClass();
                ((ut5) e4aVar.getValue()).p(nxb.g(uyb.t, pl2Var4), null);
                return woiVar;
            case 28:
                String str8 = (String) obj;
                str8.getClass();
                ((vt5) e4aVar.getValue()).g(str8, null, null);
                return woiVar;
            default:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                e4aVar.setValue(za8Var);
                return woiVar;
        }
    }
}
