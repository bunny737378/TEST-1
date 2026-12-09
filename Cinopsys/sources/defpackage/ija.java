package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ija implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rja t;

    public /* synthetic */ ija(rja rjaVar, byte b) {
        this.q = b;
        this.t = rjaVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        byte b = this.q;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        rja rjaVar = this.t;
        byte b2 = 3;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    i53.A(e9e.r(rjaVar), null, null, new k62(rjaVar, ja3Var, (byte) 8), 3);
                } else {
                    n5g n5gVar = rjaVar.g;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, mja.a((mja) value, false, null, false, false, false, false, false, false, false, false, 0, true, false, false, false, 30719)));
                }
                break;
            case 1:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 7), 3);
                break;
            case 2:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 6), 3);
                break;
            case 3:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 1), 3);
                break;
            case 4:
                sja sjaVar = (sja) obj;
                sjaVar.getClass();
                i53.A(e9e.r(rjaVar), null, null, new nq6((byte) 21, (ja3) null, rjaVar, sjaVar), 3);
                break;
            case 5:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 2), 3);
                break;
            case 6:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 0), 3);
                break;
            case 7:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 4), 3);
                break;
            case 8:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, b2), 3);
                break;
            default:
                i53.A(e9e.r(rjaVar), null, null, new qja(rjaVar, ((Boolean) obj).booleanValue(), ja3Var, (byte) 5), 3);
                break;
        }
        return woiVar;
    }
}
