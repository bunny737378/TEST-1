package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class poc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ bze x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ poc(bze bzeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = bzeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((poc) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
            case 1:
                ((poc) v((ja3) obj2, (tdb) obj)).x(woiVar);
                break;
            case 2:
                ((poc) v((ja3) obj2, (deb) obj)).x(woiVar);
                break;
            default:
                ((poc) v((ja3) obj2, (deb) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bze bzeVar = this.x;
        switch (b) {
            case 0:
                return new poc(bzeVar, ja3Var, (byte) 0);
            case 1:
                return new poc(bzeVar, ja3Var, (byte) 1);
            case 2:
                return new poc(bzeVar, ja3Var, (byte) 2);
            default:
                return new poc(bzeVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        bze bzeVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                bzeVar.V(yue.a);
                break;
            case 1:
                d26.N(obj);
                bzeVar.F0();
                break;
            case 2:
                d26.N(obj);
                bzeVar.F0();
                break;
            default:
                d26.N(obj);
                bzeVar.F0();
                break;
        }
        return woiVar;
    }
}
