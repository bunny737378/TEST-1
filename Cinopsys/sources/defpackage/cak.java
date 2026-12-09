package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class cak extends bak {
    public static final hak x = hak.c(WindowInsets.CONSUMED, null);

    public cak(hak hakVar, WindowInsets windowInsets) {
        super(hakVar, windowInsets);
    }

    @Override // defpackage.aak, defpackage.w9k, defpackage.eak
    public u27 i(int i) {
        return u27.c(this.c.getInsets(gak.a(i)));
    }

    @Override // defpackage.aak, defpackage.w9k, defpackage.eak
    public u27 j(int i) {
        return u27.c(this.c.getInsetsIgnoringVisibility(gak.a(i)));
    }

    @Override // defpackage.aak, defpackage.w9k, defpackage.eak
    public boolean u(int i) {
        return this.c.isVisible(gak.a(i));
    }

    public cak(hak hakVar, cak cakVar) {
        super(hakVar, cakVar);
    }

    @Override // defpackage.w9k, defpackage.eak
    public void p(View view) {
    }
}
