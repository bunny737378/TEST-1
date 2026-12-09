package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ge implements tk9 {
    public fe A;
    public Drawable B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public de K;
    public de L;
    public zwk M;
    public ee N;
    public final Context q;
    public Context t;
    public uj9 u;
    public final LayoutInflater v;
    public sk9 w;
    public vk9 z;
    public final int x = R.layout.abc_action_menu_layout;
    public final int y = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray J = new SparseBooleanArray();
    public final ztk O = new ztk((Object) this, (byte) 3);

    public ge(Context context) {
        this.q = context;
        this.v = LayoutInflater.from(context);
    }

    @Override // defpackage.tk9
    public final void a(uj9 uj9Var, boolean z) {
        g();
        de deVar = this.L;
        if (deVar != null && deVar.b()) {
            deVar.i.dismiss();
        }
        sk9 sk9Var = this.w;
        if (sk9Var != null) {
            sk9Var.a(uj9Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(zj9 zj9Var, View view, ViewGroup viewGroup) {
        View actionView = zj9Var.getActionView();
        if (actionView == null || zj9Var.e()) {
            uk9 uk9Var = view instanceof uk9 ? (uk9) view : (uk9) this.v.inflate(this.y, viewGroup, false);
            uk9Var.a(zj9Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) uk9Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.z);
            ee eeVar = this.N;
            if (eeVar == null) {
                eeVar = new ee(this);
                this.N = eeVar;
            }
            actionMenuItemView.setPopupCallback(eeVar);
            actionView = (View) uk9Var;
        }
        actionView.setVisibility(zj9Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ie)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tk9
    public final boolean c(qdg qdgVar) {
        boolean z;
        if (qdgVar.hasVisibleItems()) {
            qdg qdgVar2 = qdgVar;
            while (true) {
                uj9 uj9Var = qdgVar2.z;
                if (uj9Var == this.u) {
                    break;
                }
                qdgVar2 = (qdg) uj9Var;
            }
            zj9 zj9Var = qdgVar2.A;
            ViewGroup viewGroup = (ViewGroup) this.z;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof uk9) && ((uk9) childAt).getItemData() == zj9Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                int size = qdgVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = qdgVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                de deVar = new de(this, this.t, qdgVar, view);
                this.L = deVar;
                deVar.g = z;
                jk9 jk9Var = deVar.i;
                if (jk9Var != null) {
                    jk9Var.o(z);
                }
                de deVar2 = this.L;
                if (!deVar2.b()) {
                    if (deVar2.e == null) {
                        ds.r("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    deVar2.d(0, 0, false, false);
                }
                sk9 sk9Var = this.w;
                if (sk9Var != null) {
                    sk9Var.n(qdgVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tk9
    public final boolean d() {
        ArrayList arrayListM;
        int size;
        int i;
        boolean z;
        boolean z2;
        uj9 uj9Var = this.u;
        View view = null;
        if (uj9Var != null) {
            arrayListM = uj9Var.m();
            size = arrayListM.size();
        } else {
            arrayListM = null;
            size = 0;
        }
        int i2 = this.H;
        int i3 = this.G;
        ViewGroup viewGroup = (ViewGroup) this.z;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            zj9 zj9Var = (zj9) arrayListM.get(i4);
            int i7 = zj9Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z3 = true;
            }
            if (this.I && zj9Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (this.D && (z3 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.J;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            zj9 zj9Var2 = (zj9) arrayListM.get(i9);
            int i11 = zj9Var2.y;
            boolean z4 = (i11 & 2) == i ? z : false;
            int i12 = zj9Var2.b;
            if (z4) {
                View viewB = b(zj9Var2, view, viewGroup);
                viewB.measure(0, 0);
                int measuredWidth = viewB.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                zj9Var2.f(z);
                z2 = z;
            } else if ((i11 & 1) == z) {
                boolean z5 = sparseBooleanArray.get(i12);
                boolean z6 = ((i8 > 0 || z5) && i3 > 0) ? z : false;
                if (z6) {
                    View viewB2 = b(zj9Var2, view, viewGroup);
                    viewB2.measure(0, 0);
                    int measuredWidth2 = viewB2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z6 &= i3 + i10 > 0 ? z : false;
                }
                if (z6 && i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                } else if (z5) {
                    sparseBooleanArray.put(i12, false);
                    int i13 = 0;
                    while (i13 < i9) {
                        zj9 zj9Var3 = (zj9) arrayListM.get(i13);
                        if (zj9Var3.b == i12) {
                            if ((zj9Var3.x & 32) == 32) {
                                i8++;
                            }
                            zj9Var3.f(false);
                        }
                        i13++;
                        z = z;
                    }
                }
                z2 = z;
                if (z6) {
                    i8--;
                }
                zj9Var2.f(z6);
            } else {
                z2 = z;
                zj9Var2.f(false);
            }
            i9++;
            z = z2;
            view = null;
            i = 2;
        }
        return z;
    }

    @Override // defpackage.tk9
    public final boolean e(zj9 zj9Var) {
        return false;
    }

    @Override // defpackage.tk9
    public final void f(sk9 sk9Var) {
        throw null;
    }

    public final boolean g() {
        Object obj;
        zwk zwkVar = this.M;
        if (zwkVar != null && (obj = this.z) != null) {
            ((View) obj).removeCallbacks(zwkVar);
            this.M = null;
            return true;
        }
        de deVar = this.K;
        if (deVar == null) {
            return false;
        }
        if (deVar.b()) {
            deVar.i.dismiss();
        }
        return true;
    }

    @Override // defpackage.tk9
    public final boolean h(zj9 zj9Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tk9
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.z;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            uj9 uj9Var = this.u;
            if (uj9Var != null) {
                uj9Var.j();
                ArrayList arrayListM = this.u.m();
                int size = arrayListM.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    zj9 zj9Var = (zj9) arrayListM.get(i2);
                    if ((zj9Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        zj9 itemData = childAt instanceof uk9 ? ((uk9) childAt).getItemData() : null;
                        View viewB = b(zj9Var, childAt, viewGroup);
                        if (zj9Var != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.z).addView(viewB, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.A) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.z).requestLayout();
        uj9 uj9Var2 = this.u;
        if (uj9Var2 != null) {
            uj9Var2.j();
            ArrayList arrayList2 = uj9Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ak9 ak9Var = ((zj9) arrayList2.get(i3)).A;
            }
        }
        uj9 uj9Var3 = this.u;
        if (uj9Var3 != null) {
            uj9Var3.j();
            arrayList = uj9Var3.j;
        }
        if (this.D && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((zj9) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        fe feVar = this.A;
        if (z) {
            if (feVar == null) {
                feVar = new fe(this, this.q);
                this.A = feVar;
            }
            ViewGroup viewGroup3 = (ViewGroup) feVar.getParent();
            if (viewGroup3 != this.z) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.A);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.z;
                fe feVar2 = this.A;
                actionMenuView.getClass();
                ie ieVarI = ActionMenuView.i();
                ieVarI.a = true;
                actionMenuView.addView(feVar2, ieVarI);
            }
        } else if (feVar != null) {
            Object parent = feVar.getParent();
            Object obj = this.z;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.A);
            }
        }
        ((ActionMenuView) this.z).setOverflowReserved(this.D);
    }

    public final boolean j() {
        de deVar = this.K;
        return deVar != null && deVar.b();
    }

    @Override // defpackage.tk9
    public final void k(Context context, uj9 uj9Var) {
        this.t = context;
        LayoutInflater.from(context);
        this.u = uj9Var;
        Resources resources = context.getResources();
        if (!this.E) {
            this.D = true;
        }
        int i = 2;
        this.F = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.H = i;
        int measuredWidth = this.F;
        if (this.D) {
            if (this.A == null) {
                fe feVar = new fe(this, this.q);
                this.A = feVar;
                if (this.C) {
                    feVar.setImageDrawable(this.B);
                    this.B = null;
                    this.C = false;
                }
                this.A.measure(0, 0);
            }
            measuredWidth -= this.A.getMeasuredWidth();
        } else {
            this.A = null;
        }
        this.G = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        uj9 uj9Var;
        boolean z = false;
        if (this.D && !j() && (uj9Var = this.u) != null && this.z != null && this.M == null) {
            uj9Var.j();
            if (!uj9Var.j.isEmpty()) {
                zwk zwkVar = new zwk(this, new de(this, this.t, this.u, this.A), z, (byte) 1);
                this.M = zwkVar;
                ((View) this.z).post(zwkVar);
                return true;
            }
        }
        return false;
    }
}
