package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bg8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ o0h t;

    public /* synthetic */ bg8(o0h o0hVar, byte b) {
        this.q = b;
        this.t = o0hVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        o0h o0hVar = this.t;
        switch (b) {
            case 0:
                o0hVar.a(((rma) obj).a, bgd.w);
                break;
            case 1:
                jmb jmbVar = (jmb) obj;
                o0hVar.e(q7b.d0(jmbVar, false));
                jmbVar.a();
                break;
            default:
                jmb jmbVar2 = (jmb) obj;
                o0hVar.e(q7b.d0(jmbVar2, false));
                jmbVar2.a();
                break;
        }
        return woiVar;
    }
}
