package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.cinopsys.movieshows.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kz extends ViewGroup implements d9a, g03, u0b, una {
    public static final mh S = new mh(20);
    public gt5 A;
    public w04 B;
    public gt5 C;
    public ns7 D;
    public cnd E;
    public final int[] F;
    public long G;
    public hak H;
    public gt5 I;
    public final fz J;
    public final fz K;
    public gt5 L;
    public final int[] M;
    public int N;
    public int O;
    public final wpc P;
    public boolean Q;
    public final ci7 R;
    public final s8a q;
    public final View t;
    public final t0b u;
    public et5 v;
    public boolean w;
    public et5 x;
    public et5 y;
    public sr9 z;

    public kz(Context context, su5 su5Var, int i, s8a s8aVar, View view, t0b t0bVar) {
        super(context);
        this.q = s8aVar;
        this.t = view;
        this.u = t0bVar;
        y3a y3aVar = ebk.a;
        setTag(R.id.androidx_compose_ui_view_composition_context, su5Var);
        byte b = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        hzi hziVar = (hzi) this;
        gz gzVar = new gz(hziVar, b);
        WeakHashMap weakHashMap = dzi.a;
        n9k.a(this, gzVar);
        wyi.c(this, this);
        this.v = new y5((byte) 26);
        this.x = new y5((byte) 27);
        this.y = new y5((byte) 28);
        pr9 pr9Var = pr9.q;
        this.z = pr9Var;
        this.B = bv3.b(1.0f);
        this.F = new int[2];
        this.G = 0L;
        this.J = new fz(hziVar, b);
        byte b2 = 1;
        this.K = new fz(hziVar, b2);
        this.M = new int[2];
        this.N = Integer.MIN_VALUE;
        this.O = Integer.MIN_VALUE;
        this.P = new wpc((byte) 3);
        ci7 ci7Var = new ci7(3);
        ci7Var.H = hziVar;
        sr9 sr9VarB = a8e.b(e77.L(pr9Var, d77.a, s8aVar), true, new mh((byte) 21));
        qmb qmbVar = new qmb();
        qmbVar.q = new ez(hziVar, (byte) 2);
        uw uwVar = new uw();
        uw uwVar2 = qmbVar.t;
        if (uwVar2 != null) {
            uwVar2.t = null;
        }
        qmbVar.t = uwVar;
        uwVar.t = qmbVar;
        setOnRequestDisallowInterceptTouchEvent$androidx_compose_ui_ui(uwVar);
        sr9 sr9VarK = ayc.S(bv3.r(sr9VarB.K(qmbVar), new f5((Object) hziVar, (Object) ci7Var, (Object) hziVar, (byte) 8)), new dz(hziVar, ci7Var, b)).K(new do1(new ez(hziVar, b)));
        ci7Var.h0(this.z.K(sr9VarK));
        this.A = new z(ci7Var, sr9VarK, (byte) 15);
        ci7Var.d0(this.B);
        this.C = new j0((Object) ci7Var, (byte) 9);
        ci7Var.f0 = new dz(hziVar, ci7Var, b2);
        ci7Var.g0 = new ez(hziVar, b2);
        ci7Var.g0(new hz(hziVar, ci7Var));
        this.R = ci7Var;
    }

    private final v0b getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            j17.c("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((gt) this.u).getSnapshotObserver();
    }

    public static u27 k(u27 u27Var, int i, int i2, int i3, int i4) {
        int i5 = u27Var.a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = u27Var.b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = u27Var.c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = u27Var.d - i4;
        return u27.b(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    public static int m(int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(zsk.u(i3, i, i2), 1073741824);
        }
        if (i3 == -2 && i2 != Integer.MAX_VALUE) {
            return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        }
        if (i3 != -1 || i2 == Integer.MAX_VALUE) {
            return 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
    }

    public static final void o(hzi hziVar) {
        if (hziVar.w && hziVar.isAttachedToWindow() && hziVar.t.getParent() == hziVar) {
            v0b snapshotObserver = hziVar.getSnapshotObserver();
            snapshotObserver.a.d(hziVar, S, hziVar.v);
        }
    }

    @Override // defpackage.u0b
    public final boolean E() {
        return isAttachedToWindow();
    }

    @Override // defpackage.c9a
    public final void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (this.t.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            w8a w8aVar = this.q.a;
            w8a w8aVarU1 = w8aVar != null ? w8aVar.u1() : null;
            if (w8aVarU1 != null) {
                w8aVarU1.K0(i6, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
        }
    }

    @Override // defpackage.g03
    public final void b() {
        this.y.b();
    }

    @Override // defpackage.g03
    public final void c() {
        this.x.b();
        removeAllViewsInLayout();
    }

    @Override // defpackage.c9a
    public final void d(int i, int i2, int i3, int[] iArr) {
        if (this.t.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            int i4 = i3 == 0 ? 1 : 2;
            w8a w8aVar = this.q.a;
            w8a w8aVarU1 = w8aVar != null ? w8aVar.u1() : null;
            long jC0 = w8aVarU1 != null ? w8aVarU1.c0(i4, jFloatToRawIntBits) : 0L;
            iArr[0] = ul8.R(Float.intBitsToFloat((int) (jC0 >> 32))) * (-1);
            iArr[1] = ul8.R(Float.intBitsToFloat((int) (jC0 & 4294967295L))) * (-1);
        }
    }

    @Override // defpackage.c9a
    public final boolean e(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // defpackage.c9a
    public final void f(View view, View view2, int i, int i2) {
        wpc wpcVar = this.P;
        if (i2 == 1) {
            wpcVar.u = i;
        } else {
            wpcVar.t = i;
        }
    }

    @Override // defpackage.c9a
    public final void g(View view, int i) {
        wpc wpcVar = this.P;
        if (i == 1) {
            wpcVar.u = 0;
        } else {
            wpcVar.t = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.M;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.viewinterop.AndroidViewHolder";
    }

    public final w04 getDensity() {
        return this.B;
    }

    public final View getInteropView() {
        return this.t;
    }

    public final ci7 getLayoutNode() {
        return this.R;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.t.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final ns7 getLifecycleOwner() {
        return this.D;
    }

    public final sr9 getModifier() {
        return this.z;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        wpc wpcVar = this.P;
        return wpcVar.t | wpcVar.u;
    }

    public final gt5 getOnDensityChanged$androidx_compose_ui_ui() {
        return this.C;
    }

    public final gt5 getOnModifierChanged$androidx_compose_ui_ui() {
        return this.A;
    }

    public final gt5 getOnRequestDisallowInterceptTouchEvent$androidx_compose_ui_ui() {
        return this.L;
    }

    public final et5 getRelease() {
        return this.y;
    }

    public final et5 getReset() {
        return this.x;
    }

    public final cnd getSavedStateRegistryOwner() {
        return this.E;
    }

    public final et5 getUpdate() {
        return this.v;
    }

    public final View getView() {
        return this.t;
    }

    @Override // defpackage.d9a
    public final void h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.t.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            w8a w8aVar = this.q.a;
            w8a w8aVarU1 = w8aVar != null ? w8aVar.u1() : null;
            long jK0 = w8aVarU1 != null ? w8aVarU1.K0(i6, jFloatToRawIntBits, jFloatToRawIntBits2) : 0L;
            iArr[0] = ul8.R(Float.intBitsToFloat((int) (jK0 >> 32))) * (-1);
            iArr[1] = ul8.R(Float.intBitsToFloat((int) (jK0 & 4294967295L))) * (-1);
        }
    }

    @Override // defpackage.g03
    public final void i() {
        View view = this.t;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.x.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.Q) {
            this.R.D();
            return null;
        }
        this.t.postOnAnimation(new cf(this.K, (byte) 3));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.t.isNestedScrollingEnabled();
    }

    @Override // defpackage.una
    public final hak j(View view, hak hakVar) {
        this.H = new hak(hakVar);
        return l(hakVar);
    }

    public final hak l(hak hakVar) {
        eak eakVar = hakVar.a;
        u27 u27VarI = eakVar.i(-1);
        u27 u27Var = u27.e;
        if (!u27VarI.equals(u27Var) || !eakVar.j(-9).equals(u27Var) || eakVar.h() != null) {
            b27 b27Var = (b27) this.R.Y.d;
            if (b27Var.w0.F) {
                long J = bv3.J(b27Var.Y(0L));
                int i = (int) (J >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (J & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jA = i53.t(b27Var).a();
                int i3 = (int) (jA >> 32);
                int i4 = (int) (jA & 4294967295L);
                long j = b27Var.u;
                long J2 = bv3.J(b27Var.Y((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (J2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (J2 & 4294967295L));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return hakVar.a.r(i, i2, i5, i7);
                }
            }
        }
        return hakVar;
    }

    public final void n() {
        int i;
        int i2 = this.N;
        if (i2 == Integer.MIN_VALUE || (i = this.O) == Integer.MIN_VALUE) {
            return;
        }
        measure(i2, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J.b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.Q) {
            this.R.D();
        } else {
            this.t.postOnAnimation(new cf(this.K, (byte) 3));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.t.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.t;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.N = i;
        this.O = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.t.isNestedScrollingEnabled()) {
            return false;
        }
        i53.A(this.q.c(), null, null, new iz(z, this, qsh.a(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.t.isNestedScrollingEnabled()) {
            return false;
        }
        i53.A(this.q.c(), null, null, new jz((byte) 0, qsh.a(f * (-1.0f), f2 * (-1.0f)), null, this), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        gt5 gt5Var = this.I;
        if (gt5Var == null) {
            return true;
        }
        gt5Var.j(rect != null ? new b1d(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        gt5 gt5Var = this.L;
        if (gt5Var != null) {
            gt5Var.j(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(w04 w04Var) {
        if (w04Var != this.B) {
            this.B = w04Var;
            gt5 gt5Var = this.C;
            if (gt5Var != null) {
                gt5Var.j(w04Var);
            }
        }
    }

    public final void setLifecycleOwner(ns7 ns7Var) {
        if (ns7Var != this.D) {
            this.D = ns7Var;
            setTag(R.id.view_tree_lifecycle_owner, ns7Var);
        }
    }

    public final void setModifier(sr9 sr9Var) {
        if (sr9Var != this.z) {
            this.z = sr9Var;
            gt5 gt5Var = this.A;
            if (gt5Var != null) {
                gt5Var.j(sr9Var);
            }
        }
    }

    public final void setOnDensityChanged$androidx_compose_ui_ui(gt5 gt5Var) {
        this.C = gt5Var;
    }

    public final void setOnModifierChanged$androidx_compose_ui_ui(gt5 gt5Var) {
        this.A = gt5Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$androidx_compose_ui_ui(gt5 gt5Var) {
        this.L = gt5Var;
    }

    public final void setRelease(et5 et5Var) {
        this.y = et5Var;
    }

    public final void setReset(et5 et5Var) {
        this.x = et5Var;
    }

    public final void setSavedStateRegistryOwner(cnd cndVar) {
        if (cndVar != this.E) {
            this.E = cndVar;
            setTag(R.id.view_tree_saved_state_registry_owner, cndVar);
        }
    }

    public final void setUpdate(et5 et5Var) {
        this.v = et5Var;
        this.w = true;
        this.J.b();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
