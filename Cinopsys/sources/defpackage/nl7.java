package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nl7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;

    public /* synthetic */ nl7(int i, byte b) {
        this.q = b;
        this.t = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        int i = this.t;
        switch (b) {
            case 0:
                return new ml7(i, 0);
            case 1:
                return new do7(i, 0);
            case 2:
                return Integer.valueOf(i > 1 ? i * 1000 : 1);
            default:
                return Integer.valueOf(i);
        }
    }
}
