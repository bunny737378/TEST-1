package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class df1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s3h t;

    public /* synthetic */ df1(s3h s3hVar, byte b) {
        this.q = b;
        this.t = s3hVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        s3h s3hVar = this.t;
        switch (b) {
            case 0:
                return new mu(s3hVar, (byte) 5);
            case 1:
                c6h c6hVar = (c6h) s3hVar.s.getValue();
                c6h c6hVar2 = c6h.t;
                if (c6hVar == c6hVar2) {
                    c6hVar2 = c6h.q;
                }
                s3hVar.z(c6hVar2);
                return woiVar;
            default:
                s3hVar.b();
                return woiVar;
        }
    }
}
