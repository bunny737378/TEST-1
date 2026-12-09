package defpackage;

import android.app.UiModeManager;
import com.cinopsys.movieshows.CinopsysApp;

/* JADX INFO: loaded from: classes.dex */
public final class lb2 implements sg5 {
    public final /* synthetic */ CinopsysApp q;

    public lb2(CinopsysApp cinopsysApp) {
        this.q = cinopsysApp;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        q6h q6hVar = (q6h) obj;
        UiModeManager uiModeManager = (UiModeManager) this.q.getSystemService(UiModeManager.class);
        if (uiModeManager != null) {
            q6hVar.getClass();
            int iOrdinal = q6hVar.ordinal();
            int i = 1;
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2) {
                    i = 2;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    i = 0;
                }
            }
            uiModeManager.setApplicationNightMode(i);
        }
        return woi.a;
    }
}
