package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class asc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ msc t;
    public final /* synthetic */ src u;

    public /* synthetic */ asc(msc mscVar, src srcVar, byte b) {
        this.q = b;
        this.t = mscVar;
        this.u = srcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        src srcVar = this.u;
        msc mscVar = this.t;
        switch (b) {
            case 0:
                mscVar.l(new grc(srcVar));
                break;
            default:
                mscVar.l(new grc(srcVar));
                break;
        }
        return woiVar;
    }
}
