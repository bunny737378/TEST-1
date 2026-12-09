package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import defpackage.de;
import defpackage.ds;
import defpackage.dzi;
import defpackage.e0j;
import defpackage.ge;
import defpackage.ke;
import defpackage.m;
import defpackage.oc;
import defpackage.ppc;
import defpackage.r0j;
import defpackage.rpe;
import defpackage.uj9;
import defpackage.vk9;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarContextView extends ViewGroup {
    public CharSequence A;
    public CharSequence B;
    public View C;
    public View D;
    public View E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public final int I;
    public final int J;
    public boolean K;
    public final int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final m q;
    public final Context t;
    public ActionMenuView u;
    public ge v;
    public int w;
    public e0j x;
    public boolean y;
    public boolean z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        m mVar = new m();
        mVar.c = this;
        mVar.a = false;
        this.q = mVar;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.t = context;
        } else {
            this.t = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ppc.d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : rpe.O(context, resourceId));
        this.I = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.w = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
        this.P = getPaddingLeft();
        this.Q = getPaddingTop();
        this.R = getPaddingRight();
        this.S = getPaddingBottom();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int h(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
            return -measuredWidth;
        }
        view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        return measuredWidth;
    }

    public final void c(ke keVar) {
        View view = this.C;
        byte b = 0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.L, (ViewGroup) this, false);
            this.C = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.C);
        }
        View viewFindViewById = this.C.findViewById(R.id.action_mode_close_button);
        this.D = viewFindViewById;
        viewFindViewById.setOnClickListener(new oc(keVar, b));
        uj9 uj9VarD = keVar.d();
        ge geVar = this.v;
        if (geVar != null) {
            geVar.g();
            de deVar = geVar.L;
            if (deVar != null && deVar.b()) {
                deVar.i.dismiss();
            }
        }
        ge geVar2 = new ge(getContext());
        this.v = geVar2;
        geVar2.D = true;
        geVar2.E = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        uj9VarD.c(this.v, this.t);
        ge geVar3 = this.v;
        vk9 vk9Var = geVar3.z;
        if (vk9Var == null) {
            vk9 vk9Var2 = (vk9) geVar3.v.inflate(geVar3.x, (ViewGroup) this, false);
            geVar3.z = vk9Var2;
            vk9Var2.b(geVar3.u);
            geVar3.i();
        }
        vk9 vk9Var3 = geVar3.z;
        if (vk9Var != vk9Var3) {
            ((ActionMenuView) vk9Var3).setPresenter(geVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) vk9Var3;
        this.u = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.u, layoutParams);
    }

    public final void d() {
        if (this.F == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.F = linearLayout;
            this.G = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.H = (TextView) this.F.findViewById(R.id.action_bar_subtitle);
            int i = this.I;
            if (i != 0) {
                this.G.setTextAppearance(getContext(), i);
            }
            int i2 = this.J;
            if (i2 != 0) {
                this.H.setTextAppearance(getContext(), i2);
            }
        }
        this.G.setText(this.A);
        this.H.setText(this.B);
        boolean zIsEmpty = TextUtils.isEmpty(this.A);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.B);
        this.H.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.F.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.F.getParent() == null) {
            addView(this.F);
        }
    }

    public final void e() {
        removeAllViews();
        this.E = null;
        this.u = null;
        this.v = null;
        View view = this.D;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public final void g(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, ppc.a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        ge geVar = this.v;
        if (geVar != null) {
            Configuration configuration2 = geVar.t.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            geVar.H = i;
            uj9 uj9Var = geVar.u;
            if (uj9Var != null) {
                uj9Var.q(true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.x != null ? this.q.b : getVisibility();
    }

    public int getContentHeight() {
        return this.w;
    }

    public CharSequence getSubtitle() {
        return this.B;
    }

    public CharSequence getTitle() {
        return this.A;
    }

    public final void i(int i, int i2, int i3) {
        this.M = i;
        this.N = i2;
        this.O = i3;
        l();
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            e0j e0jVar = this.x;
            if (e0jVar != null) {
                e0jVar.b();
            }
            super.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e0j k(int i, long j) {
        e0j e0jVar = this.x;
        if (e0jVar != null) {
            e0jVar.b();
        }
        m mVar = this.q;
        if (i != 0) {
            e0j e0jVarA = dzi.a(this);
            e0jVarA.a(0.0f);
            e0jVarA.c(j);
            ((ActionBarContextView) mVar.c).x = e0jVarA;
            mVar.b = i;
            e0jVarA.d(mVar);
            return e0jVarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        e0j e0jVarA2 = dzi.a(this);
        e0jVarA2.a(1.0f);
        e0jVarA2.c(j);
        ((ActionBarContextView) mVar.c).x = e0jVarA2;
        mVar.b = i;
        e0jVarA2.d(mVar);
        return e0jVarA2;
    }

    public final void l() {
        super.setPadding(this.M + this.P, this.N + this.Q, this.O + this.R, this.S);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        g(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, ppc.d, R.attr.actionModeStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(3, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ge geVar = this.v;
        if (geVar != null) {
            geVar.g();
            de deVar = this.v.L;
            if (deVar == null || !deVar.b()) {
                return;
            }
            deVar.i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.z = false;
        }
        if (!this.z) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.z = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.z = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean z2 = r0j.a;
        boolean z3 = getLayoutDirection() == 1;
        int paddingRight = z3 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.C;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C.getLayoutParams();
            if (z3) {
                int i7 = marginLayoutParams.rightMargin;
                i5 = marginLayoutParams.leftMargin;
                i6 = paddingRight - i7;
            } else {
                int i8 = marginLayoutParams.leftMargin;
                i5 = marginLayoutParams.rightMargin;
                i6 = paddingRight + i8;
            }
            int iH = h(this.C, i6, paddingTop, paddingTop2, z3) + i6;
            paddingRight = z3 ? iH - i5 : iH + i5;
        }
        LinearLayout linearLayout = this.F;
        if (linearLayout != null && this.E == null && linearLayout.getVisibility() != 8) {
            paddingRight += h(this.F, paddingRight, paddingTop, paddingTop2, z3);
        }
        View view2 = this.E;
        if (view2 != null) {
            h(view2, paddingRight, paddingTop, paddingTop2, z3);
        }
        int paddingLeft = z3 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.u;
        if (actionMenuView != null) {
            h(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            ds.r(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            ds.r(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i3 = this.w;
        int size2 = i3 > 0 ? i3 + this.N : View.MeasureSpec.getSize(i2);
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.C;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.u;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.u, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.F;
        if (linearLayout != null && this.E == null) {
            if (this.K) {
                linearLayout.measure(0, iMakeMeasureSpec);
                int measuredWidth = this.F.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.F.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.E;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i4 = layoutParams.width;
            int i5 = i4 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i4 >= 0) {
                paddingLeft = Math.min(i4, paddingLeft);
            }
            int i6 = layoutParams.height;
            int i7 = i6 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i6 >= 0) {
                iMin = Math.min(i6, iMin);
            }
            this.E.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i5), View.MeasureSpec.makeMeasureSpec(iMin, i7));
        }
        if (this.w > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i8) {
                i8 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.y = false;
        }
        if (!this.y) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.y = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.y = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.w = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.E;
        if (view2 != null) {
            removeView(view2);
        }
        this.E = view;
        if (view != null && (linearLayout = this.F) != null) {
            removeView(linearLayout);
            this.F = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.P = i;
        this.Q = i2;
        this.R = i3;
        this.S = i4;
        l();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        if (getLayoutDirection() != 1) {
            this.P = i;
            this.R = i3;
        } else {
            this.P = i3;
            this.R = i;
        }
        this.Q = i2;
        this.S = i4;
        l();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.B = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.A = charSequence;
        d();
        dzi.i(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.K) {
            requestLayout();
        }
        this.K = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
