package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.cinopsys.movieshows.R;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class y64 extends tw2 {
    public boolean A;
    public et5 w;
    public v64 x;
    public final View y;
    public final u64 z;

    public y64(et5 et5Var, v64 v64Var, View view, eh7 eh7Var, w04 w04Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), v64Var.e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.w = et5Var;
        this.x = v64Var;
        this.y = view;
        Window window = getWindow();
        if (window == null) {
            ds.r("Dialog has no window");
            throw null;
        }
        v64 v64Var2 = this.x;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = v64Var2.g;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        this.x.getClass();
        window.setBackgroundDrawableResource(android.R.color.transparent);
        v7h.p0(window, this.x.e);
        window.setGravity(17);
        if (!this.x.e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                m50.a.a(attributes2);
            }
            if (i >= 30) {
                p50 p50Var = p50.a;
                p50Var.b(attributes2, 0);
                p50Var.c(attributes2, 0);
            }
            window.setAttributes(attributes2);
        }
        u64 u64Var = new u64(getContext(), window);
        setTitle(this.x.f);
        u64Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        u64Var.setClipChildren(false);
        u64Var.setElevation(w04Var.y0(8.0f));
        u64Var.setOutlineProvider(new x64((byte) 0));
        this.z = u64Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            e(viewGroup);
        }
        setContentView(u64Var);
        u64Var.setTag(R.id.view_tree_lifecycle_owner, tl8.n(view));
        u64Var.setTag(R.id.view_tree_view_model_store_owner, ayc.B(view));
        u64Var.setTag(R.id.view_tree_saved_state_registry_owner, ul8.z(view));
        g(this.w, this.x, eh7Var, w04Var);
        goa goaVarB = b();
        ju juVar = new ju(this, (byte) 1);
        goaVarB.getClass();
        goaVarB.a(this, new hoa(juVar));
    }

    public static final void e(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof u64) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                e(viewGroup2);
            }
        }
    }

    public final void g(et5 et5Var, v64 v64Var, eh7 eh7Var, w04 w04Var) {
        int i;
        this.w = et5Var;
        this.x = v64Var;
        z0e z0eVar = v64Var.c;
        float f = v64Var.j;
        float f2 = v64Var.i;
        float f3 = v64Var.h;
        boolean zB = ww.b(this.y);
        int iOrdinal = z0eVar.ordinal();
        int i2 = 0;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zB = true;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                zB = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal2 = eh7Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else {
            if (iOrdinal2 != 1) {
                qp3.c();
                return;
            }
            i = 1;
        }
        u64 u64Var = this.z;
        u64Var.setLayoutDirection(i);
        boolean z = v64Var.e;
        boolean z2 = v64Var.d;
        Window window2 = u64Var.C;
        boolean z3 = (u64Var.G && z2 == u64Var.E && z == u64Var.F) ? false : true;
        u64Var.E = z2;
        u64Var.F = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i3 = z2 ? -2 : -1;
            if (i3 != attributes.width || !u64Var.G) {
                window2.setLayout(i3, -2);
                u64Var.G = true;
            }
        }
        setCanceledOnTouchOutside(v64Var.b);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(android.R.color.transparent);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 31) {
                if (!Float.isNaN(f3)) {
                    p64.a.b(window3, w04Var.N0(f3));
                }
                if (!Float.isNaN(f2)) {
                    p64.a(window3, w04Var.N0(f2));
                }
            }
            if (!Float.isNaN(f)) {
                window3.setDimAmount(f);
            }
            if (!z) {
                i2 = i4 < 31 ? 16 : 48;
            }
            window3.setSoftInputMode(i2);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.x.a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.w.b();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iR;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.x.b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.A = false;
            return zOnTouchEvent;
        }
        u64 u64Var = this.z;
        u64Var.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = u64Var.getChildAt(0)) != null) {
            int left = childAt.getLeft() + u64Var.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + u64Var.getTop();
            int height = childAt.getHeight() + top;
            int iR2 = ul8.R(motionEvent.getX());
            if (left <= iR2 && iR2 <= width && top <= (iR = ul8.R(motionEvent.getY())) && iR <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.A = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.A = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.A = false;
                return zOnTouchEvent;
            }
        } else if (this.A) {
            this.w.b();
            this.A = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
