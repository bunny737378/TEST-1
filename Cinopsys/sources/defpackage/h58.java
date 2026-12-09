package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class h58 extends DataSetObserver {
    public final /* synthetic */ k58 a;

    public h58(k58 k58Var) {
        this.a = k58Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        k58 k58Var = this.a;
        if (k58Var.Q.isShowing()) {
            k58Var.g();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
