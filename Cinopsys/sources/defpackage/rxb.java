package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rxb implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fua t;

    public /* synthetic */ rxb(fua fuaVar, byte b) {
        this.q = b;
        this.t = fuaVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        fua fuaVar = this.t;
        switch (b) {
            case 0:
                fuaVar.s(ksa.a);
                break;
            case 1:
                fuaVar.s(isa.a);
                break;
            case 2:
                fuaVar.s(lsa.a);
                break;
            case 3:
                fuaVar.s(fsa.a);
                break;
            case 4:
                fuaVar.s(osa.a);
                break;
            case 5:
                fuaVar.s(jsa.a);
                break;
            default:
                fuaVar.s(psa.a);
                break;
        }
        return woiVar;
    }
}
