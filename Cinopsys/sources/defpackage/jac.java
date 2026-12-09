package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jac implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ jac(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        switch (this.q) {
            case 0:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 1:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 2:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 3:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 4:
                m0f m0fVar = (m0f) obj;
                m0fVar.getClass();
                return bjb.p("watchlist_", m0fVar.a);
            case 5:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 6:
                m0f m0fVar2 = (m0f) obj;
                m0fVar2.getClass();
                return bjb.p("watched_", m0fVar2.a);
            case 7:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 8:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 9:
                pk4 pk4Var = (pk4) obj;
                pk4Var.getClass();
                return bjb.p("dropped_show_", pk4Var.a);
            case 10:
                a1a a1aVar = (a1a) obj;
                a1aVar.getClass();
                return a1aVar.name();
            case 11:
                a1a a1aVar2 = (a1a) obj;
                a1aVar2.getClass();
                return a1aVar2.name();
            case 12:
                i1f i1fVar = (i1f) obj;
                i1fVar.getClass();
                return i1fVar.name();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                i1f i1fVar2 = (i1f) obj;
                i1fVar2.getClass();
                return i1fVar2.name();
            case 14:
                String str = (String) obj;
                str.getClass();
                int iIndexOf = ncc.a.indexOf(str);
                if (iIndexOf == -1) {
                    iIndexOf = Integer.MAX_VALUE;
                }
                return Integer.valueOf(iIndexOf);
            case 15:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 16:
                t3c t3cVar = (t3c) obj;
                t3cVar.getClass();
                return t3c.a(t3cVar, null, null, "", false, false, null, null, null, 251);
            case 17:
                t3c t3cVar2 = (t3c) obj;
                t3cVar2.getClass();
                i1g i1gVar = t3cVar2.b;
                i1g i1gVar2 = i1g.q;
                if (i1gVar == i1gVar2) {
                    i1gVar2 = i1g.t;
                }
                return t3c.a(t3cVar2, null, i1gVar2, null, false, false, null, null, null, 253);
            case 18:
                ((deb) obj).getClass();
                return deb.v;
            case 19:
                jwf jwfVar = (jwf) obj;
                jwfVar.getClass();
                return Boolean.valueOf(jwfVar.a() == null);
            case 20:
                jwf jwfVar2 = (jwf) obj;
                jwfVar2.getClass();
                return Integer.valueOf(jwfVar2.h());
            case 21:
                pk4 pk4Var2 = (pk4) obj;
                pk4Var2.getClass();
                return pk4Var2.p;
            case 22:
                lk4 lk4Var = (lk4) obj;
                lk4Var.getClass();
                return lk4Var.i;
            case 23:
                cw1 cw1Var = (cw1) obj;
                cw1Var.getClass();
                return cw1Var.c;
            case 24:
                jk4 jk4Var = (jk4) obj;
                jk4Var.getClass();
                return jk4Var.o;
            case 25:
                ev1 ev1Var = (ev1) obj;
                ev1Var.getClass();
                return ev1Var.c;
            case 26:
                ((String) obj).getClass();
                return lic.INSTANCE;
            case 27:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ayc.w(ujcVar);
                return woi.a;
            case 28:
                rnc rncVar = (rnc) obj;
                rncVar.getClass();
                return rnc.a(rncVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -16385, 4095);
            default:
                return false;
        }
    }
}
