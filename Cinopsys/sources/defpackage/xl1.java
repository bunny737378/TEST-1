package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xl1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ e4a y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl1(boolean z, e4a e4aVar, e4a e4aVar2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = z;
        this.y = e4aVar;
        this.z = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((xl1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((xl1) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new xl1(this.x, this.y, this.z, ja3Var, (byte) 0);
            default:
                return new xl1(this.x, this.y, this.z, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.x;
        e4a e4aVar = this.y;
        e4a e4aVar2 = this.z;
        switch (b) {
            case 0:
                d26.N(obj);
                if (!z) {
                    zk4 zk4Var = dm1.a;
                    e4aVar2.setValue(Boolean.FALSE);
                } else {
                    zk4 zk4Var2 = dm1.a;
                    if (((Boolean) e4aVar.getValue()).booleanValue()) {
                        zk4 zk4Var3 = dm1.a;
                        e4aVar2.setValue(Boolean.FALSE);
                    }
                }
                break;
            default:
                d26.N(obj);
                e4aVar2.setValue(Boolean.valueOf((((gpc) e4aVar.getValue()) == null || z) ? false : true));
                break;
        }
        return woiVar;
    }
}
