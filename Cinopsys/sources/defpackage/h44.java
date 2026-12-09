package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h44 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ List x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h44(List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = list;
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
        return ((h44) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new h44(this.x, ja3Var, (byte) 0);
            default:
                return new h44(this.x, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        List list = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                break;
            default:
                d26.N(obj);
                break;
        }
        return sy1.i0(list);
    }
}
