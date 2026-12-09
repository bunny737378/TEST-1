package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vda extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ aea y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vda(aea aeaVar, List list, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = aeaVar;
        this.z = list;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((vda) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        List list = this.z;
        aea aeaVar = this.y;
        switch (b) {
            case 0:
                return new vda(aeaVar, list, ja3Var, (byte) 0);
            default:
                return new vda(aeaVar, list, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.z;
        aea aeaVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    return aea.d(aeaVar, list, this) == jc3Var ? jc3Var : woiVar;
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
                    this.x = true;
                    return aea.e(aeaVar, list, this) == jc3Var ? jc3Var : woiVar;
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
