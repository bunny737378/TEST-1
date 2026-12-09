package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rb6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s9g t;
    public final /* synthetic */ Object u;

    public /* synthetic */ rb6(s9g s9gVar, Object obj, byte b) {
        this.q = b;
        this.t = s9gVar;
        this.u = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        kd4 kd4Var = (kd4) obj;
        switch (this.q) {
            case 0:
                kd4Var.getClass();
                return new wb6(this.t, this.u, (byte) 0);
            default:
                kd4Var.getClass();
                return new wb6(this.t, this.u, (byte) 1);
        }
    }
}
