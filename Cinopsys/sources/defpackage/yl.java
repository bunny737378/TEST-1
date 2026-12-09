package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes2.dex */
public final class yl implements AdapterView.OnItemClickListener {
    public final /* synthetic */ cm q;
    public final /* synthetic */ zl t;

    public yl(zl zlVar, cm cmVar) {
        this.t = zlVar;
        this.q = cmVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        zl zlVar = this.t;
        DialogInterface.OnClickListener onClickListener = zlVar.h;
        cm cmVar = this.q;
        onClickListener.onClick(cmVar.b, i);
        if (zlVar.i) {
            return;
        }
        cmVar.b.dismiss();
    }
}
