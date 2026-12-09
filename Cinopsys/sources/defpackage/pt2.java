package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pt2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ pt2(boolean z, boolean z2, byte b) {
        this.q = b;
        this.t = z;
        this.u = z2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0023  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        boolean z2 = this.u;
        boolean z3 = this.t;
        switch (b) {
            case 0:
                if (z3 && !z2) {
                    z = true;
                }
                break;
            case 1:
                if (!z3 && z2) {
                    z = true;
                }
                break;
            case 2:
                if (!z3 && z2) {
                    z = true;
                }
                break;
            case 3:
                if (!z3 && z2) {
                    z = true;
                }
                break;
            default:
                if (!z3 && z2) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
