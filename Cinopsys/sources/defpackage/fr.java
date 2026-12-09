package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fr implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jr t;

    public /* synthetic */ fr(jr jrVar, byte b) {
        this.q = b;
        this.t = jrVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jr jrVar = this.t;
        switch (b) {
            case 0:
                return jrVar.c();
            default:
                return new k3b(jrVar.c(), jrVar.i.getValue());
        }
    }
}
