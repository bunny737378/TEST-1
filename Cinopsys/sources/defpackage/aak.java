package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class aak extends z9k {
    public static final hak w = hak.c(WindowInsets.CONSUMED, null);

    public aak(hak hakVar, WindowInsets windowInsets) {
        super(hakVar, windowInsets);
    }

    @Override // defpackage.w9k, defpackage.eak
    public u27 i(int i) {
        return u27.c(this.c.getInsets(fak.a(i)));
    }

    @Override // defpackage.w9k, defpackage.eak
    public u27 j(int i) {
        return u27.c(this.c.getInsetsIgnoringVisibility(fak.a(i)));
    }

    @Override // defpackage.w9k, defpackage.eak
    public boolean u(int i) {
        return this.c.isVisible(fak.a(i));
    }

    public aak(hak hakVar, aak aakVar) {
        super(hakVar, aakVar);
    }

    @Override // defpackage.w9k, defpackage.eak
    public final void d(View view) {
    }
}
