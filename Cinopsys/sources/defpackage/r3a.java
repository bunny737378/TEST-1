package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r3a extends ybd implements ut5 {
    public final /* synthetic */ s3a A;
    public final /* synthetic */ t02 B;
    public t02 u;
    public s3a v;
    public long[] w;
    public int x;
    public boolean y;
    public /* synthetic */ ja3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3a(s3a s3aVar, t02 t02Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = s3aVar;
        this.B = t02Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((r3a) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        r3a r3aVar = new r3a(this.A, this.B, ja3Var);
        r3aVar.z = (ja3) obj;
        return r3aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        c9e c9eVar;
        s3a s3aVar;
        long[] jArr;
        int i;
        t02 t02Var;
        boolean z = this.y;
        if (!z) {
            d26.N(obj);
            c9eVar = (c9e) this.z;
            s3aVar = this.A;
            q3a q3aVar = s3aVar.t;
            jArr = q3aVar.c;
            i = q3aVar.e;
            t02Var = this.B;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.x;
            jArr = this.w;
            s3aVar = this.v;
            t02Var = this.u;
            c9eVar = (c9e) this.z;
            d26.N(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return woi.a;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        t02Var.t = i;
        Object obj2 = s3aVar.t.b[i];
        this.z = c9eVar;
        this.u = t02Var;
        this.v = s3aVar;
        this.w = jArr;
        this.x = i2;
        this.y = true;
        c9eVar.d(this, obj2);
        return jc3.q;
    }
}
