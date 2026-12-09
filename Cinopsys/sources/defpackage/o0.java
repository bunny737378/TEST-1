package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.cinopsys.movieshows.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 extends ViewGroup {
    public boolean A;
    public boolean B;
    public WeakReference q;
    public IBinder t;
    public volatile qfk u;
    public final Object v;
    public boolean w;
    public l13 x;
    public x03 y;
    public ma0 z;

    public o0(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.v = new Object();
        ev evVar = new ev(this, (byte) 1);
        addOnAttachStateChangeListener(evVar);
        vbd vbdVar = new vbd((byte) 21);
        nal.s(this).a.add(vbdVar);
        this.z = new ma0((Object) this, (Object) evVar, (Object) vbdVar, (byte) 13);
    }

    private final void setParentContext(l13 l13Var) {
        if (this.x != l13Var) {
            this.x = l13Var;
            if (l13Var != null) {
                this.q = null;
            }
            synchronized (this.v) {
                qfk qfkVar = this.u;
                if (qfkVar != null) {
                    qfkVar.a();
                    this.u = null;
                    if (isAttachedToWindow()) {
                        f();
                    }
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.t != iBinder) {
            this.t = iBinder;
            this.q = null;
        }
    }

    public abstract void a(int i, uu5 uu5Var);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.y == null) {
                gt gtVar = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof gt) {
                        gtVar = (gt) childAt;
                    }
                }
                if (gtVar != null) {
                    gtVar.setComposeViewContext(l(leg.j0(this), gtVar.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                f();
            }
        }
    }

    public final void c() {
        if (!this.w) {
            throw new UnsupportedOperationException(lra.p("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported"));
        }
    }

    public final void d() {
        x03 x03Var;
        if (this.x != null || isAttachedToWindow() || ((x03Var = this.y) != null && x03Var.a.isAttachedToWindow())) {
            f();
        } else {
            ds.r("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public final void e() {
        synchronized (this.v) {
            View childAt = getChildAt(0);
            gt gtVar = childAt instanceof gt ? (gt) childAt : null;
            if (gtVar != null && gtVar.X0) {
                gtVar.q.b();
                gtVar.X0 = false;
            }
            qfk qfkVar = this.u;
            if (qfkVar != null) {
                qfkVar.a();
            }
            this.u = null;
            requestLayout();
        }
    }

    public final void f() {
        if (this.u == null) {
            synchronized (this.v) {
                if (this.u == null && !this.w) {
                    this.w = true;
                    byte b = 0;
                    try {
                        Trace.beginSection("Compose:initializeView");
                        try {
                            x03 x03VarI = this.y;
                            if (x03VarI == null) {
                                x03VarI = i();
                            }
                            this.u = tfk.a(this, x03VarI, new cz2(-2086174082, true, new m0(this, b)));
                            Trace.endSection();
                            this.w = false;
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        this.w = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public void g(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m22getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        om0 om0Var = tag instanceof om0 ? (om0) tag : null;
        if (om0Var != null) {
            return om0Var.b();
        }
        return 1;
    }

    public final x03 getComposeViewContext$androidx_compose_ui_ui() {
        return this.y;
    }

    public final boolean getHasComposition() {
        return this.u != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.A;
    }

    public void h(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public final x03 i() {
        x03 composeViewContext;
        wzi wziVar;
        wzi wziVar2 = null;
        if (getChildCount() != 0) {
            View childAt = getChildAt(0);
            gt gtVar = childAt instanceof gt ? (gt) childAt : null;
            if (gtVar != null) {
                composeViewContext = gtVar.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        } else {
            composeViewContext = null;
        }
        View viewJ0 = leg.j0(this);
        x03 x03VarN0 = leg.n0(viewJ0);
        if (x03VarN0 != null) {
            return l(viewJ0, x03VarN0);
        }
        l13 l13VarK = k();
        ns7 ns7VarN = tl8.n(viewJ0);
        if (ns7VarN == null) {
            ns7VarN = composeViewContext != null ? composeViewContext.d() : null;
            if (ns7VarN == null) {
                ds.r("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        ns7 ns7Var = ns7VarN;
        cnd cndVarZ = ul8.z(viewJ0);
        if (cndVarZ == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                cndVarZ = composeViewContext.e;
                cndVarZ.getClass();
            } else {
                cndVarZ = null;
            }
            if (cndVarZ == null) {
                ds.r("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        cnd cndVar = cndVarZ;
        wzi wziVarB = ayc.B(viewJ0);
        if (wziVarB == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                wziVar2 = composeViewContext.f;
            }
            wziVar = wziVar2;
        } else {
            wziVar = wziVarB;
        }
        x03 x03Var = new x03(leg.n0(leg.j0(viewJ0)), viewJ0, l13VarK, ns7Var, cndVar, wziVar);
        viewJ0.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(x03Var));
        return x03Var;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.B || super.isTransitionGroup();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [l13] */
    /* JADX WARN: Type inference failed for: r0v1, types: [l13] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [l13] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [p0d] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    public final l13 k() {
        l13 l13Var;
        ?? A = this.x;
        if (A == 0) {
            A = ebk.a(this);
            if (A == 0) {
                Object parent = getParent();
                A = A;
                while (A == 0 && (parent instanceof View)) {
                    View view = (View) parent;
                    l13 l13VarA = ebk.a(view);
                    parent = e77.C(view);
                    A = l13VarA;
                }
            }
            j0d j0dVar = j0d.t;
            if (A != 0) {
                ?? r3 = (!(A instanceof p0d) || ((j0d) ((p0d) A).v.getValue()).compareTo(j0dVar) > 0) ? A : 0;
                if (r3 != 0) {
                    this.q = new WeakReference(r3);
                }
            } else {
                A = 0;
            }
            if (A == 0) {
                WeakReference weakReference = this.q;
                if (weakReference == null || (l13Var = (l13) weakReference.get()) == null) {
                    A = 0;
                } else {
                    boolean z = l13Var instanceof p0d;
                    A = l13Var;
                    if (z) {
                        int iCompareTo = ((j0d) ((p0d) l13Var).v.getValue()).compareTo(j0dVar);
                        A = l13Var;
                        if (iCompareTo <= 0) {
                            A = 0;
                        }
                    }
                }
                if (A == 0) {
                    A = ebk.b(this);
                    ?? r2 = ((j0d) A.v.getValue()).compareTo(j0dVar) > 0 ? A : 0;
                    if (r2 != 0) {
                        this.q = new WeakReference(r2);
                    }
                }
            }
        }
        return A;
    }

    public final x03 l(View view, x03 x03Var) {
        l13 l13VarK = k();
        ns7 ns7VarN = tl8.n(view);
        wzi wziVarB = ayc.B(view);
        cnd cndVarZ = ul8.z(view);
        if (l13VarK == x03Var.c() && ns7VarN == x03Var.d()) {
            x03Var.g();
            if (wziVarB == x03Var.f) {
                x03Var.g();
                cnd cndVar = x03Var.e;
                cndVar.getClass();
                if (cndVarZ == cndVar) {
                    return x03Var;
                }
            }
        }
        if (l13VarK.k() != x03Var.c().k()) {
            e();
        }
        if (ns7VarN == null) {
            ns7VarN = x03Var.d();
        }
        ns7 ns7Var = ns7VarN;
        if (cndVarZ == null) {
            x03Var.g();
            cndVarZ = x03Var.e;
            cndVarZ.getClass();
        }
        x03 x03Var2 = new x03(x03Var, view, l13VarK, ns7Var, cndVarZ, wziVarB);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(x03Var2));
        return x03Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        y3a y3aVar = ebk.a;
        Object objC = e77.C(this);
        View view = this;
        while (objC instanceof View) {
            View view2 = (View) objC;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objC = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new n0(this, (byte) 0));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f();
        h(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m23setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, om0.a(i));
    }

    public final void setComposeViewContext$androidx_compose_ui_ui(x03 x03Var) {
        if (this.y != x03Var) {
            this.y = x03Var;
            qfk qfkVar = this.u;
            boolean z = (qfkVar == null || qfkVar.t.x()) ? false : true;
            e();
            View childAt = getChildAt(0);
            gt gtVar = childAt instanceof gt ? (gt) childAt : null;
            if (x03Var != null) {
                if (gtVar != null) {
                    gtVar.setComposeViewContext(x03Var);
                }
                if (z) {
                    f();
                }
            }
        }
    }

    public final void setParentCompositionContext(l13 l13Var) {
        setParentContext(l13Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.A = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((gt) ((t0b) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.B = true;
    }

    public final void setViewCompositionStrategy(ezi eziVar) {
        ma0 ma0Var = this.z;
        if (ma0Var != null) {
            ma0Var.b();
        }
        ((jn4) eziVar).getClass();
        ev evVar = new ev(this, (byte) 1);
        addOnAttachStateChangeListener(evVar);
        vbd vbdVar = new vbd((byte) 21);
        nal.s(this).a.add(vbdVar);
        this.z = new ma0((Object) this, (Object) evVar, (Object) vbdVar, (byte) 13);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        c();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        c();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        c();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
