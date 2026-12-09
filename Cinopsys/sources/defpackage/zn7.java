package defpackage;

import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zn7 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public final j27 a() {
        ual.j("Must set register function", ((qzk) this.b) != null);
        ual.j("Must set unregister function", ((c3d) this.c) != null);
        ual.j("Must set holder", ((u78) this.d) != null);
        t78 t78Var = ((u78) this.d).c;
        ual.q("Key must not be null", t78Var);
        u78 u78Var = (u78) this.d;
        a85[] a85VarArr = (a85[]) this.e;
        boolean z = this.a;
        dh1 dh1Var = new dh1();
        dh1Var.d = this;
        dh1Var.b = u78Var;
        dh1Var.c = a85VarArr;
        dh1Var.a = z;
        return new j27((Object) dh1Var, (Object) new iik(this, t78Var), (byte) 24);
    }

    public final boolean b(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentD;
        int i6;
        int i7;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.d;
        if (this.a && (viewParentD = d(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    int[] iArr4 = (int[]) this.e;
                    if (iArr4 == null) {
                        iArr4 = new int[2];
                        this.e = iArr4;
                    }
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentD instanceof d9a) {
                    ((d9a) viewParentD).h(nestedScrollView, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentD instanceof c9a) {
                        ((c9a) viewParentD).a(nestedScrollView, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentD.onNestedScroll(nestedScrollView, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final void c(bmb bmbVar, boolean z) {
        qmb qmbVar = (qmb) this.e;
        List list = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((jmb) list.get(i)).q()) {
                k(bmbVar);
                return;
            }
        }
        dh7 dh7Var = (dh7) this.b;
        if (dh7Var == null) {
            ds.r("layoutCoordinates not set");
            return;
        }
        fcb.V(bmbVar, dh7Var.Y(0L), new xva(this, qmbVar, (byte) 3), false);
        if (((pmb) this.c) == pmb.t) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((jmb) list.get(i2)).a();
                }
            }
            q67 q67Var = bmbVar.b;
            if (q67Var != null) {
                q67Var.c = !qmbVar.u;
            }
        }
    }

    public final ViewParent d(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    public final void e() {
        qmb qmbVar = (qmb) this.e;
        if (((pmb) this.c) == pmb.t) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            ((ez) qmbVar.b()).j(motionEventObtain);
            motionEventObtain.recycle();
        }
        this.c = pmb.q;
        qmbVar.u = false;
        this.d = null;
        this.a = false;
    }

    public final void f(bmb bmbVar, cmb cmbVar) {
        boolean z;
        boolean z2;
        boolean z3;
        byte b;
        qmb qmbVar = (qmb) this.e;
        q67 q67Var = bmbVar.b;
        if ((q67Var != null ? q67Var.b() : null) == amb.w && ((b = bmbVar.f) == 4 || b == 5)) {
            if (b == 5) {
                this.a = true;
                return;
            }
            return;
        }
        List list = bmbVar.a;
        byte b2 = bmbVar.f;
        boolean z4 = b2 == 10 || b2 == 12;
        if (z4) {
            z = false;
            break;
        }
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            jmb jmbVar = (jmb) list.get(i);
            if (q7b.C(jmbVar) || q7b.E(jmbVar)) {
                z = false;
                break;
            }
            i++;
        }
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = true;
                break;
            } else {
                if (((jmb) list.get(i2)).q()) {
                    z2 = false;
                    break;
                }
                i2++;
            }
        }
        if (!qmbVar.u && !z4) {
            int size3 = list.size();
            int i3 = 0;
            while (true) {
                if (i3 < size3) {
                    jmb jmbVar2 = (jmb) list.get(i3);
                    if (!q7b.C(jmbVar2) && !q7b.E(jmbVar2)) {
                        i3++;
                    }
                } else if (!z2) {
                    z3 = false;
                    break;
                }
                z3 = true;
                break;
            }
        } else {
            z3 = true;
            break;
        }
        pmb pmbVar = (pmb) this.c;
        pmb pmbVar2 = pmb.u;
        cmb cmbVar2 = cmb.u;
        if (pmbVar != pmbVar2) {
            if (cmbVar == cmb.q && z3) {
                this.d = bmbVar;
                c(bmbVar, !z || qmbVar.u);
            }
            if (cmbVar == cmb.t && z && bmbVar == ((bmb) this.d) && qmbVar.u) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((jmb) list.get(i4)).a();
                }
            }
            if (cmbVar == cmbVar2 && !z3 && bmbVar != ((bmb) this.d)) {
                c(bmbVar, true);
            }
        }
        if (cmbVar == cmbVar2) {
            boolean z5 = this.a;
            pmb pmbVar3 = pmb.q;
            if (!z5 || bmbVar.f == 12) {
                int size5 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size5) {
                        if (!q7b.E((jmb) list.get(i5))) {
                            if (bmbVar.f == 12) {
                                break;
                            } else {
                                break;
                            }
                        }
                        i5++;
                    }
                    this.c = pmbVar3;
                    qmbVar.u = false;
                    this.d = null;
                    this.a = false;
                    break;
                }
            } else {
                if (((pmb) this.c) == pmb.t) {
                    k(bmbVar);
                }
                this.c = pmbVar3;
                qmbVar.u = false;
                this.d = null;
                this.a = false;
            }
            if (bmbVar == ((bmb) this.d) && z) {
                int size6 = list.size();
                for (int i6 = 0; i6 < size6; i6++) {
                    if (((jmb) list.get(i6)).q()) {
                        if (qmbVar.u) {
                            break;
                        }
                        k(bmbVar);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((jmb) list.get(i7)).a();
                }
            }
        }
    }

    public final void g(qzk qzkVar) {
        this.b = qzkVar;
    }

    public final void h() {
        this.a = false;
    }

    public final void i(a85... a85VarArr) {
        this.e = a85VarArr;
    }

    public final void j(dh7 dh7Var) {
        this.b = dh7Var;
    }

    public final void k(bmb bmbVar) {
        if (((pmb) this.c) == pmb.t) {
            dh7 dh7Var = (dh7) this.b;
            if (dh7Var == null) {
                ds.r("layoutCoordinates not set");
                return;
            }
            fcb.V(bmbVar, dh7Var.Y(0L), new o69(this.e, (byte) 20), true);
        }
        this.c = pmb.u;
    }

    public final void l() {
        this.c = j7k.q;
    }

    public final void m(int i, int i2) {
        if (i < 0.0f) {
            m17.a("Index should be non-negative (" + i + ")");
        }
        ((c4b) this.b).i(i);
        ((qm7) this.e).b(i);
        ((c4b) this.c).i(i2);
    }

    public final void n(u78 u78Var) {
        this.d = u78Var;
    }
}
