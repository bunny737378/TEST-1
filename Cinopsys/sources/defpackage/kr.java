package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kr extends Throwable {
    public final String q;

    public kr(boolean z, boolean z2, qw3 qw3Var, Object obj) {
        StringBuilder sbO = bvc.o("AnchoredDraggableState was not initialized correctly. isLookingAhead=", z, ",didLookahead=", z2, ",anchors=");
        sbO.append(qw3Var);
        sbO.append(",targetValue=");
        sbO.append(obj);
        this.q = sbO.toString();
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
