package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class va2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ e4a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ va2(e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((va2) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((va2) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((va2) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new va2(this.x, ja3Var, (byte) 0);
            case 1:
                return new va2(this.x, ja3Var, (byte) 1);
            default:
                return new va2(this.x, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                e4aVar.setValue(Boolean.TRUE);
                break;
            case 1:
                d26.N(obj);
                e4aVar.setValue(Boolean.TRUE);
                break;
            default:
                d26.N(obj);
                List list = lri.a;
                e4aVar.setValue(Boolean.TRUE);
                break;
        }
        return woiVar;
    }
}
