package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ce0 implements de0 {
    public final /* synthetic */ byte q;

    public /* synthetic */ ce0(byte b) {
        this.q = b;
    }

    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        byte b = this.q;
        eh7 eh7Var2 = eh7.q;
        switch (b) {
            case 0:
                if (eh7Var != eh7Var2) {
                    jn4.W(iArr, iArr2, true);
                } else {
                    jn4.X(i, iArr, iArr2, false);
                }
                break;
            default:
                if (eh7Var != eh7Var2) {
                    jn4.X(i, iArr, iArr2, true);
                } else {
                    jn4.W(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
