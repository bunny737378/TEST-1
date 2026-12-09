package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class xna implements OnBackAnimationCallback {
    public final /* synthetic */ yna a;

    public xna(yna ynaVar) {
        this.a = ynaVar;
    }

    public final void onBackCancelled() {
        yna ynaVar = this.a;
        c6a c6aVar = ynaVar.a;
        if (c6aVar == null) {
            return;
        }
        if (!ynaVar.b) {
            c6aVar.e(ynaVar, null);
        }
        c6aVar.d();
        if (c6aVar.c) {
            m6a m6aVar = c6aVar.d;
            m6aVar.getClass();
            if (ynaVar.equals(m6aVar.h) && -1 == m6aVar.g) {
                e6a e6aVarC = m6aVar.f;
                if (e6aVarC == null) {
                    e6aVarC = m6aVar.c(-1);
                }
                m6aVar.f = null;
                m6aVar.g = 0;
                m6aVar.h = null;
                o6a o6aVar = o6a.a;
                if (e6aVarC != null) {
                    e6aVarC.d = o6aVar;
                    e6aVarC.c();
                }
                m6aVar.a.n(null, o6aVar);
            }
        }
        ynaVar.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        b6a b6aVarH = y4.h(backEvent);
        yna ynaVar = this.a;
        c6a c6aVar = ynaVar.a;
        if (c6aVar == null || !ynaVar.b) {
            return;
        }
        c6aVar.d();
        if (c6aVar.c) {
            m6a m6aVar = c6aVar.d;
            m6aVar.getClass();
            if (ynaVar.equals(m6aVar.h) && -1 == m6aVar.g) {
                e6a e6aVarC = m6aVar.f;
                if (e6aVarC == null) {
                    e6aVarC = m6aVar.c(-1);
                }
                if (e6aVarC != null) {
                    e6aVarC.d = new p6a(b6aVarH, -1);
                    e6aVarC.e(b6aVarH);
                }
                m6aVar.a.n(null, new p6a(b6aVarH, -1));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        b6a b6aVarH = y4.h(backEvent);
        yna ynaVar = this.a;
        c6a c6aVar = ynaVar.a;
        if (c6aVar == null || ynaVar.b) {
            return;
        }
        c6aVar.e(ynaVar, b6aVarH);
        ynaVar.b = true;
    }
}
