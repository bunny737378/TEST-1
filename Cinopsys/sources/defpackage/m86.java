package defpackage;

import android.app.UiModeManager;

/* JADX INFO: loaded from: classes2.dex */
public final class m86 implements jd4 {
    public final /* synthetic */ UiModeManager a;
    public final /* synthetic */ i86 b;

    public m86(UiModeManager uiModeManager, i86 i86Var) {
        this.a = uiModeManager;
        this.b = i86Var;
    }

    @Override // defpackage.jd4
    public final void a() {
        this.a.removeContrastChangeListener(this.b);
    }
}
