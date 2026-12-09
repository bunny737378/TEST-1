package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e3h implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ n1d t;
    public final /* synthetic */ n1d u;
    public final /* synthetic */ s3h v;

    public /* synthetic */ e3h(n1d n1dVar, n1d n1dVar2, s3h s3hVar, byte b) {
        this.q = b;
        this.t = n1dVar;
        this.u = n1dVar2;
        this.v = s3hVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        n1d n1dVar = this.u;
        s3h s3hVar = this.v;
        n1d n1dVar2 = this.t;
        switch (b) {
            case 0:
                s3h.j(n1dVar2, n1dVar, s3hVar);
                break;
            case 1:
                s3h.g(n1dVar2, n1dVar, s3hVar);
                break;
            case 2:
                s3h.g(n1dVar2, n1dVar, s3hVar);
                break;
            default:
                s3h.j(n1dVar2, n1dVar, s3hVar);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ e3h(n1d n1dVar, s3h s3hVar, n1d n1dVar2, byte b) {
        this.q = b;
        this.t = n1dVar;
        this.v = s3hVar;
        this.u = n1dVar2;
    }
}
