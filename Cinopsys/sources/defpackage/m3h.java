package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m3h implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s3h t;

    public /* synthetic */ m3h(s3h s3hVar, byte b) {
        this.q = b;
        this.t = s3hVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        p4g p4gVar;
        byte b = this.q;
        s3h s3hVar = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                s3hVar.y(false);
                s3hVar.z(c6h.q);
                break;
            default:
                if (((b1d) obj) == null) {
                    i0h i0hVar = s3hVar.d.a;
                    if (i0hVar != null && (p4gVar = i0hVar.M) != null) {
                        p4gVar.l(null);
                        i0hVar.M = null;
                    }
                } else {
                    s3hVar.d.a();
                }
                break;
        }
        return woiVar;
    }
}
