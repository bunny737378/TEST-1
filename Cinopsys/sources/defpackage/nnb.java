package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.cinopsys.movieshows.R;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class nnb extends o0 implements d6a {
    public static final wva b0 = new wva((byte) 21);
    public et5 C;
    public rnb D;
    public String E;
    public final View F;
    public final boolean G;
    public final okb H;
    public final WindowManager I;
    public final WindowManager.LayoutParams J;
    public qnb K;
    public eh7 L;
    public final f4b M;
    public final f4b N;
    public w47 O;
    public final m14 P;
    public final Rect Q;
    public final pzf R;
    public final a84 S;
    public zna T;
    public final c6a U;
    public final f4b V;
    public boolean W;
    public final int[] a0;

    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    public nnb(et5 et5Var, rnb rnbVar, String str, View view, w04 w04Var, qnb qnbVar, UUID uuid, boolean z) {
        okb onbVar;
        IBinder iBinder;
        int i = Build.VERSION.SDK_INT;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        if (i >= 30) {
            onbVar = new pnb(c3 == true ? 1 : 0);
        } else {
            onbVar = i >= 29 ? new onb(c2 == true ? 1 : 0) : new okb(c == true ? 1 : 0);
        }
        super(view.getContext());
        this.C = et5Var;
        this.D = rnbVar;
        this.E = str;
        this.F = view;
        this.G = z;
        this.H = onbVar;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.I = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        rnb rnbVar2 = this.D;
        boolean zB = ww.b(view);
        boolean z2 = rnbVar2.b;
        int i2 = rnbVar2.a;
        if (z2) {
            if (zB) {
                i2 |= 8192;
            } else if (!zB) {
                i2 &= -8193;
            }
        }
        layoutParams.flags = i2;
        if (i >= 31 && !Float.isNaN(this.D.h)) {
            knb.a.a(layoutParams, w04Var.N0(this.D.h));
        }
        if (!Float.isNaN(this.D.i)) {
            float f = this.D.i;
            int i3 = layoutParams.flags;
            if (f > 0.0f) {
                layoutParams.flags = i3 | 2;
                layoutParams.dimAmount = f;
            } else {
                layoutParams.flags = i3 & (-3);
                layoutParams.dimAmount = 0.0f;
            }
        }
        rnb rnbVar3 = this.D;
        layoutParams.type = rnbVar3.f;
        IBinder iBinder2 = rnbVar3.g;
        ViewGroup.LayoutParams layoutParams2 = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
        IBinder applicationWindowToken = view.getApplicationWindowToken();
        if (layoutParams3 == null) {
            iBinder = null;
        } else {
            int i4 = layoutParams3.type;
            layoutParams3 = (1000 > i4 || i4 >= 2000) ? null : layoutParams3;
            if (layoutParams3 != null) {
                iBinder = layoutParams3.token;
            } else {
                iBinder = null;
            }
        }
        if (iBinder2 == null) {
            iBinder2 = iBinder == null ? applicationWindowToken : iBinder;
        }
        layoutParams.token = iBinder2;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.J = layoutParams;
        this.K = qnbVar;
        this.L = eh7.q;
        this.M = tl8.B(null);
        this.N = tl8.B(null);
        this.P = gzf.a(new ok5((Object) this, (byte) 21));
        this.Q = new Rect();
        this.R = new pzf(new nw(this, (byte) 3));
        a84 a84Var = new a84();
        this.S = a84Var;
        mnb mnbVar = new mnb(this);
        c6a c6aVar = new c6a(null);
        c6a.a(c6aVar, mnbVar);
        c6aVar.b(a84Var);
        this.U = c6aVar;
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, tl8.n(view));
        setTag(R.id.view_tree_view_model_store_owner, ayc.B(view));
        setTag(R.id.view_tree_saved_state_registry_owner, ul8.z(view));
        if ((this.D.a & 8) == 0) {
            setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
        }
        c6a navigationEventDispatcher = getNavigationEventDispatcher();
        rnb rnbVar4 = this.D;
        boolean z3 = (rnbVar4.a & 8) == 0 && rnbVar4.c;
        navigationEventDispatcher.d();
        if (navigationEventDispatcher.c != z3) {
            navigationEventDispatcher.c = z3;
            navigationEventDispatcher.d.b();
        }
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(w04Var.y0(8.0f));
        setOutlineProvider(new x64((byte) 2));
        this.V = tl8.B(f81.k);
        this.a0 = new int[2];
    }

    private final ut5 getContent() {
        return (ut5) this.V.getValue();
    }

    private final w47 getDisplayBounds() {
        int i = this.D.a & 512;
        View view = this.F;
        Rect rect = this.Q;
        okb okbVar = this.H;
        if (i == 0) {
            okbVar.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            okbVar.o(view, rect);
        }
        return new w47(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final dh7 getParentLayoutCoordinates() {
        return (dh7) this.N.getValue();
    }

    public static final boolean m(nnb nnbVar) {
        dh7 parentLayoutCoordinates = nnbVar.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.w()) {
            parentLayoutCoordinates = null;
        }
        return (parentLayoutCoordinates == null || nnbVar.m20getPopupContentSizebOM6tXw() == null) ? false : true;
    }

    private final void setContent(ut5 ut5Var) {
        this.V.setValue(ut5Var);
    }

    private final void setParentLayoutCoordinates(dh7 dh7Var) {
        this.N.setValue(dh7Var);
    }

    @Override // defpackage.o0
    public final void a(int i, uu5 uu5Var) {
        uu5Var.k0(-857613600);
        int i2 = (uu5Var.i(this) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            getContent().p(uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(this, i, (byte) 16);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.D.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                this.S.a();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.o0
    public final void g(boolean z, int i, int i2, int i3, int i4) {
        super.g(z, i, i2, i3, i4);
        this.D.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.J;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.H.getClass();
        this.I.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }

    public final View getComposeView$androidx_compose_ui_ui() {
        return this.F;
    }

    @Override // defpackage.d6a
    public c6a getNavigationEventDispatcher() {
        return this.U;
    }

    public final WindowManager.LayoutParams getParams$androidx_compose_ui_ui() {
        return this.J;
    }

    public final eh7 getParentLayoutDirection() {
        return this.L;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final a57 m20getPopupContentSizebOM6tXw() {
        return (a57) this.M.getValue();
    }

    public final qnb getPositionProvider() {
        return this.K;
    }

    @Override // defpackage.o0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.W;
    }

    public final String getTestTag() {
        return this.E;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // defpackage.o0
    public final void h(int i, int i2) {
        this.D.getClass();
        w47 displayBounds = getDisplayBounds();
        super.h(View.MeasureSpec.makeMeasureSpec(displayBounds.e(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.b(), Integer.MIN_VALUE));
    }

    public final void n(l13 l13Var, ut5 ut5Var) {
        setParentCompositionContext(l13Var);
        setContent(ut5Var);
        this.W = true;
    }

    public final void o(et5 et5Var, rnb rnbVar, String str, eh7 eh7Var, w04 w04Var) {
        this.C = et5Var;
        this.E = str;
        int i = 0;
        if (!e77.i(this.D, rnbVar)) {
            rnbVar.getClass();
            int i2 = rnbVar.a;
            float f = rnbVar.i;
            float f2 = rnbVar.h;
            this.D = rnbVar;
            if ((i2 & 8) == 0) {
                setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
            } else {
                setTag(R.id.view_tree_navigation_event_dispatcher_owner, null);
            }
            c6a navigationEventDispatcher = getNavigationEventDispatcher();
            rnb rnbVar2 = this.D;
            boolean z = (rnbVar2.a & 8) == 0 && rnbVar2.c;
            navigationEventDispatcher.d();
            if (navigationEventDispatcher.c != z) {
                navigationEventDispatcher.c = z;
                navigationEventDispatcher.d.b();
            }
            boolean zB = ww.b(this.F);
            if (rnbVar.b) {
                if (zB) {
                    i2 |= 8192;
                } else if (!zB) {
                    i2 &= -8193;
                }
            }
            WindowManager.LayoutParams layoutParams = this.J;
            layoutParams.flags = i2;
            if (Build.VERSION.SDK_INT >= 31 && !Float.isNaN(f2)) {
                knb.a.a(layoutParams, w04Var.N0(f2));
            }
            if (!Float.isNaN(f)) {
                int i3 = layoutParams.flags;
                if (f > 0.0f) {
                    layoutParams.flags = i3 | 2;
                    layoutParams.dimAmount = f;
                } else {
                    layoutParams.flags = i3 & (-3);
                    layoutParams.dimAmount = 0.0f;
                }
            }
            this.H.getClass();
            this.I.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = eh7Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                qp3.c();
                return;
            }
            i = 1;
        }
        super.setLayoutDirection(i);
    }

    @Override // defpackage.o0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R.e();
        if (!this.D.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        x4.h(this, getNavigationEventDispatcher(), new nw(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pzf pzfVar = this.R;
        pzfVar.f();
        pzfVar.a();
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        zna znaVar = this.T;
        if (znaVar != null) {
            c6a navigationEventDispatcher = getNavigationEventDispatcher();
            navigationEventDispatcher.getClass();
            navigationEventDispatcher.d();
            if (navigationEventDispatcher.g.h(znaVar)) {
                m6a m6aVar = navigationEventDispatcher.d;
                m6aVar.getClass();
                m6aVar.k.h(znaVar);
                m6aVar.j.h(znaVar);
                m6aVar.i.h(znaVar);
                znaVar.a = null;
                znaVar.b = false;
                znaVar.d();
            }
        }
        this.T = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.D.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            et5 et5Var = this.C;
            if (et5Var != null) {
                et5Var.b();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            et5 et5Var2 = this.C;
            if (et5Var2 != null) {
                et5Var2.b();
            }
        }
        return true;
    }

    public final void p() {
        dh7 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.w()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates != null) {
                long jA = parentLayoutCoordinates.a();
                long jF = this.G ? parentLayoutCoordinates.F(0L) : parentLayoutCoordinates.e(0L);
                w47 w47VarG = jn4.g((((long) Math.round(Float.intBitsToFloat((int) (jF >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jF & 4294967295L)))) & 4294967295L), jA);
                if (w47VarG.equals(this.O)) {
                    return;
                }
                this.O = w47VarG;
                r();
            }
        }
    }

    public final void q(dh7 dh7Var) {
        setParentLayoutCoordinates(dh7Var);
        p();
    }

    public final void r() {
        a57 a57VarM20getPopupContentSizebOM6tXw;
        final w47 w47Var = this.O;
        if (w47Var == null || (a57VarM20getPopupContentSizebOM6tXw = m20getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = a57VarM20getPopupContentSizebOM6tXw.a;
        w47 displayBounds = getDisplayBounds();
        final long jB = (((long) displayBounds.b()) & 4294967295L) | (((long) displayBounds.e()) << 32);
        final n1d n1dVar = new n1d();
        n1dVar.q = 0L;
        this.R.d(this, b0, new et5() { // from class: lnb
            @Override // defpackage.et5
            public final Object b() {
                nnb nnbVar = this;
                n1dVar.q = nnbVar.K.d(jB, j, w47Var, nnbVar.L);
                return woi.a;
            }
        });
        long j2 = n1dVar.q;
        WindowManager.LayoutParams layoutParams = this.J;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        boolean z = this.D.e;
        okb okbVar = this.H;
        if (z) {
            okbVar.q(this, (int) (jB >> 32), (int) (jB & 4294967295L));
        }
        okbVar.getClass();
        this.I.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(eh7 eh7Var) {
        this.L = eh7Var;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m21setPopupContentSizefhxjrPA(a57 a57Var) {
        this.M.setValue(a57Var);
    }

    public final void setPositionProvider(qnb qnbVar) {
        this.K = qnbVar;
    }

    public final void setTestTag(String str) {
        this.E = str;
    }

    public static /* synthetic */ void getParams$androidx_compose_ui_ui$annotations() {
    }

    public o0 getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }
}
