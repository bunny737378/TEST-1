package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class un2 implements gt5 {
    public final /* synthetic */ eo2 q;
    public final /* synthetic */ t8g t;
    public final /* synthetic */ Integer u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ zz w;

    public un2(eo2 eo2Var, t8g t8gVar, Integer num, e4a e4aVar, zz zzVar) {
        this.q = eo2Var;
        this.t = t8gVar;
        this.u = num;
        this.v = e4aVar;
        this.w = zzVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long jG;
        int iIntValue = ((Number) obj).intValue();
        Integer num = (Integer) this.v.getValue();
        float fFloatValue = ((Number) this.w.getValue()).floatValue();
        eo2 eo2Var = this.q;
        eo2Var.getClass();
        t8g t8gVar = this.t;
        t8gVar.getClass();
        long j = t8gVar.p;
        long j2 = t8gVar.j;
        if (eo2Var == eo2.t) {
            jG = t8gVar.c;
        } else {
            Integer num2 = this.u;
            long j3 = (num2 == null || iIntValue != num2.intValue()) ? j : j2;
            if (fFloatValue <= 0.0f) {
                jG = j3;
            } else {
                jG = (num == null || iIntValue != num.intValue()) ? rn3.G(j3, j, fFloatValue) : rn3.G(j3, j2, fFloatValue);
            }
        }
        return new wl2(jG);
    }
}
