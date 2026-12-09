package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yrc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ msc t;

    public /* synthetic */ yrc(msc mscVar, byte b) {
        this.q = b;
        this.t = mscVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        msc mscVar = this.t;
        switch (b) {
            case 0:
                mscVar.l(hrc.a);
                break;
            case 1:
                mscVar.l(brc.a);
                break;
            default:
                mscVar.l(crc.a);
                break;
        }
        return woiVar;
    }
}
