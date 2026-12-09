package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x31 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kie t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ x31(kie kieVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = kieVar;
        this.u = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    r4h.b(ual.d0(R.string.settings_local_restore_confirm_message, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
                    boolean z = ((lhe) e4aVar.getValue()).Q0;
                    kie kieVar = this.t;
                    boolean zI = uu5Var.i(kieVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == a13.a) {
                        objT = new q31(kieVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    a7e.R(0, (gt5) objT, uu5Var, null, z);
                    uu5Var.r(true);
                }
                break;
            default:
                wv0 wv0Var = (wv0) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                wv0Var.getClass();
                if (!zBooleanValue) {
                    kie kieVar2 = this.t;
                    kieVar2.getClass();
                    i53.A(e9e.r(kieVar2), null, null, new lb1(false, (Object) kieVar2, (Object) wv0Var, (ja3) null, (byte) 11), 3);
                } else {
                    e4aVar.setValue(wv0Var);
                }
                break;
        }
        return woiVar;
    }
}
