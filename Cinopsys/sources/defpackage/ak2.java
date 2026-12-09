package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ak2 implements p8a {
    public final /* synthetic */ e4a q;
    public final /* synthetic */ yj2 t;
    public final /* synthetic */ b4b u;

    public ak2(e4a e4aVar, yj2 yj2Var, b4b b4bVar) {
        this.q = e4aVar;
        this.t = yj2Var;
        this.u = b4bVar;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        yj2 yj2Var = this.t;
        if (fIntBitsToFloat <= 0.0f && (Float.intBitsToFloat((int) (j & 4294967295L)) <= 0.0f || yj2Var.c() <= 0.0f)) {
            return 0L;
        }
        return ((long) Float.floatToRawIntBits(yj2Var.e((Float.intBitsToFloat((int) (j & 4294967295L)) * 0.5f) + Float.intBitsToFloat(i2)))) & 4294967295L;
    }

    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) {
        yj2 yj2Var = this.t;
        if (yj2Var.a()) {
            this.u.i(yj2Var.d(qxi.e(j2) + qxi.e(j)));
            this.q.setValue(Boolean.TRUE);
        }
        return qxi.a(0L);
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        e4a e4aVar = this.q;
        if (((Boolean) e4aVar.getValue()).booleanValue() && i == 1) {
            e4aVar.setValue(Boolean.FALSE);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat == 0.0f) {
            return 0L;
        }
        float fE = this.t.e(fIntBitsToFloat);
        if (fIntBitsToFloat < 0.0f) {
            return ((long) Float.floatToRawIntBits(fE)) & 4294967295L;
        }
        return 0L;
    }
}
