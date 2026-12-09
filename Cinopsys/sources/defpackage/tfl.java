package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tfl extends xfl {
    public final k8l f;

    public /* synthetic */ tfl(k8l k8lVar) {
        super(false, null, null, (byte) 0);
        this.f = k8lVar;
    }

    @Override // defpackage.xfl
    public final String p() {
        try {
            return (String) this.f.call();
        } catch (Exception e) {
            w46.n(e);
            return null;
        }
    }
}
