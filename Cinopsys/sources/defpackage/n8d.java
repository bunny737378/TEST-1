package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class n8d extends qf7 implements et5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n8d(Object obj, byte b) {
        super(0);
        this.t = b;
        this.u = obj;
    }

    @Override // defpackage.et5
    public final Object b() {
        long jI;
        byte b = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                rma rmaVar = (rma) ((e4a) obj).getValue();
                long j = rmaVar.a;
                return rmaVar;
            case 1:
                xk7 xk7VarH = ((ml7) obj).h();
                int iOrdinal = xk7VarH.t.ordinal();
                if (iOrdinal == 0) {
                    jI = xk7VarH.i() & 4294967295L;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    jI = xk7VarH.i() >> 32;
                }
                return Float.valueOf(((int) jI) * 0.05f);
            default:
                return ((h9d) obj).d();
        }
    }
}
