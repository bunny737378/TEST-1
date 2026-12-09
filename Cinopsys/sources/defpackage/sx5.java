package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class sx5 extends ojg implements ut5 {
    public final /* synthetic */ Context A;
    public final /* synthetic */ int[] B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ag2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx5(ag2 ag2Var, Context context, int[] iArr, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ag2Var;
        this.A = context;
        this.B = iArr;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((sx5) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                sx5 sx5Var = new sx5(this.z, this.A, this.B, ja3Var, (byte) 0);
                sx5Var.y = obj;
                return sx5Var;
            default:
                sx5 sx5Var2 = new sx5(this.z, this.A, this.B, ja3Var, (byte) 1);
                sx5Var2.y = obj;
                return sx5Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        int[] iArr = this.B;
        Context context = this.A;
        ag2 ag2Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    hc3 hc3Var = (hc3) this.y;
                    this.x = true;
                    return ag2Var.a(hc3Var, context, iArr, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    hc3 hc3Var2 = (hc3) this.y;
                    this.x = true;
                    return ag2Var.d(hc3Var2, context, iArr, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
