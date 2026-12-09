package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s8d extends qf7 implements et5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ z8d u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s8d(z8d z8dVar, byte b) {
        super(0);
        this.t = b;
        this.u = z8dVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        int iB;
        long j;
        byte b = this.t;
        float f = 0.0f;
        z8d z8dVar = this.u;
        switch (b) {
            case 0:
                return Boolean.valueOf(z8dVar.k.getValue() != null);
            case 1:
                return z8dVar.a.k();
            case 2:
                bk7 bk7VarB = z8dVar.b();
                if (bk7VarB != null) {
                    vmb vmbVarK = z8dVar.a.k();
                    switch (vmbVarK.q) {
                        case 4:
                            iB = ck7.B(vmbVarK);
                            break;
                        default:
                            iB = ck7.B(vmbVarK);
                            break;
                    }
                    long jC = bk7VarB.c();
                    f = (iB - nsh.f(xg7.I((int) (jC >> 32), (int) (jC & 4294967295L)), z8dVar.d())) - 1.0f;
                }
                return Float.valueOf(f);
            default:
                bk7 bk7VarB2 = z8dVar.b();
                if (bk7VarB2 != null) {
                    long jC2 = bk7VarB2.c();
                    float f2 = nsh.f(xg7.I((int) (jC2 >> 32), (int) (jC2 & 4294967295L)), z8dVar.d());
                    long jA = bk7VarB2.a();
                    dsa dsaVarD = z8dVar.d();
                    dsaVarD.getClass();
                    int iOrdinal = dsaVarD.ordinal();
                    if (iOrdinal == 0) {
                        j = jA & 4294967295L;
                    } else {
                        if (iOrdinal != 1) {
                            qp3.c();
                            return null;
                        }
                        j = jA >> 32;
                    }
                    f = (f2 + ((int) j)) - 1.0f;
                }
                return Float.valueOf(f);
        }
    }
}
