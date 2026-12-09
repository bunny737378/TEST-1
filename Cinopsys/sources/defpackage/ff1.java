package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ff1 implements cna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s3h b;

    public /* synthetic */ ff1(s3h s3hVar, byte b) {
        this.a = b;
        this.b = s3hVar;
    }

    @Override // defpackage.cna
    public final long a() {
        byte b = this.a;
        s3h s3hVar = this.b;
        switch (b) {
            case 0:
                return s3hVar.k(true).b;
            case 1:
                return s3hVar.q(true, true).b;
            default:
                return s3hVar.q(false, true).b;
        }
    }
}
