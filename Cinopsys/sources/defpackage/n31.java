package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n31 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;

    public /* synthetic */ n31(byte b, boolean z) {
        this.q = b;
        this.t = z;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = this.t;
        switch (b) {
            case 0:
                return tl8.B(z ? m71.t : m71.q);
            case 1:
                return Boolean.valueOf(z);
            default:
                return tl8.B(Boolean.valueOf(z));
        }
    }
}
