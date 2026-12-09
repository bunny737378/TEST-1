package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public final class xph implements View.OnClickListener {
    public final ae q;
    public final /* synthetic */ zph t;

    public xph(zph zphVar) {
        this.t = zphVar;
        Context context = zphVar.a.getContext();
        CharSequence charSequence = zphVar.h;
        ae aeVar = new ae();
        aeVar.e = 4096;
        aeVar.g = 4096;
        aeVar.l = null;
        aeVar.m = null;
        aeVar.n = false;
        aeVar.o = false;
        aeVar.p = 16;
        aeVar.i = context;
        aeVar.a = charSequence;
        this.q = aeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zph zphVar = this.t;
        Window.Callback callback = zphVar.k;
        if (callback == null || !zphVar.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.q);
    }
}
