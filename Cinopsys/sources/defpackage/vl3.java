package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vl3 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ vl3(am3 am3Var, boolean z, Date date, ou1 ou1Var, xzc xzcVar) {
        this.u = am3Var;
        this.t = z;
        this.v = date;
        this.w = ou1Var;
        this.x = xzcVar;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dd  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        pl3 pl3Var;
        ujc ujcVar;
        wjc wjcVar;
        ds4 ds4Var;
        long j;
        float fMax;
        byte b = this.q;
        boolean z = this.t;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                Date date = (Date) obj4;
                ou1 ou1Var = (ou1) obj3;
                xzc xzcVar = (xzc) obj2;
                ql3 ql3Var = (ql3) obj;
                ql3Var.getClass();
                ccd ccdVar = ql3Var.a;
                m64 m64Var = ((am3) obj5).f;
                if (!z || m64Var == null) {
                    if (ccdVar instanceof bcd) {
                        xzcVar.m((pl3) ((bcd) ccdVar).a);
                    } else if (ccdVar instanceof zbd) {
                        xzcVar.F((ujc) ((zbd) ccdVar).a());
                    } else {
                        qp3.c();
                    }
                    return woi.a;
                }
                xw2 xw2Var = uk4.t;
                long jL = v7h.L(date, new Date());
                boolean z2 = ccdVar instanceof bcd;
                if (z2) {
                    pl3Var = (pl3) ((bcd) ccdVar).a;
                } else if (ccdVar instanceof zbd) {
                    pl3Var = null;
                } else {
                    qp3.c();
                }
                if (z2) {
                    ujcVar = null;
                } else if (ccdVar instanceof zbd) {
                    ujcVar = (ujc) ((zbd) ccdVar).a();
                } else {
                    qp3.c();
                }
                yxi yxiVar = (pl3Var == null || (ds4Var = pl3Var.q) == null) ? null : ds4Var.t;
                Boolean bool = ql3Var.b;
                String strB = ujcVar != null ? ujcVar.q.b() : null;
                Integer numValueOf = (ujcVar == null || (wjcVar = ujcVar.q) == null) ? null : Integer.valueOf(wjcVar.a());
                ou1Var.getClass();
                m64Var.c(e64.GET_CUSTOMER_INFO_RESULT, zsk.F(jk8.S(new k3b("fetch_policy", ou1Var.name()), new k3b("verification_result", yxiVar != null ? yxiVar.name() : null), new k3b("had_unsynced_purchases_before", bool), new k3b("error_message", strB), new k3b("error_code", numValueOf), new k3b("response_time_millis", Long.valueOf(uk4.d(jL))))));
                if (ccdVar instanceof bcd) {
                    xzcVar.m((pl3) ((bcd) ccdVar).a);
                } else if (ccdVar instanceof zbd) {
                    xzcVar.F((ujc) ((zbd) ccdVar).a());
                } else {
                    qp3.c();
                }
                return woi.a;
                return null;
            default:
                uad uadVar = (uad) obj4;
                iz5 iz5Var = (iz5) obj3;
                sad sadVar = (sad) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                c96 c96Var = ((p86) obj5).t;
                long j2 = c96Var.u0;
                long j3 = c96Var.v0;
                long j4 = c96Var.t0;
                long jD = ysf.d(fFloatValue, j2);
                long j5 = rma.j(fFloatValue, j3);
                long jD2 = ysf.d(fFloatValue, j4);
                jy5 jy5Var = new jy5(fFloatValue, jD, j5, jD2);
                boolean Z = s06.Z(jD2);
                mp4 mp4Var = mp4.q;
                if (!Z || !s06.Z(jD)) {
                    return new w06(mp4Var, false);
                }
                jy5 jy5VarW0 = s06.w0(jy5Var);
                long j6 = jy5VarW0.c;
                long j7 = jy5VarW0.a;
                if (!s06.Z(j6) || !s06.Z(j7)) {
                    return new w06(mp4Var, false);
                }
                long jL2 = d26.L(c96Var.t0);
                p06 p06VarO = s06.o(uadVar, jy5VarW0);
                long j8 = p06VarO.e;
                float f = p06VarO.d;
                if (iz5Var == s06.a) {
                    j = j7;
                    fMax = Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j & 2147483647L))) / ysf.b(j6);
                } else {
                    j = j7;
                    fMax = sadVar.b;
                }
                long jL3 = zsk.l(p06VarO, fMax, iz5Var);
                int i = (int) (jL3 >> 32);
                if (z) {
                    return s06.m(d26.L(j), s06.T(f, j8), jL3, iz5Var.b);
                }
                long jL4 = d26.L(j);
                a57 a57Var = !bki.W(uadVar.l) ? null : new a57(jL2);
                s06.e(p06VarO, p06VarO.A);
                return s06.n(jL4, s06.T(f, j8), jL3, i > 0 && ((int) (jL3 & 4294967295L)) > 0 && iz5Var.b, a57Var);
        }
    }

    public /* synthetic */ vl3(p86 p86Var, uad uadVar, iz5 iz5Var, sad sadVar, boolean z, boolean z2) {
        this.u = p86Var;
        this.v = uadVar;
        this.w = iz5Var;
        this.x = sadVar;
        this.t = z;
    }
}
