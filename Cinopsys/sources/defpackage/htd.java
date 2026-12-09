package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class htd implements p8a {
    public final /* synthetic */ e4a q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ b4b u;
    public final /* synthetic */ yj2 v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ e4a x;
    public final /* synthetic */ b4b y;

    public htd(e4a e4aVar, e4a e4aVar2, b4b b4bVar, yj2 yj2Var, e4a e4aVar3, e4a e4aVar4, b4b b4bVar2) {
        this.q = e4aVar;
        this.t = e4aVar2;
        this.u = b4bVar;
        this.v = yj2Var;
        this.w = e4aVar3;
        this.x = e4aVar4;
        this.y = b4bVar2;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        yj2 yj2Var = this.v;
        if (fIntBitsToFloat <= 0.0f && (Float.intBitsToFloat((int) (j & 4294967295L)) <= 0.0f || yj2Var.c() <= 0.0f)) {
            return 0L;
        }
        return ((long) Float.floatToRawIntBits(yj2Var.e((Float.intBitsToFloat((int) (j & 4294967295L)) * 0.5f) + Float.intBitsToFloat(i2)))) & 4294967295L;
    }

    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) {
        yj2 yj2Var = this.v;
        if (yj2Var.a()) {
            this.y.i(yj2Var.d(qxi.e(j2) + qxi.e(j)));
            this.q.setValue(Boolean.TRUE);
        }
        this.u.i(0.0f);
        this.t.setValue(Boolean.FALSE);
        return new qxi(0L);
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        e4a e4aVar = this.q;
        if (((Boolean) e4aVar.getValue()).booleanValue() && i == 1) {
            e4aVar.setValue(Boolean.FALSE);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (i == 1) {
            e4a e4aVar2 = this.t;
            if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                b4b b4bVar = this.u;
                b4bVar.i(Math.abs(fIntBitsToFloat) + b4bVar.h());
                if (b4bVar.h() >= 50.0f) {
                    e1g e1gVar = (e1g) this.w.getValue();
                    if (e1gVar != null) {
                        ((e04) e1gVar).a();
                    }
                    sj5.a((sj5) this.x.getValue());
                    e4aVar2.setValue(Boolean.TRUE);
                }
            }
        }
        if (fIntBitsToFloat == 0.0f) {
            return 0L;
        }
        float fE = this.v.e(fIntBitsToFloat);
        if (fIntBitsToFloat < 0.0f) {
            return ((long) Float.floatToRawIntBits(fE)) & 4294967295L;
        }
        return 0L;
    }
}
