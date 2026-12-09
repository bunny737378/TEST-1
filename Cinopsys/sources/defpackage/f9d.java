package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f9d extends qf7 implements et5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ do7 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f9d(do7 do7Var, byte b) {
        super(0);
        this.t = b;
        this.u = do7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        long jI;
        byte b = this.t;
        do7 do7Var = this.u;
        switch (b) {
            case 0:
                wn7 wn7VarH = do7Var.h();
                int iOrdinal = wn7VarH.r.ordinal();
                if (iOrdinal == 0) {
                    jI = wn7VarH.i() & 4294967295L;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    jI = wn7VarH.i() >> 32;
                }
                return Float.valueOf(((int) jI) * 0.05f);
            default:
                return do7Var.h().r;
        }
    }
}
