package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class mq5 extends FrameLayout {
    public final ArrayList q;
    public final ArrayList t;
    public View.OnApplyWindowInsetsListener u;
    public boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq5(Context context, AttributeSet attributeSet, wq5 wq5Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.q = new ArrayList();
        this.t = new ArrayList();
        this.v = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, npc.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        iq5 iq5VarA = wq5Var.A(id);
        if (classAttribute != null && iq5VarA == null) {
            if (id == -1) {
                ds.r(lra.p("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            rq5 rq5VarC = wq5Var.C();
            context.getClassLoader();
            iq5 iq5VarX = iq5.x(rq5VarC.a.t.v, classAttribute);
            iq5VarX.getClass();
            iq5VarX.J();
            iv0 iv0Var = new iv0(wq5Var);
            iv0Var.m();
            iv0Var.b(this, iq5VarX, string);
            iv0Var.f();
        }
        ArrayList arrayListT = wq5Var.c.t();
        int size = arrayListT.size();
        while (i < size) {
            Object obj = arrayListT.get(i);
            i++;
            ((cr5) obj).getClass();
            getId();
        }
    }

    public final void a(View view) {
        if (this.t.contains(view)) {
            this.q.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof iq5 ? (iq5) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            fn2.e(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        hak hakVarC;
        windowInsets.getClass();
        hak hakVarC2 = hak.c(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.u;
        if (onApplyWindowInsetsListener != null) {
            hakVarC = hak.c(zr4.K(onApplyWindowInsetsListener, this, windowInsets), null);
        } else {
            WeakHashMap weakHashMap = dzi.a;
            WindowInsets windowInsetsB = hakVarC2.b();
            if (windowInsetsB != null && !windowInsetsB.equals(windowInsetsB)) {
                hakVarC2 = hak.c(windowInsetsB, this);
            }
            hakVarC = hakVarC2;
        }
        if (!hakVarC.a.s()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                dzi.b(getChildAt(i), hakVarC);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.v) {
            ArrayList arrayList = this.q;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.v) {
            ArrayList arrayList = this.q;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.t.remove(view);
        if (this.q.remove(view)) {
            this.v = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends iq5> F getFragment() {
        iq5 iq5Var;
        lq5 lq5Var;
        wq5 wq5VarN;
        View view = this;
        while (true) {
            if (view == null) {
                iq5Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            iq5Var = tag instanceof iq5 ? (iq5) tag : null;
            if (iq5Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (iq5Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    lq5Var = null;
                    break;
                }
                if (context instanceof lq5) {
                    lq5Var = (lq5) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (lq5Var == null) {
                qp3.h(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            wq5VarN = lq5Var.n();
        } else {
            if (!iq5Var.y()) {
                throw new IllegalStateException("The Fragment " + iq5Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            wq5VarN = iq5Var.l();
        }
        return (F) wq5VarN.A(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.v = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.u = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.t.add(view);
        }
        super.startViewTransition(view);
    }
}
