package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rd2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ rd2(m7a m7aVar, byte b) {
        this.q = b;
        this.t = m7aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        byte b2 = 4;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                m7aVar.f(new owe(4, (Boolean) obj2, str));
                return woiVar;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                m7aVar.f(new tx9(str2, (Boolean) obj2));
                return woiVar;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                m7aVar.f(new owe(4, (Boolean) obj2, str3));
                return woiVar;
            case 3:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                str4.getClass();
                str5.getClass();
                m7aVar.f(new sz7((String) null, str4, str5, 1));
                return woiVar;
            case 4:
                tge tgeVar = (tge) obj;
                gce gceVar = (gce) obj2;
                tgeVar.getClass();
                gceVar.getClass();
                switch (tgeVar.ordinal()) {
                    case 0:
                        break;
                    case 1:
                        m7aVar.f(new ekg(gceVar.name(), null, 6));
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        fge.x.getClass();
                        fge fgeVarJ = okb.j(tgeVar);
                        fgeVarJ.getClass();
                        m7aVar.f(new ige(fgeVarJ.name(), gceVar.name()));
                        break;
                    case 7:
                        m7aVar.f(new s3g(gceVar.name()));
                        break;
                    case 8:
                        m7aVar.f(new hja(gceVar.name()));
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                return woiVar;
            case 5:
                String str6 = (String) obj;
                str6.getClass();
                m7aVar.f(new xti(str6, (String) obj2));
                return woiVar;
            case 6:
                c1e c1eVar = (c1e) obj;
                c1eVar.getClass();
                m7aVar.f(new oyb(c1eVar, (String) obj2, (String) null, (wh9) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 508));
                return woiVar;
            case 7:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = uu5Var.i(m7aVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new zc2(m7aVar, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    aab.H((et5) objT, null, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zI2 = uu5Var2.i(m7aVar);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new zc2(m7aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zI3 = uu5Var2.i(m7aVar);
                    Object objT3 = uu5Var2.T();
                    if (zI3 || objT3 == jy1Var) {
                        objT3 = new dd2(m7aVar, b2);
                        uu5Var2.t0(objT3);
                    }
                    gt5 gt5Var = (gt5) objT3;
                    boolean zI4 = uu5Var2.i(m7aVar);
                    Object objT4 = uu5Var2.T();
                    if (zI4 || objT4 == jy1Var) {
                        objT4 = new dd2(m7aVar, (byte) 5);
                        uu5Var2.t0(objT4);
                    }
                    gq4.l(et5Var, gt5Var, (gt5) objT4, null, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zI5 = uu5Var3.i(m7aVar);
                    Object objT5 = uu5Var3.T();
                    if (zI5 || objT5 == jy1Var) {
                        objT5 = new od2(m7aVar, (byte) 16);
                        uu5Var3.t0(objT5);
                    }
                    ac.a((et5) objT5, null, uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }
}
