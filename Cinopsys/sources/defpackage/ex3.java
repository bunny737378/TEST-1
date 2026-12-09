package defpackage;

import android.os.Bundle;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: loaded from: classes.dex */
public final class ex3 extends dtk {
    public final /* synthetic */ vgl E;
    public final /* synthetic */ io4 F;
    public final /* synthetic */ f4b G;

    public ex3(vgl vglVar, io4 io4Var, f4b f4bVar) {
        super((byte) 12);
        this.E = vglVar;
        this.F = io4Var;
        this.G = f4bVar;
    }

    @Override // defpackage.dtk
    public final void x() {
        this.E.t = wpa.y0;
    }

    @Override // defpackage.dtk
    public final void y() {
        EditorInfo editorInfo = new EditorInfo();
        this.F.j(editorInfo);
        Bundle bundle = editorInfo.extras;
        boolean z = false;
        if (bundle != null && bundle.containsKey("android.support.text.emoji.emojiCompat_metadataVersion")) {
            z = true;
        }
        vgl vglVar = this.E;
        if (!z) {
            vglVar.t = wpa.y0;
        } else {
            this.G.setValue(Boolean.TRUE);
            vglVar.t = new zw6(true);
        }
    }
}
