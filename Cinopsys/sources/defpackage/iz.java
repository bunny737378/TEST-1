package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iz extends ojg implements ut5 {
    public byte w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ kz y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(boolean z, kz kzVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = kzVar;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((iz) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new iz(this.x, this.y, this.z, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        if (b == 0) {
            d26.N(obj);
            s8a s8aVar = this.y.q;
            jc3 jc3Var = jc3.q;
            if (this.x) {
                this.w = (byte) 2;
                Object objA = s8aVar.a(this.z, 0L, this);
                if (objA != jc3Var) {
                    obj = objA;
                    long j = ((qxi) obj).a;
                }
            } else {
                this.w = (byte) 1;
                Object objA2 = s8aVar.a(0L, this.z, this);
                if (objA2 != jc3Var) {
                    obj = objA2;
                    long j2 = ((qxi) obj).a;
                }
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
            long j3 = ((qxi) obj).a;
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            long j4 = ((qxi) obj).a;
        }
        return woi.a;
    }
}
