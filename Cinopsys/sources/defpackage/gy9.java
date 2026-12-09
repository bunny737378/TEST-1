package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gy9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ l0a t;

    public /* synthetic */ gy9(l0a l0aVar, byte b) {
        this.q = b;
        this.t = l0aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        l0a l0aVar = this.t;
        switch (b) {
            case 0:
                l0aVar.E(xw9.a);
                break;
            case 1:
                l0aVar.E(yw9.a);
                break;
            default:
                l0aVar.E(ew9.a);
                break;
        }
        return woiVar;
    }
}
