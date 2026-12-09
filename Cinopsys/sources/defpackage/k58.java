package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k58 implements q1f {
    public static final Method R;
    public static final Method S;
    public boolean A;
    public boolean B;
    public boolean C;
    public h58 F;
    public View G;
    public AdapterView.OnItemClickListener H;
    public final Handler M;
    public Rect O;
    public boolean P;
    public final e80 Q;
    public final Context q;
    public ListAdapter t;
    public dk4 u;
    public int x;
    public int y;
    public final int v = -2;
    public int w = -2;
    public final short z = 1002;
    public int D = 0;
    public final int E = Integer.MAX_VALUE;
    public final g58 I = new g58(this, 1);
    public final j58 J = new j58(this);
    public final i58 K = new i58(this);
    public final g58 L = new g58(this, 0);
    public final Rect N = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                R = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                S = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public k58(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.q = context;
        this.M = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ppc.o, i, 0);
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.y = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.A = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        e80 e80Var = new e80(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ppc.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            e80Var.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        e80Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : rpe.O(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.Q = e80Var;
        e80Var.setInputMethodMode(1);
    }

    public dk4 a(Context context, boolean z) {
        return new dk4(context, z);
    }

    @Override // defpackage.q1f
    public final boolean b() {
        return this.Q.isShowing();
    }

    public final int c() {
        return this.x;
    }

    @Override // defpackage.q1f
    public final void dismiss() {
        e80 e80Var = this.Q;
        e80Var.dismiss();
        e80Var.setContentView(null);
        this.u = null;
        this.M.removeCallbacks(this.I);
    }

    public final void e(int i) {
        this.x = i;
    }

    @Override // defpackage.q1f
    public final void g() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        dk4 dk4Var;
        dk4 dk4Var2 = this.u;
        Context context = this.q;
        e80 e80Var = this.Q;
        if (dk4Var2 == null) {
            dk4 dk4VarA = a(context, !this.P);
            this.u = dk4VarA;
            dk4VarA.setAdapter(this.t);
            this.u.setOnItemClickListener(this.H);
            this.u.setFocusable(true);
            this.u.setFocusableInTouchMode(true);
            this.u.setOnItemSelectedListener(new f58(this));
            this.u.setOnScrollListener(this.K);
            e80Var.setContentView(this.u);
        }
        Drawable background = e80Var.getBackground();
        Rect rect = this.N;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.A) {
                this.y = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = e80Var.getMaxAvailableHeight(this.G, this.y, e80Var.getInputMethodMode() == 2);
        int i3 = this.v;
        if (i3 == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i4 = this.w;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA = this.u.a(iMakeMeasureSpec, maxAvailableHeight);
            paddingBottom = iA + (iA > 0 ? this.u.getPaddingBottom() + this.u.getPaddingTop() + i : 0);
        }
        boolean z = e80Var.getInputMethodMode() == 2;
        e80Var.setWindowLayoutType(this.z);
        if (e80Var.isShowing()) {
            if (this.G.isAttachedToWindow()) {
                int width = this.w;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.G.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.w;
                    if (z) {
                        e80Var.setWidth(i5 == -1 ? -1 : 0);
                        e80Var.setHeight(0);
                    } else {
                        e80Var.setWidth(i5 == -1 ? -1 : 0);
                        e80Var.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                e80Var.setOutsideTouchable(true);
                int i6 = width;
                View view = this.G;
                int i7 = this.x;
                int i8 = this.y;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                e80Var.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.w;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.G.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        e80Var.setWidth(width2);
        e80Var.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = R;
            if (method != null) {
                try {
                    method.invoke(e80Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            ry.s(e80Var);
        }
        e80Var.setOutsideTouchable(true);
        e80Var.setTouchInterceptor(this.J);
        if (this.C) {
            e80Var.setOverlapAnchor(this.B);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = S;
            if (method2 != null) {
                try {
                    method2.invoke(e80Var, this.O);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            ry.r(e80Var, this.O);
        }
        e80Var.showAsDropDown(this.G, this.x, this.y, this.D);
        this.u.setSelection(-1);
        if ((!this.P || this.u.isInTouchMode()) && (dk4Var = this.u) != null) {
            dk4Var.setListSelectionHidden(true);
            dk4Var.requestLayout();
        }
        if (this.P) {
            return;
        }
        this.M.post(this.L);
    }

    public final Drawable h() {
        return this.Q.getBackground();
    }

    @Override // defpackage.q1f
    public final dk4 j() {
        return this.u;
    }

    public final void k(Drawable drawable) {
        this.Q.setBackgroundDrawable(drawable);
    }

    public final void m(int i) {
        this.y = i;
        this.A = true;
    }

    public final int p() {
        if (this.A) {
            return this.y;
        }
        return 0;
    }

    public void q(ListAdapter listAdapter) {
        h58 h58Var = this.F;
        if (h58Var == null) {
            this.F = new h58(this);
        } else {
            ListAdapter listAdapter2 = this.t;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(h58Var);
            }
        }
        this.t = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.F);
        }
        dk4 dk4Var = this.u;
        if (dk4Var != null) {
            dk4Var.setAdapter(this.t);
        }
    }

    public final void r(int i) {
        Drawable background = this.Q.getBackground();
        if (background == null) {
            this.w = i;
            return;
        }
        Rect rect = this.N;
        background.getPadding(rect);
        this.w = rect.left + rect.right + i;
    }
}
