package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sz4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ o1d t;

    public /* synthetic */ sz4(o1d o1dVar, byte b) {
        this.q = b;
        this.t = o1dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        o1d o1dVar = this.t;
        switch (b) {
            case 0:
                b9e b9eVar = (b9e) obj;
                b9eVar.getClass();
                o1dVar.q = d9e.Z(d9e.X(b9eVar, 50));
                break;
            case 1:
                b9e b9eVar2 = (b9e) obj;
                b9eVar2.getClass();
                o1dVar.q = d9e.Z(d9e.X(b9eVar2, 50));
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                o1dVar.q = num;
                break;
            default:
                wa7 wa7Var = (wa7) obj;
                wa7Var.getClass();
                o1dVar.q = wa7Var;
                break;
        }
        return woiVar;
    }
}
