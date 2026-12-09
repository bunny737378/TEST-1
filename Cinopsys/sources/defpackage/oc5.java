package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oc5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ String x;
    public final /* synthetic */ e4a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc5(String str, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = str;
        this.y = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((oc5) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((oc5) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((oc5) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new oc5(this.x, this.y, ja3Var, (byte) 0);
            case 1:
                return new oc5(this.x, this.y, ja3Var, (byte) 1);
            default:
                return new oc5(this.x, this.y, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.x;
        e4a e4aVar = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                if (!e77.i(((c4h) e4aVar.getValue()).a.t, str)) {
                    int length = str.length();
                    e4aVar.setValue(new c4h(4, ual.c(length, length), str));
                }
                break;
            case 1:
                d26.N(obj);
                if (!e77.i(((c4h) e4aVar.getValue()).a.t, str)) {
                    int length2 = str.length();
                    e4aVar.setValue(new c4h(4, ual.c(length2, length2), str));
                }
                break;
            default:
                d26.N(obj);
                if (!e77.i(((c4h) e4aVar.getValue()).a.t, str)) {
                    int length3 = str.length();
                    e4aVar.setValue(new c4h(4, ual.c(length3, length3), str));
                }
                break;
        }
        return woiVar;
    }
}
