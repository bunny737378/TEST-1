package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uxg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ mqb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uxg(mqb mqbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = mqbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 2:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 3:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 4:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 5:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 6:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((uxg) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mqb mqbVar = this.x;
        switch (b) {
            case 0:
                return new uxg(mqbVar, ja3Var, (byte) 0);
            case 1:
                return new uxg(mqbVar, ja3Var, (byte) 1);
            case 2:
                return new uxg(mqbVar, ja3Var, (byte) 2);
            case 3:
                return new uxg(mqbVar, ja3Var, (byte) 3);
            case 4:
                return new uxg(mqbVar, ja3Var, (byte) 4);
            case 5:
                return new uxg(mqbVar, ja3Var, (byte) 5);
            case 6:
                return new uxg(mqbVar, ja3Var, (byte) 6);
            default:
                return new uxg(mqbVar, ja3Var, (byte) 7);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        mqb mqbVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                mqbVar.a();
                break;
            case 1:
                d26.N(obj);
                mqbVar.c();
                break;
            case 2:
                d26.N(obj);
                mqbVar.c();
                break;
            case 3:
                d26.N(obj);
                mqbVar.a();
                break;
            case 4:
                d26.N(obj);
                mqbVar.c();
                break;
            case 5:
                d26.N(obj);
                mqbVar.c();
                break;
            case 6:
                d26.N(obj);
                mqbVar.a();
                break;
            default:
                d26.N(obj);
                mqbVar.c();
                break;
        }
        return woiVar;
    }
}
