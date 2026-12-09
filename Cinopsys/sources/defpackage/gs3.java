package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gs3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;

    public /* synthetic */ gs3(Object obj, long j, byte b) {
        this.q = b;
        this.u = obj;
        this.t = j;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                ((gt5) obj).j(Long.valueOf(this.t));
                return woi.a;
            default:
                String str = (String) obj;
                mp4 mp4Var = mp4.q;
                return new y3h(str, this.t, new oj8((d6h) null, new joi(100, mp4Var, mp4Var)), null);
        }
    }
}
