package defpackage;

import android.view.KeyEvent;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class zf1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ zf1(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.v;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                KeyEvent keyEvent = ((od7) obj).a;
                e4a e4aVar = (e4a) obj3;
                lqh lqhVar = (lqh) obj4;
                if (!lqhVar.b()) {
                    e4aVar.setValue(Boolean.FALSE);
                } else if (gq4.X(keyEvent) == 2 && cs4.B(((long) keyEvent.getKeyCode()) << 32, 476741369856L)) {
                    ((e4a) obj2).setValue(Boolean.FALSE);
                    lqhVar.a();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                uhi uhiVar = (uhi) obj;
                nf4 nf4Var = (nf4) uhiVar;
                if (!((ru) ((gt) rn3.T((nf4) obj3)).getDragAndDropManager()).b.contains(nf4Var) || !jz1.u(nf4Var, ry1.w((hf4) obj2))) {
                    return thi.q;
                }
                ((o1d) obj4).q = uhiVar;
                return thi.u;
            case 2:
                e9g e9gVar = (e9g) obj;
                e9gVar.getClass();
                ((et5) obj4).b();
                h9g.o((l8g) obj3, (a6a) obj2, e9gVar, true);
                return woiVar;
            case 3:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                qpd qpdVar = (qpd) obj2;
                sk1 sk1Var = qpdVar.a;
                dbg.O(ph4Var, (b86) obj4, (p86) obj3, 0L, 0L, sk1Var.l.g, sk1Var.q(), qpdVar.c, 12);
                return woiVar;
            default:
                j0j j0jVar = (j0j) obj4;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj3;
                i0j i0jVar = (i0j) obj2;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(i0jVar);
                } else {
                    ((nzc) j0jVar).a().getViewTreeObserver().removeOnPreDrawListener(i0jVar);
                }
                return woiVar;
        }
    }
}
