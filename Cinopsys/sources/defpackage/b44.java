package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b44 implements p8a {
    public final /* synthetic */ e4a q;
    public final /* synthetic */ yj2 t;
    public final /* synthetic */ b4b u;
    public final /* synthetic */ do7 v;

    public b44(e4a e4aVar, yj2 yj2Var, b4b b4bVar, do7 do7Var) {
        this.q = e4aVar;
        this.t = yj2Var;
        this.u = b4bVar;
        this.v = do7Var;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f) {
            return 0L;
        }
        this.t.e(Float.intBitsToFloat(i2));
        return 0L;
    }

    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) {
        yj2 yj2Var = this.t;
        if (yj2Var.a()) {
            float fD = yj2Var.d(qxi.e(j2) + qxi.e(j));
            float f = -fD;
            do7 do7Var = this.v;
            if (f > (((c4b) do7Var.d.b).h() == 0 ? ((c4b) do7Var.d.c).h() : Float.POSITIVE_INFINITY)) {
                fD = 0.0f;
            }
            this.u.i(fD);
            this.q.setValue(Boolean.TRUE);
        }
        return new qxi(0L);
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        e4a e4aVar = this.q;
        if (((Boolean) e4aVar.getValue()).booleanValue() && i == 1) {
            e4aVar.setValue(Boolean.FALSE);
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        this.t.e(Float.intBitsToFloat(i2));
        return 0L;
    }
}
