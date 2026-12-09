package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class fhe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kie y;
    public final /* synthetic */ Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fhe(kie kieVar, Context context, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = kieVar;
        this.z = context;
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
        return ((fhe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Context context = this.z;
        kie kieVar = this.y;
        switch (b) {
            case 0:
                return new fhe(kieVar, context, ja3Var, (byte) 0);
            default:
                return new fhe(kieVar, context, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Context context = this.z;
        kie kieVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t32 t32Var = kieVar.m0;
                ehe eheVar = new ehe(context, (byte) 0);
                this.x = true;
                return t32Var.a(eheVar, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t32 t32Var2 = kieVar.m0;
                ehe eheVar2 = new ehe(context, (byte) 1);
                this.x = true;
                return t32Var2.a(eheVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
