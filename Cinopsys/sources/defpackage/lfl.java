package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lfl {
    public boolean a;
    public byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public final rfl a() {
        if (this.b == 3) {
            return new rfl(this.a ? 1 : 0);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.b & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.b & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        ds.r("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
