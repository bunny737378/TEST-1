package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes2.dex */
public final class f58 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ k58 q;

    public f58(k58 k58Var) {
        this.q = k58Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        dk4 dk4Var;
        if (i == -1 || (dk4Var = this.q.u) == null) {
            return;
        }
        dk4Var.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
