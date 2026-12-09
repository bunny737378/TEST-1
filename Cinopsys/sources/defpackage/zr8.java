package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zr8 implements id7 {
    public static final zr8 a = new zr8();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("MdblistFlexibleCount")) {
            ds.i("Blank serial names are prohibited");
        } else {
            lg2 lg2Var = new lg2("MdblistFlexibleCount");
            b = new k9e("MdblistFlexibleCount", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
        }
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Integer numF;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        int iIntValue = 0;
        if (tmbVar == null) {
            return new yr8(0);
        }
        wa7 wa7VarM = tmbVar.m();
        if (wa7VarM instanceof zb7) {
            zb7 zb7Var = (zb7) wa7VarM;
            Integer numF2 = xa7.f(zb7Var);
            if (numF2 != null) {
                iIntValue = numF2.intValue();
            } else if (e77.i(xa7.d(zb7Var), Boolean.TRUE)) {
                iIntValue = 1;
            }
            return new yr8(iIntValue);
        }
        if (!(wa7VarM instanceof pb7)) {
            if (wa7VarM instanceof ja7) {
                return new yr8(((ja7) wa7VarM).q.size());
            }
            qp3.c();
            return null;
        }
        int iIntValue2 = 0;
        for (wa7 wa7Var : ((pb7) wa7VarM).q.values()) {
            zb7 zb7Var2 = wa7Var instanceof zb7 ? (zb7) wa7Var : null;
            iIntValue2 += (zb7Var2 == null || (numF = xa7.f(zb7Var2)) == null) ? 0 : numF.intValue();
        }
        return new yr8(iIntValue2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yr8 yr8Var = (yr8) obj;
        yr8Var.getClass();
        yp4Var.g(zb7.Companion.serializer(), xa7.a(Integer.valueOf(yr8Var.a)));
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
