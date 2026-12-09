package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class hx8 extends ojg implements ut5 {
    public final /* synthetic */ Map A;
    public final /* synthetic */ ax8 B;
    public final /* synthetic */ yw8 C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ xx8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx8(xx8 xx8Var, Map map, ax8 ax8Var, yw8 yw8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = xx8Var;
        this.A = map;
        this.B = ax8Var;
        this.C = yw8Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((hx8) v((ja3) obj2, (n0a) obj)).x(woiVar);
            default:
                return ((hx8) v((ja3) obj2, (cze) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                hx8 hx8Var = new hx8(this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                hx8Var.y = obj;
                return hx8Var;
            default:
                hx8 hx8Var2 = new hx8(this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                hx8Var2.y = obj;
                return hx8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                n0a n0aVar = (n0a) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                Object objD = this.z.d(n0aVar, this.A, this.B, this.C, this);
                return objD == jc3Var ? jc3Var : objD;
            default:
                cze czeVar = (cze) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                Object objE = this.z.e(czeVar, this.A, this.B, this.C, this);
                return objE == jc3Var ? jc3Var : objE;
        }
    }
}
