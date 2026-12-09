package defpackage;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qph implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Toolbar t;

    public /* synthetic */ qph(Toolbar toolbar, byte b) {
        this.q = b;
        this.t = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Toolbar toolbar = this.t;
        switch (b) {
            case 0:
                rph rphVar = toolbar.g0;
                zj9 zj9Var = rphVar == null ? null : rphVar.t;
                if (zj9Var != null) {
                    zj9Var.collapseActionView();
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}
