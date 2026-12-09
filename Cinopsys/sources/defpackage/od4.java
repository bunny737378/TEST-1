package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class od4 implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ od4(yj2 yj2Var, boolean z, zz zzVar) {
        this.u = yj2Var;
        this.t = z;
        this.v = zzVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                boolean z = this.t;
                pq6 pq6Var = (pq6) this.u;
                String str = (String) this.v;
                if (z) {
                    bnd bndVar = (bnd) pq6Var.t;
                    synchronized (bndVar.c) {
                    }
                }
                return woi.a;
            default:
                yj2 yj2Var = (yj2) this.u;
                boolean z2 = this.t;
                float fFloatValue = ((Number) ((zz) this.v).getValue()).floatValue();
                if (!z2) {
                    fFloatValue *= 1.0f - yj2Var.c();
                }
                return Float.valueOf(fFloatValue);
        }
    }

    public /* synthetic */ od4(boolean z, pq6 pq6Var, String str) {
        this.t = z;
        this.u = pq6Var;
        this.v = str;
    }
}
