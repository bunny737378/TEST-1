package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dsc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ msc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dsc(msc mscVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mscVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((dsc) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
            default:
                ((dsc) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        msc mscVar = this.y;
        switch (b) {
            case 0:
                dsc dscVar = new dsc(mscVar, ja3Var, (byte) 0);
                dscVar.x = obj;
                return dscVar;
            default:
                dsc dscVar2 = new dsc(mscVar, ja3Var, (byte) 1);
                dscVar2.x = obj;
                return dscVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        woi woiVar = woi.a;
        msc mscVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                d26.N(obj);
                n5g n5gVar = mscVar.k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, csc.a((csc) value, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, wv0Var, 524287)));
                break;
            default:
                hc3 hc3Var = (hc3) obj2;
                d26.N(obj);
                ja3 ja3Var = null;
                i53.A(hc3Var, null, null, new gsc(mscVar, ja3Var, (byte) 0), 3);
                i53.A(hc3Var, null, null, new gsc(mscVar, ja3Var, (byte) 1), 3);
                break;
        }
        return woiVar;
    }
}
