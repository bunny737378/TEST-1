package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l21 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ tme t;

    public /* synthetic */ l21(tme tmeVar, byte b) {
        this.q = b;
        this.t = tmeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        tme tmeVar = this.t;
        switch (b) {
            case 0:
                ((kd4) obj).getClass();
                return new mu(tmeVar, (byte) 3);
            default:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue != ((ome) tmeVar.j.q.getValue()).d) {
                    tmeVar.k(iIntValue);
                }
                return woi.a;
        }
    }
}
