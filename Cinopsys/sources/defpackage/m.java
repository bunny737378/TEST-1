package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements h0j {
    public boolean a;
    public byte b;
    public Object c;

    @Override // defpackage.h0j
    public final void a() {
        this.a = true;
    }

    @Override // defpackage.h0j
    public final void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.h0j
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.x = null;
        super/*android.view.View*/.setVisibility(this.b);
    }
}
