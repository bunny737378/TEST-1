package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes2.dex */
public final class n80 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ p80 q;

    public n80(p80 p80Var) {
        this.q = p80Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        p80 p80Var = this.q;
        s80 s80Var = p80Var.X;
        s80Var.setSelection(i);
        if (s80Var.getOnItemClickListener() != null) {
            s80Var.performItemClick(view, i, p80Var.U.getItemId(i));
        }
        p80Var.dismiss();
    }
}
