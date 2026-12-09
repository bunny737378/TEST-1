package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes2.dex */
public final class oc implements View.OnClickListener {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ oc(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                ((ke) obj).a();
                break;
            case 1:
                cm cmVar = (cm) obj;
                cmVar.v.obtainMessage(1, cmVar.b).sendToTarget();
                break;
            default:
                rph rphVar = ((Toolbar) obj).g0;
                zj9 zj9Var = rphVar == null ? null : rphVar.t;
                if (zj9Var != null) {
                    zj9Var.collapseActionView();
                }
                break;
        }
    }
}
