package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bf2 implements p8a {
    public final /* synthetic */ em1 q;

    public bf2(em1 em1Var) {
        this.q = em1Var;
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        em1 em1Var = this.q;
        float f = em1Var.e;
        f4b f4bVar = em1Var.a;
        float f2 = f + fIntBitsToFloat;
        em1Var.e = f2;
        if (f2 > 50.0f) {
            f4bVar.setValue(Boolean.FALSE);
            em1Var.e = 0.0f;
            return 0L;
        }
        if (f2 >= -50.0f) {
            return 0L;
        }
        f4bVar.setValue(Boolean.TRUE);
        em1Var.e = 0.0f;
        return 0L;
    }
}
