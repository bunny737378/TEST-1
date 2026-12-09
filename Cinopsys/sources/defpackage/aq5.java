package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aq5 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final int[] A = new int[2];
    public final float q;
    public final int t;
    public final int u;
    public final View v;
    public zp5 w;
    public zp5 x;
    public boolean y;
    public int z;

    public aq5(View view) {
        this.v = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.q = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.t = tapTimeout;
        this.u = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        zp5 zp5Var = this.x;
        View view = this.v;
        if (zp5Var != null) {
            view.removeCallbacks(zp5Var);
        }
        zp5 zp5Var2 = this.w;
        if (zp5Var2 != null) {
            view.removeCallbacks(zp5Var2);
        }
    }

    public abstract q1f b();

    public abstract boolean c();

    public boolean d() {
        q1f q1fVarB = b();
        if (q1fVarB == null || !q1fVarB.b()) {
            return true;
        }
        q1fVarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        dk4 dk4VarJ;
        boolean z2 = this.y;
        View view2 = this.v;
        byte b = 0;
        byte b2 = 1;
        if (z2) {
            q1f q1fVarB = b();
            if (q1fVarB != null && q1fVarB.b() && (dk4VarJ = q1fVarB.j()) != null && dk4VarJ.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.A;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                dk4VarJ.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = dk4VarJ.b(motionEventObtainNoHistory, this.z);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.z = motionEvent.getPointerId(0);
                    zp5 zp5Var = this.w;
                    if (zp5Var == null) {
                        zp5Var = new zp5(this, b);
                        this.w = zp5Var;
                    }
                    view2.postDelayed(zp5Var, this.t);
                    zp5 zp5Var2 = this.x;
                    if (zp5Var2 == null) {
                        zp5Var2 = new zp5(this, b2);
                        this.x = zp5Var2;
                    }
                    view2.postDelayed(zp5Var2, this.u);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.z);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.q;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.y = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.y = false;
        this.z = -1;
        zp5 zp5Var = this.w;
        if (zp5Var != null) {
            this.v.removeCallbacks(zp5Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
