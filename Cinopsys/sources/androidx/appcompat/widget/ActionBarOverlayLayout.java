package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.cinopsys.movieshows.R;
import defpackage.b9k;
import defpackage.c9a;
import defpackage.d9a;
import defpackage.de;
import defpackage.ds;
import defpackage.dzi;
import defpackage.eak;
import defpackage.g0j;
import defpackage.ge;
import defpackage.hak;
import defpackage.lv3;
import defpackage.o9k;
import defpackage.p9k;
import defpackage.pc;
import defpackage.q9k;
import defpackage.qc;
import defpackage.r9k;
import defpackage.rc;
import defpackage.rpe;
import defpackage.rph;
import defpackage.s9k;
import defpackage.sc;
import defpackage.sk9;
import defpackage.t9k;
import defpackage.tc;
import defpackage.u27;
import defpackage.u9k;
import defpackage.uj9;
import defpackage.v9k;
import defpackage.wpc;
import defpackage.wyi;
import defpackage.zph;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarOverlayLayout extends ViewGroup implements c9a, d9a {
    public static final int[] a0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final hak b0;
    public static final Rect c0;
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public final Rect E;
    public final Rect F;
    public final Rect G;
    public final Rect H;
    public final Rect I;
    public boolean J;
    public boolean K;
    public hak L;
    public hak M;
    public hak N;
    public hak O;
    public rc P;
    public OverScroller Q;
    public ViewPropertyAnimator R;
    public final pc S;
    public final qc T;
    public final qc U;
    public final wpc V;
    public final tc W;
    public int q;
    public int t;
    public ContentFrameLayout u;
    public ActionBarContainer v;
    public lv3 w;
    public Drawable x;
    public boolean y;
    public boolean z;

    static {
        v9k p9kVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            p9kVar = new u9k();
        } else if (i >= 35) {
            p9kVar = new t9k();
        } else if (i >= 34) {
            p9kVar = new s9k();
        } else if (i >= 31) {
            p9kVar = new r9k();
        } else if (i >= 30) {
            p9kVar = new q9k();
        } else {
            p9kVar = i >= 29 ? new p9k() : new o9k();
        }
        p9kVar.h(u27.b(0, 1, 0, 1));
        b0 = p9kVar.b();
        c0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.t = 0;
        this.E = new Rect();
        this.F = new Rect();
        this.G = new Rect();
        this.H = new Rect();
        this.I = new Rect();
        this.J = true;
        this.K = false;
        hak hakVar = hak.b;
        this.L = hakVar;
        this.M = hakVar;
        this.N = hakVar;
        this.O = hakVar;
        this.S = new pc(this);
        this.T = new qc(this, (byte) 0);
        this.U = new qc(this, (byte) 1);
        k(context);
        this.V = new wpc((byte) 3);
        tc tcVar = new tc(context);
        tcVar.setWillNotDraw(true);
        this.W = tcVar;
        addView(tcVar);
    }

    public static boolean p(View view, int i, int i2, int i3, int i4) {
        boolean z;
        sc scVar = (sc) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) scVar).leftMargin != i) {
            ((ViewGroup.MarginLayoutParams) scVar).leftMargin = i;
            z = true;
        } else {
            z = false;
        }
        if (((ViewGroup.MarginLayoutParams) scVar).topMargin != i2) {
            ((ViewGroup.MarginLayoutParams) scVar).topMargin = i2;
            z = true;
        }
        if (((ViewGroup.MarginLayoutParams) scVar).rightMargin != i3) {
            ((ViewGroup.MarginLayoutParams) scVar).rightMargin = i3;
            z = true;
        }
        if (((ViewGroup.MarginLayoutParams) scVar).bottomMargin == i4) {
            return z;
        }
        ((ViewGroup.MarginLayoutParams) scVar).bottomMargin = i4;
        return true;
    }

    @Override // defpackage.c9a
    public final void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(nestedScrollView, i, i2, i3, i4);
        }
    }

    public final boolean b() {
        ActionMenuView actionMenuView;
        o();
        Toolbar toolbar = ((zph) this.w).a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.q) != null && actionMenuView.K;
    }

    public final void c() {
        ge geVar;
        o();
        ActionMenuView actionMenuView = ((zph) this.w).a.q;
        if (actionMenuView == null || (geVar = actionMenuView.L) == null) {
            return;
        }
        geVar.g();
        de deVar = geVar.L;
        if (deVar == null || !deVar.b()) {
            return;
        }
        deVar.i.dismiss();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof sc;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.x != null) {
            if (this.v.getVisibility() == 0) {
                translationY = (int) (this.v.getTranslationY() + this.v.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.x.setBounds(0, translationY, getWidth(), this.x.getIntrinsicHeight() + translationY);
            this.x.draw(canvas);
        }
    }

    @Override // defpackage.c9a
    public final boolean e(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // defpackage.c9a
    public final void f(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.c9a
    public final void g(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new sc(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new sc(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.v;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        wpc wpcVar = this.V;
        return wpcVar.t | wpcVar.u;
    }

    public CharSequence getTitle() {
        o();
        return ((zph) this.w).a.getTitle();
    }

    @Override // defpackage.d9a
    public final void h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        a(nestedScrollView, i, i2, i3, i4, i5);
    }

    public final void i() {
        removeCallbacks(this.T);
        removeCallbacks(this.U);
        ViewPropertyAnimator viewPropertyAnimator = this.R;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final boolean j() {
        ge geVar;
        o();
        ActionMenuView actionMenuView = ((zph) this.w).a.q;
        return (actionMenuView == null || (geVar = actionMenuView.L) == null || !geVar.g()) ? false : true;
    }

    public final void k(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(a0);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.x = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.Q = new OverScroller(context);
    }

    public final void l(int i) {
        o();
        if (i == 2) {
            ((zph) this.w).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((zph) this.w).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final boolean m() {
        ge geVar;
        o();
        ActionMenuView actionMenuView = ((zph) this.w).a.q;
        if (actionMenuView == null || (geVar = actionMenuView.L) == null) {
            return false;
        }
        return geVar.M != null || geVar.j();
    }

    public final boolean n() {
        ge geVar;
        o();
        ActionMenuView actionMenuView = ((zph) this.w).a.q;
        return (actionMenuView == null || (geVar = actionMenuView.L) == null || !geVar.j()) ? false : true;
    }

    public final void o() {
        lv3 wrapper;
        if (this.u == null) {
            this.u = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.v = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof lv3) {
                wrapper = (lv3) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    ds.r("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.w = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean zP;
        o();
        int windowSystemUiVisibility = getWindowSystemUiVisibility();
        boolean z = true;
        boolean z2 = (windowSystemUiVisibility & 256) != 0;
        boolean z3 = (windowSystemUiVisibility & 1536) != 0;
        WeakHashMap weakHashMap = dzi.a;
        tc tcVar = this.W;
        hak hakVar = b0;
        Rect rect = this.I;
        wyi.b(tcVar, hakVar, rect);
        boolean zEquals = rect.equals(c0);
        this.J = !zEquals;
        boolean z4 = zEquals || (z2 && z3);
        this.K = z4;
        rc rcVar = this.P;
        if (rcVar != null) {
            ((b9k) rcVar).o = (z2 || z4) ? false : true;
        }
        hak hakVarC = hak.c(windowInsets, this);
        eak eakVar = hakVarC.a;
        u27 u27VarN = eakVar.n();
        int i = u27VarN.a;
        int i2 = u27VarN.a;
        int i3 = u27VarN.b;
        int i4 = u27VarN.c;
        this.H.set(i, i3, i4, u27VarN.d);
        if (this.K) {
            u27 u27VarI = eakVar.i(2);
            int i5 = u27VarI.a;
            int i6 = u27VarI.c;
            this.v.setPadding(i2 - i5, i3, i4 - i6, 0);
            zP = p(this.v, u27VarI.a, 0, i6, 0);
        } else {
            this.v.setPadding(0, 0, 0, 0);
            zP = p(this.v, i2, i3, i4, 0);
        }
        Rect rect2 = this.E;
        wyi.b(this, hakVarC, rect2);
        hak hakVarR = eakVar.r(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.L = hakVarR;
        if (!this.M.equals(hakVarR)) {
            this.M = this.L;
            zP = true;
        }
        Rect rect3 = this.F;
        if (rect3.equals(rect2)) {
            z = zP;
        } else {
            rect3.set(rect2);
        }
        if (z) {
            requestLayout();
        }
        return eakVar.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k(getContext());
        WeakHashMap weakHashMap = dzi.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                sc scVar = (sc) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) scVar).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) scVar).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        v9k p9kVar;
        o();
        measureChildWithMargins(this.v, i, 0, i2, 0);
        sc scVar = (sc) this.v.getLayoutParams();
        int iMax = Math.max(0, this.v.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) scVar).leftMargin + ((ViewGroup.MarginLayoutParams) scVar).rightMargin);
        int iMax2 = Math.max(0, this.v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) scVar).topMargin + ((ViewGroup.MarginLayoutParams) scVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.v.getMeasuredState());
        WeakHashMap weakHashMap = dzi.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.q;
            if (this.K) {
                measuredHeight += this.H.top;
            }
            if (this.z && this.v.getTabContainer() != null) {
                measuredHeight += this.q;
            }
        } else {
            measuredHeight = this.v.getVisibility() != 8 ? this.v.getMeasuredHeight() : 0;
        }
        Rect rect = this.E;
        Rect rect2 = this.G;
        rect2.set(rect);
        hak hakVar = this.L;
        this.N = hakVar;
        if (this.y || z || !this.J) {
            u27 u27VarB = this.K ? u27.b(hakVar.a.n().a, Math.max(this.N.a.n().b, measuredHeight), this.N.a.n().c, Math.max(this.N.a.n().d, 0)) : u27.b(hakVar.a.n().a, this.N.a.n().b + measuredHeight, this.N.a.n().c, this.N.a.n().d);
            hak hakVar2 = this.N;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                p9kVar = new u9k(hakVar2);
            } else if (i3 >= 35) {
                p9kVar = new t9k(hakVar2);
            } else if (i3 >= 34) {
                p9kVar = new s9k(hakVar2);
            } else if (i3 >= 31) {
                p9kVar = new r9k(hakVar2);
            } else if (i3 >= 30) {
                p9kVar = new q9k(hakVar2);
            } else {
                p9kVar = i3 >= 29 ? new p9k(hakVar2) : new o9k(hakVar2);
            }
            p9kVar.h(u27VarB);
            this.N = p9kVar.b();
        } else {
            boolean z2 = this.K;
            int i4 = rect2.top;
            if (z2) {
                rect2.top = Math.max(i4, measuredHeight);
                rect2.bottom = Math.max(rect2.bottom, 0);
            } else {
                rect2.top = i4 + measuredHeight;
                rect2.bottom = rect2.bottom;
            }
            this.N = this.N.a.r(0, measuredHeight, 0, 0);
        }
        p(this.u, rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (!this.O.equals(this.N)) {
            hak hakVar3 = this.N;
            this.O = hakVar3;
            dzi.b(this.u, hakVar3);
        }
        measureChildWithMargins(this.u, i, 0, i2, 0);
        sc scVar2 = (sc) this.u.getLayoutParams();
        int iMax3 = Math.max(iMax, this.u.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) scVar2).leftMargin + ((ViewGroup.MarginLayoutParams) scVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) scVar2).topMargin + ((ViewGroup.MarginLayoutParams) scVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.u.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.A || !z) {
            return false;
        }
        this.Q.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.Q.getFinalY() > this.v.getHeight()) {
            i();
            this.U.run();
        } else {
            i();
            this.T.run();
        }
        this.B = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.C + i2;
        this.C = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        b9k b9kVar;
        g0j g0jVar;
        this.V.t = i;
        this.C = getActionBarHideOffset();
        i();
        rc rcVar = this.P;
        if (rcVar == null || (g0jVar = (b9kVar = (b9k) rcVar).s) == null) {
            return;
        }
        g0jVar.a();
        b9kVar.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.v.getVisibility() != 0) {
            return false;
        }
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.A || this.B) {
            return;
        }
        if (this.C <= this.v.getHeight()) {
            i();
            postDelayed(this.T, 600L);
        } else {
            i();
            postDelayed(this.U, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        o();
        int i2 = this.D ^ i;
        this.D = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        rc rcVar = this.P;
        if (rcVar != null) {
            b9k b9kVar = (b9k) rcVar;
            b9kVar.o = (z2 || this.K) ? false : true;
            if (z || !z2) {
                if (b9kVar.p) {
                    b9kVar.p = false;
                    b9kVar.n(true);
                }
            } else if (!b9kVar.p) {
                b9kVar.p = true;
                b9kVar.n(true);
            }
        }
        if ((i2 & 256) == 0 || this.P == null) {
            return;
        }
        WeakHashMap weakHashMap = dzi.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.t = i;
        rc rcVar = this.P;
        if (rcVar != null) {
            ((b9k) rcVar).n = i;
        }
    }

    public final void q(uj9 uj9Var, sk9 sk9Var) {
        o();
        zph zphVar = (zph) this.w;
        Toolbar toolbar = zphVar.a;
        ge geVar = zphVar.m;
        if (geVar == null) {
            geVar = new ge(toolbar.getContext());
            zphVar.m = geVar;
        }
        geVar.w = sk9Var;
        if (uj9Var == null && toolbar.q == null) {
            return;
        }
        toolbar.f();
        uj9 uj9Var2 = toolbar.q.H;
        if (uj9Var2 == uj9Var) {
            return;
        }
        if (uj9Var2 != null) {
            uj9Var2.s(toolbar.f0);
            uj9Var2.s(toolbar.g0);
        }
        if (toolbar.g0 == null) {
            toolbar.g0 = new rph(toolbar);
        }
        geVar.I = true;
        Context context = toolbar.B;
        if (uj9Var != null) {
            uj9Var.c(geVar, context);
            uj9Var.c(toolbar.g0, toolbar.B);
        } else {
            geVar.k(context, null);
            toolbar.g0.k(toolbar.B, null);
            geVar.i();
            toolbar.g0.i();
        }
        toolbar.q.setPopupTheme(toolbar.C);
        toolbar.q.setPresenter(geVar);
        toolbar.f0 = geVar;
        toolbar.t();
    }

    public final void r() {
        o();
        ((zph) this.w).l = true;
    }

    public final boolean s() {
        ge geVar;
        o();
        ActionMenuView actionMenuView = ((zph) this.w).a.q;
        return (actionMenuView == null || (geVar = actionMenuView.L) == null || !geVar.l()) ? false : true;
    }

    public void setActionBarHideOffset(int i) {
        i();
        this.v.setTranslationY(-Math.max(0, Math.min(i, this.v.getHeight())));
    }

    public void setActionBarVisibilityCallback(rc rcVar) {
        this.P = rcVar;
        if (getWindowToken() != null) {
            ((b9k) this.P).n = this.t;
            int i = this.D;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = dzi.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.z = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.A) {
            this.A = z;
            if (z) {
                return;
            }
            i();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        o();
        zph zphVar = (zph) this.w;
        zphVar.d = i != 0 ? rpe.O(zphVar.a.getContext(), i) : null;
        zphVar.c();
    }

    public void setLogo(int i) {
        o();
        zph zphVar = (zph) this.w;
        zphVar.e = i != 0 ? rpe.O(zphVar.a.getContext(), i) : null;
        zphVar.c();
    }

    public void setOverlayMode(boolean z) {
        this.y = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        o();
        ((zph) this.w).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        o();
        zph zphVar = (zph) this.w;
        if (zphVar.g) {
            return;
        }
        Toolbar toolbar = zphVar.a;
        zphVar.h = charSequence;
        if ((zphVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (zphVar.g) {
                dzi.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new sc(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        o();
        zph zphVar = (zph) this.w;
        zphVar.d = drawable;
        zphVar.c();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // defpackage.c9a
    public final void d(int i, int i2, int i3, int[] iArr) {
    }
}
