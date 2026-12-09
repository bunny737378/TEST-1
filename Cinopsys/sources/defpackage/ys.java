package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class ys extends rr9 implements eo1, b8e, sd7, qh7, uhi {
    public qak G;
    public final m0 H = new m0(this, 2);
    public final xs I;
    public final /* synthetic */ gt J;

    /* JADX WARN: Type inference failed for: r2v2, types: [xs] */
    public ys(gt gtVar) {
        this.J = gtVar;
        final byte b = 0;
        this.I = new gt5(this) { // from class: xs
            public final /* synthetic */ ys t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                ys ysVar = this.t;
                switch (b2) {
                    case 0:
                        bl6 bl6Var = (bl6) obj;
                        qak qakVar = ysVar.G;
                        if (qakVar == null) {
                            sak insetsWatcher = ysVar.J.getInsetsWatcher();
                            insetsWatcher.getClass();
                            qakVar = new qak(insetsWatcher);
                            ysVar.G = qakVar;
                        }
                        return Boolean.valueOf(qakVar.b(bl6Var));
                    default:
                        ysVar.J.getInsetsListener();
                        return woi.a;
                }
            }
        };
        final byte b2 = 1;
        new gt5(this) { // from class: xs
            public final /* synthetic */ ys t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                ys ysVar = this.t;
                switch (b3) {
                    case 0:
                        bl6 bl6Var = (bl6) obj;
                        qak qakVar = ysVar.G;
                        if (qakVar == null) {
                            sak insetsWatcher = ysVar.J.getInsetsWatcher();
                            insetsWatcher.getClass();
                            qakVar = new qak(insetsWatcher);
                            ysVar.G = qakVar;
                        }
                        return Boolean.valueOf(qakVar.b(bl6Var));
                    default:
                        ysVar.J.getInsetsListener();
                        return woi.a;
                }
            }
        };
    }

    @Override // defpackage.sd7
    public final boolean S(KeyEvent keyEvent) {
        fj5 fj5VarA;
        int[] iArr = pj5.a;
        long jW = gq4.W(keyEvent);
        byte b = 6;
        if (cs4.B(jW, 1116691496960L)) {
            fj5VarA = fj5.a(2);
        } else if (cs4.B(jW, 1120986464256L)) {
            fj5VarA = fj5.a(1);
        } else if (cs4.B(jW, 261993005056L)) {
            fj5VarA = fj5.a(gq4.d0(keyEvent) ? 2 : 1);
        } else if (cs4.B(jW, 94489280512L)) {
            fj5VarA = fj5.a(4);
        } else if (cs4.B(jW, 90194313216L)) {
            fj5VarA = fj5.a(3);
        } else if (cs4.B(jW, 81604378624L) || cs4.B(jW, 395136991232L)) {
            fj5VarA = fj5.a(5);
        } else if (cs4.B(jW, 85899345920L) || cs4.B(jW, 399431958528L)) {
            fj5VarA = fj5.a(6);
        } else if (cs4.B(jW, 98784247808L) || cs4.B(jW, 283467841536L) || cs4.B(jW, 687194767360L)) {
            fj5VarA = fj5.a(7);
        } else {
            fj5VarA = (cs4.B(jW, 17179869184L) || cs4.B(jW, 476741369856L)) ? fj5.a(8) : null;
        }
        if (fj5VarA != null && dq4.l(gq4.X(keyEvent), 2)) {
            gt gtVar = this.J;
            lk5 lk5VarG = ((uj5) gtVar.getFocusOwner()).g();
            if (lk5VarG != null && lk5VarG.G && gtVar.w(fj5VarA.d())) {
                gtVar.getPlayNavigationSoundEffect$androidx_compose_ui_ui().p(fj5VarA, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                return true;
            }
            Boolean boolF = ((uj5) gtVar.getFocusOwner()).f(fj5VarA.d(), gtVar.getEmbeddedViewFocusRect(), new j0(fj5VarA, b));
            if (boolF == null) {
                return true;
            }
            if (boolF.booleanValue()) {
                gtVar.getPlayNavigationSoundEffect$androidx_compose_ui_ui().p(fj5VarA, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                return true;
            }
            if (as4.O(fj5VarA.d())) {
                Integer numC = pj5.c(fj5VarA.d());
                int iIntValue = numC != null ? numC.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = gtVar.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, gtVar.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(gtVar)) {
                    return ((uj5) gtVar.getFocusOwner()).i(fj5VarA.d());
                }
            }
        }
        return false;
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.B(libVarI.q, libVarI.t, this.I, this.H, new p0(libVarI, (byte) 1));
    }

    @Override // defpackage.eo1
    public final Object f0(gca gcaVar, e5 e5Var, la3 la3Var) {
        long jY = gcaVar.Y(0L);
        b1d b1dVar = (b1d) e5Var.b();
        b1d b1dVarM = b1dVar != null ? b1dVar.m(jY) : null;
        if (b1dVarM != null) {
            this.J.requestRectangleOnScreen(new Rect((int) b1dVarM.a, (int) b1dVarM.b, (int) b1dVarM.c, (int) b1dVarM.d), false);
        }
        return woi.a;
    }

    @Override // defpackage.sd7
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.uhi
    public final Object v() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
    }
}
