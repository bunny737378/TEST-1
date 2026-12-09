package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ae8 implements id7 {
    public static final ae8 a = new ae8();
    public static final k9e b = zsk.j("LocalizationData", umb.E, new i9e[0]);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("LocalizationData can only be deserialized from JSON.");
        }
        wa7 wa7VarM = tmbVar.m();
        if (wa7VarM instanceof zb7) {
            zb7 zb7Var = (zb7) wa7VarM;
            if (zb7Var.f()) {
                String strD = zb7Var.d();
                strD.getClass();
                return new yd8(strD);
            }
        }
        return (zd8) tmbVar.d().a(vd8.Companion.serializer(), wa7VarM);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((zd8) obj).getClass();
        throw new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
