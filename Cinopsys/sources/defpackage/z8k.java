package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class z8k extends xuh {
    public final /* synthetic */ byte i;
    public final /* synthetic */ b9k j;

    public /* synthetic */ z8k(b9k b9kVar, byte b) {
        this.i = b;
        this.j = b9kVar;
    }

    @Override // defpackage.h0j
    public final void c() {
        View view;
        byte b = this.i;
        b9k b9kVar = this.j;
        switch (b) {
            case 0:
                if (b9kVar.o && (view = b9kVar.g) != null) {
                    view.setTranslationY(0.0f);
                    b9kVar.d.setTranslationY(0.0f);
                }
                b9kVar.d.setVisibility(8);
                b9kVar.d.setTransitioning(false);
                b9kVar.s = null;
                j27 j27Var = b9kVar.k;
                if (j27Var != null) {
                    j27Var.D(b9kVar.j);
                    b9kVar.j = null;
                    b9kVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = b9kVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = dzi.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                b9kVar.s = null;
                b9kVar.d.requestLayout();
                break;
        }
    }
}
