package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ei5 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ o1d t;

    public /* synthetic */ ei5(o1d o1dVar, byte b) {
        this.q = b;
        this.t = o1dVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        o1d o1dVar = this.t;
        switch (b) {
            case 0:
                o1dVar.q = obj;
                throw new k(this);
            default:
                o1dVar.q = obj;
                throw new k(this);
        }
    }
}
