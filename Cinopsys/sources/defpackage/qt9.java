package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qt9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nrd t;

    public /* synthetic */ qt9(nrd nrdVar, byte b) {
        this.q = b;
        this.t = nrdVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        dsa dsaVar = dsa.q;
        nrd nrdVar = this.t;
        switch (b) {
            case 0:
                if (nrdVar.d == dsaVar) {
                    z = true;
                }
                break;
            default:
                if (nrdVar.d == dsaVar) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
