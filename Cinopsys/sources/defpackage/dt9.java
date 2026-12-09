package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dt9 extends ojg implements ut5 {
    public final /* synthetic */ yz A;
    public final /* synthetic */ byte B;
    public final /* synthetic */ short C;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dt9(boolean z, long j, yz yzVar, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = z;
        this.z = j;
        this.A = yzVar;
        this.B = i;
        this.C = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((dt9) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        dt9 dt9Var = new dt9(this.y, this.z, this.A, this.B, this.C, ja3Var);
        dt9Var.x = obj;
        return dt9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hc3 hc3Var = (hc3) this.x;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            if (this.y) {
                zs9 zs9Var = (zs9) hc3Var.i().R(xe8.S);
                if (!e77.h(zs9Var != null ? new Float(zs9Var.G()) : null, 0.0f)) {
                    this.x = null;
                    this.w = (byte) 1;
                    if (bf3.p(this.z, this) != jc3Var) {
                    }
                }
            }
        }
        if (b != 1) {
            if (b == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        Float f = new Float(1.0f);
        tji tjiVarO0 = ayc.o0(this.B * this.C, 0, ol4.d, 2);
        this.x = null;
        this.w = (byte) 2;
        return yz.a(this.A, f, tjiVarO0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
    }
}
