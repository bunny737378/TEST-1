package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ad2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ a6a t;
    public final /* synthetic */ m7a u;

    public /* synthetic */ ad2(m7a m7aVar, a6a a6aVar) {
        this.q = (byte) 0;
        this.u = m7aVar;
        this.t = a6aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                m7a m7aVar = this.u;
                a6a a6aVar = this.t;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                jy1 jy1Var = a13.a;
                byte b = 2;
                byte b2 = 1;
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = uu5Var.i(m7aVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new zc2(m7aVar, (byte) 22);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zI2 = uu5Var.i(a6aVar) | uu5Var.i(m7aVar);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new ad2(b2, a6aVar, m7aVar);
                        uu5Var.t0(objT2);
                    }
                    ut5 ut5Var = (ut5) objT2;
                    boolean zI3 = uu5Var.i(a6aVar) | uu5Var.i(m7aVar);
                    Object objT3 = uu5Var.T();
                    if (zI3 || objT3 == jy1Var) {
                        objT3 = new ad2(b, a6aVar, m7aVar);
                        uu5Var.t0(objT3);
                    }
                    ut5 ut5Var2 = (ut5) objT3;
                    boolean zI4 = uu5Var.i(m7aVar);
                    Object objT4 = uu5Var.T();
                    if (zI4 || objT4 == jy1Var) {
                        objT4 = new jd2(m7aVar, (byte) 0);
                        uu5Var.t0(objT4);
                    }
                    wt5 wt5Var = (wt5) objT4;
                    boolean zI5 = uu5Var.i(m7aVar);
                    Object objT5 = uu5Var.T();
                    if (zI5 || objT5 == jy1Var) {
                        un unVar = new un(1, m7aVar, m7a.class, "goTo", "goTo(Lcom/cinopsys/movieshows/ui/navigation/CinopsysKey;)V", 0, (byte) 9);
                        uu5Var.t0(unVar);
                        objT5 = unVar;
                    }
                    t94.b(et5Var, ut5Var, ut5Var2, wt5Var, (gt5) ((fu5) objT5), uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                break;
            case 1:
                a6a a6aVar2 = this.t;
                m7a m7aVar2 = this.u;
                String str = (String) obj;
                str.getClass();
                a6aVar2.f = ro.y;
                m7aVar2.f(new tx9(str, (Boolean) obj2));
                break;
            case 2:
                a6a a6aVar3 = this.t;
                m7a m7aVar3 = this.u;
                String str2 = (String) obj;
                str2.getClass();
                a6aVar3.f = ro.y;
                m7aVar3.f(new owe(4, (Boolean) obj2, str2));
                break;
            case 3:
                a6a a6aVar4 = this.t;
                m7a m7aVar4 = this.u;
                String str3 = (String) obj;
                str3.getClass();
                a6aVar4.f = ro.x;
                m7aVar4.f(new tx9(str3, (Boolean) obj2));
                break;
            case 4:
                a6a a6aVar5 = this.t;
                m7a m7aVar5 = this.u;
                String str4 = (String) obj;
                str4.getClass();
                a6aVar5.f = ro.x;
                m7aVar5.f(new owe(4, (Boolean) obj2, str4));
                break;
            case 5:
                a6a a6aVar6 = this.t;
                m7a m7aVar6 = this.u;
                String str5 = (String) obj;
                str5.getClass();
                a6aVar6.f = ro.w;
                m7aVar6.f(new tx9(str5, (Boolean) obj2));
                break;
            default:
                a6a a6aVar7 = this.t;
                m7a m7aVar7 = this.u;
                String str6 = (String) obj;
                str6.getClass();
                a6aVar7.f = ro.w;
                m7aVar7.f(new owe(4, (Boolean) obj2, str6));
                break;
        }
        return woi.a;
    }

    public /* synthetic */ ad2(byte b, a6a a6aVar, m7a m7aVar) {
        this.q = b;
        this.t = a6aVar;
        this.u = m7aVar;
    }
}
