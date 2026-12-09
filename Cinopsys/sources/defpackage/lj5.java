package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class lj5 extends rr9 implements zj5, ViewTreeObserver.OnGlobalFocusChangeListener {
    public ViewTreeObserver G;
    public final kj5 H;
    public final kj5 I;

    /* JADX WARN: Type inference failed for: r0v0, types: [kj5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kj5] */
    public lj5() {
        final byte b = 0;
        this.H = new gt5(this) { // from class: kj5
            public final /* synthetic */ lj5 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                woi woiVar = woi.a;
                lj5 lj5Var = this.t;
                by1 by1Var = (by1) obj;
                switch (b2) {
                    case 0:
                        View viewF = dr4.F(lj5Var);
                        if (!viewF.isFocused() && !viewF.hasFocus()) {
                            sj5 focusOwner = ((gt) rn3.T(lj5Var)).getFocusOwner();
                            View viewY0 = yy1.y0(lj5Var);
                            Integer numC = pj5.c(by1Var.a);
                            int[] iArr = new int[2];
                            viewY0.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewF.getLocationOnScreen(iArr2);
                            lk5 lk5VarM = gq4.M(((uj5) focusOwner).d);
                            Rect rect = null;
                            b1d b1dVarN = lk5VarM != null ? gq4.N(lk5VarM) : null;
                            if (b1dVarN != null) {
                                int i = (int) b1dVarN.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) b1dVarN.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) b1dVarN.c) + i2) - i3, (((int) b1dVarN.d) + i5) - i6);
                            }
                            if (!pj5.b(viewF, numC, rect)) {
                                by1Var.b = true;
                            }
                        }
                        break;
                    default:
                        dr4.F(lj5Var);
                        break;
                }
                return woiVar;
            }
        };
        final byte b2 = 1;
        this.I = new gt5(this) { // from class: kj5
            public final /* synthetic */ lj5 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                woi woiVar = woi.a;
                lj5 lj5Var = this.t;
                by1 by1Var = (by1) obj;
                switch (b3) {
                    case 0:
                        View viewF = dr4.F(lj5Var);
                        if (!viewF.isFocused() && !viewF.hasFocus()) {
                            sj5 focusOwner = ((gt) rn3.T(lj5Var)).getFocusOwner();
                            View viewY0 = yy1.y0(lj5Var);
                            Integer numC = pj5.c(by1Var.a);
                            int[] iArr = new int[2];
                            viewY0.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewF.getLocationOnScreen(iArr2);
                            lk5 lk5VarM = gq4.M(((uj5) focusOwner).d);
                            Rect rect = null;
                            b1d b1dVarN = lk5VarM != null ? gq4.N(lk5VarM) : null;
                            if (b1dVarN != null) {
                                int i = (int) b1dVarN.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) b1dVarN.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) b1dVarN.c) + i2) - i3, (((int) b1dVarN.d) + i5) - i6);
                            }
                            if (!pj5.b(viewF, numC, rect)) {
                                by1Var.b = true;
                            }
                        }
                        break;
                    default:
                        dr4.F(lj5Var);
                        break;
                }
                return woiVar;
            }
        };
    }

    @Override // defpackage.zj5
    public final void Q(vj5 vj5Var) {
        vj5Var.e(false);
        vj5Var.d(this.H);
        vj5Var.g(this.I);
    }

    @Override // defpackage.rr9
    public final void l1() {
        ViewTreeObserver viewTreeObserver = yy1.y0(this).getViewTreeObserver();
        this.G = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.rr9
    public final void m1() {
        ViewTreeObserver viewTreeObserver = this.G;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.G = null;
        yy1.y0(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        boolean z2;
        if (rn3.S(this).G != null) {
            View viewF = dr4.F(this);
            sj5 focusOwner = ((gt) rn3.T(this)).getFocusOwner();
            t0b t0bVarT = rn3.T(this);
            if (view != null && !view.equals(t0bVarT)) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent == null) {
                        z = false;
                        break;
                    } else {
                        if (parent == viewF.getParent()) {
                            z = true;
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
            } else {
                z = false;
                break;
            }
            if (view2 != null && !view2.equals(t0bVarT)) {
                ViewParent parent2 = view2.getParent();
                while (true) {
                    if (parent2 == null) {
                        z2 = false;
                        break;
                    } else {
                        if (parent2 == viewF.getParent()) {
                            z2 = true;
                            break;
                        }
                        parent2 = parent2.getParent();
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z && z2) {
                return;
            }
            if (!z2) {
                if (z && t1().y1().a()) {
                    ((uj5) focusOwner).c(8, false, false);
                    return;
                }
                return;
            }
            lk5 lk5VarT1 = t1();
            int iOrdinal = lk5VarT1.y1().ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                return;
            }
            if (iOrdinal == 3) {
                dq4.A(lk5VarT1);
            } else {
                qp3.c();
            }
        }
    }

    public final lk5 t1() {
        boolean z;
        if (!this.q.F) {
            j17.c("visitLocalDescendants called on an unattached node");
        }
        rr9 rr9Var = this.q;
        if ((rr9Var.v & 1024) != 0) {
            boolean z2 = false;
            while (true) {
                rr9Var = rr9Var.x;
                if (rr9Var == null) {
                    break;
                }
                if ((rr9Var.u & 1024) != 0) {
                    rr9 rr9VarK = rr9Var;
                    h4a h4aVar = null;
                    while (rr9VarK != null) {
                        if (rr9VarK instanceof lk5) {
                            lk5 lk5Var = (lk5) rr9VarK;
                            if (z2) {
                                return lk5Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                            int i = 0;
                            for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                if ((rr9Var2.u & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        rr9VarK = rr9Var2;
                                    } else {
                                        if (h4aVar == null) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (rr9VarK != null) {
                                            h4aVar.b(rr9VarK);
                                            rr9VarK = null;
                                        }
                                        h4aVar.b(rr9Var2);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        rr9VarK = rn3.K(h4aVar);
                    }
                }
            }
        }
        ds.r("Could not find focus target of embedded view wrapper");
        return null;
    }
}
