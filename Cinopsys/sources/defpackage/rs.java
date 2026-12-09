package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rs implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt t;

    public /* synthetic */ rs(gt gtVar, byte b) {
        this.q = b;
        this.t = gtVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        gt gtVar = this.t;
        switch (b) {
            case 0:
                return new lw(gtVar, gtVar.getTextInputService(), (hc3) obj);
            case 1:
                return gtVar.getSavedStateRegistry();
            default:
                return Boolean.valueOf(gtVar.getScrollCaptureInProgress());
        }
    }
}
