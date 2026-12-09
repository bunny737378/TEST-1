package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wa implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ zz t;

    public /* synthetic */ wa(zz zzVar, byte b) {
        this.q = b;
        this.t = zzVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        pr9 pr9Var = pr9.q;
        zz zzVar = this.t;
        byte b2 = 0;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zG = uu5Var.g(zzVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new cb(zzVar, b2);
                        uu5Var.t0(objT);
                    }
                    fb.b(0, uu5Var, ick.Z(pr9Var, (gt5) objT));
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zG2 = uu5Var2.g(zzVar);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new cb(zzVar, (byte) 6);
                        uu5Var2.t0(objT2);
                    }
                    jb0.b(0, uu5Var2, ick.Z(pr9Var, (gt5) objT2));
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var3.i0(-1070916655);
                wl2 wl2Var = new wl2(wl2.c(0.3f, ((wl2) zzVar.getValue()).a));
                wl2 wl2Var2 = new wl2(wl2.c(0.15f, ((wl2) zzVar.getValue()).a));
                zk4 zk4Var = sl8.a;
                fv7 fv7Var = new fv7(bn1.O(wl2Var, wl2Var2, new wl2(((pl8) uu5Var3.k(zk4Var)).a.p), new wl2(((pl8) uu5Var3.k(zk4Var)).a.p)), null, 0L, 1150681088L);
                uu5Var3.r(false);
                return fv7Var;
            default:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zG3 = uu5Var4.g(zzVar);
                    Object objT3 = uu5Var4.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new cb(zzVar, (byte) 21);
                        uu5Var4.t0(objT3);
                    }
                    tne.d(0, uu5Var4, ick.Z(pr9Var, (gt5) objT3));
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
        }
    }
}
