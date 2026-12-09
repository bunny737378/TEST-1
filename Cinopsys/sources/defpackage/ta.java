package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ta implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ d5g t;

    public /* synthetic */ ta(d5g d5gVar, byte b) {
        this.q = b;
        this.t = d5gVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        d5g d5gVar = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(((gb) ((ib) d5gVar.getValue()).b.get(2)).d);
            case 1:
                return Integer.valueOf(((ib) d5gVar.getValue()).a);
            case 2:
                return (ib1) d5gVar.getValue();
            case 3:
                return (ib1) d5gVar.getValue();
            case 4:
                return Long.valueOf(((Number) d5gVar.getValue()).longValue());
            case 5:
                return Integer.valueOf(((Number) d5gVar.getValue()).intValue());
            case 6:
                g30 g30Var = m7e.a;
                rma rmaVar = (rma) d5gVar.getValue();
                long j = rmaVar.a;
                return rmaVar;
            case 7:
                return Float.valueOf(((Number) d5gVar.getValue()).floatValue());
            default:
                return Float.valueOf(((Number) d5gVar.getValue()).floatValue());
        }
    }
}
