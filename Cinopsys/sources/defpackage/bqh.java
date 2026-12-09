package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class bqh implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static bqh C;
    public static bqh D;
    public boolean A;
    public boolean B;
    public final View q;
    public final CharSequence t;
    public final int u;
    public final aqh v;
    public final aqh w;
    public int x;
    public int y;
    public iqh z;

    /* JADX WARN: Type inference failed for: r0v0, types: [aqh] */
    /* JADX WARN: Type inference failed for: r0v1, types: [aqh] */
    public bqh(View view, CharSequence charSequence) {
        final byte b = 0;
        this.v = new Runnable(this) { // from class: aqh
            public final /* synthetic */ bqh t;

            {
                this.t = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                bqh bqhVar = this.t;
                switch (b2) {
                    case 0:
                        bqhVar.c(false);
                        break;
                    default:
                        bqhVar.a();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.w = new Runnable(this) { // from class: aqh
            public final /* synthetic */ bqh t;

            {
                this.t = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                bqh bqhVar = this.t;
                switch (b3) {
                    case 0:
                        bqhVar.c(false);
                        break;
                    default:
                        bqhVar.a();
                        break;
                }
            }
        };
        this.q = view;
        this.t = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = gzi.a;
        this.u = Build.VERSION.SDK_INT >= 28 ? l50.n(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.B = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(bqh bqhVar) {
        bqh bqhVar2 = C;
        if (bqhVar2 != null) {
            bqhVar2.q.removeCallbacks(bqhVar2.v);
        }
        C = bqhVar;
        if (bqhVar != null) {
            bqhVar.q.postDelayed(bqhVar.v, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        bqh bqhVar = D;
        View view = this.q;
        if (bqhVar == this) {
            D = null;
            iqh iqhVar = this.z;
            if (iqhVar != null) {
                View view2 = (View) iqhVar.b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) iqhVar.a).getSystemService("window")).removeView(view2);
                }
                this.z = null;
                this.B = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (C == this) {
            b(null);
        }
        view.removeCallbacks(this.w);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        int i3;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.q;
        if (view.isAttachedToWindow()) {
            b(null);
            bqh bqhVar = D;
            if (bqhVar != null) {
                bqhVar.a();
            }
            D = this;
            this.A = z;
            iqh iqhVar = new iqh(view.getContext());
            View view2 = (View) iqhVar.b;
            Context context = (Context) iqhVar.a;
            this.z = iqhVar;
            int width = this.x;
            int i4 = this.y;
            boolean z2 = this.A;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) iqhVar.d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) iqhVar.c).setText(this.t);
            int[] iArr = (int[]) iqhVar.g;
            int[] iArr2 = (int[]) iqhVar.f;
            Rect rect = (Rect) iqhVar.e;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i4 + dimensionPixelOffset2;
                i = i4 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            int i5 = width;
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i3 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = 0;
                    i3 = 1;
                } else {
                    Resources resources = context.getResources();
                    i3 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i2 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i6 = iArr2[i2] - iArr[i2];
                iArr2[i2] = i6;
                iArr2[i3] = iArr2[i3] - iArr[i3];
                layoutParams.x = (i6 + i5) - (rootView.getWidth() / 2);
                view2.measure(i2, i2);
                int measuredHeight = view2.getMeasuredHeight();
                int i7 = iArr2[i3];
                int i8 = ((i7 + i) - dimensionPixelOffset3) - measuredHeight;
                int i9 = i7 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i8 >= 0) {
                        layoutParams.y = i8;
                    } else {
                        layoutParams.y = i9;
                    }
                } else if (measuredHeight + i9 <= rect.height()) {
                    layoutParams.y = i9;
                } else {
                    layoutParams.y = i8;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.A) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = dzi.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i3) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            aqh aqhVar = this.w;
            view.removeCallbacks(aqhVar);
            view.postDelayed(aqhVar, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.z == null || !this.A) {
            View view2 = this.q;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.B = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.z == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.B) {
                        this.x = x;
                        this.y = y;
                        this.B = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.x);
                        int i = this.u;
                        if (iAbs > i || Math.abs(y - this.y) > i) {
                            this.x = x;
                            this.y = y;
                            this.B = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.x = view.getWidth() / 2;
        this.y = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
