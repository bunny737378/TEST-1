package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mdc extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mdc(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                new mdc(b2, ja3Var, (byte) 0).x = list;
                d26.N(woiVar);
                break;
            case 1:
                new mdc(b2, ja3Var, (byte) 1).x = list;
                d26.N(woiVar);
                break;
            case 2:
                new mdc(b2, ja3Var, (byte) 2).x = list;
                d26.N(woiVar);
                break;
            default:
                new mdc(b2, ja3Var, b2).x = list;
                d26.N(woiVar);
                break;
        }
        return list;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        List list = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                break;
            case 1:
                d26.N(obj);
                break;
            case 2:
                d26.N(obj);
                break;
            default:
                d26.N(obj);
                break;
        }
        return list;
    }
}
