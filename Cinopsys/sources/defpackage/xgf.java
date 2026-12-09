package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xgf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ i9a t;

    public /* synthetic */ xgf(i9a i9aVar, byte b) {
        this.q = b;
        this.t = i9aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        i9a i9aVar = this.t;
        switch (b) {
            case 0:
                k6f k6fVar = (k6f) obj;
                k6fVar.getClass();
                k6fVar.a = i9aVar;
                break;
            case 1:
                k6f k6fVar2 = (k6f) obj;
                k6fVar2.getClass();
                k6fVar2.a = i9aVar;
                break;
            default:
                t5f t5fVar = (t5f) obj;
                t5fVar.getClass();
                t5fVar.a = i9aVar;
                break;
        }
        return woiVar;
    }
}
