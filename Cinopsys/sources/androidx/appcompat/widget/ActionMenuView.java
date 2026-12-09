package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import defpackage.bgd;
import defpackage.de;
import defpackage.fe;
import defpackage.ge;
import defpackage.gv7;
import defpackage.he;
import defpackage.hv7;
import defpackage.ie;
import defpackage.je;
import defpackage.lra;
import defpackage.r0j;
import defpackage.tj9;
import defpackage.uj9;
import defpackage.vjk;
import defpackage.vk9;
import defpackage.vmb;
import defpackage.zj9;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuView extends hv7 implements tj9, vk9 {
    public uj9 H;
    public Context I;
    public int J;
    public boolean K;
    public ge L;
    public vmb M;
    public boolean N;
    public int O;
    public final int P;
    public final int Q;
    public je R;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.P = (int) (56.0f * f);
        this.Q = (int) (f * 4.0f);
        this.I = context;
        this.J = 0;
    }

    public static ie i() {
        ie ieVar = new ie(-2, -2);
        ieVar.a = false;
        ((LinearLayout.LayoutParams) ieVar).gravity = 16;
        return ieVar;
    }

    public static ie j(ViewGroup.LayoutParams layoutParams) {
        ie ieVar;
        if (layoutParams == null) {
            return i();
        }
        if (layoutParams instanceof ie) {
            ie ieVar2 = (ie) layoutParams;
            ieVar = new ie(ieVar2);
            ieVar.a = ieVar2.a;
        } else {
            ieVar = new ie(layoutParams);
        }
        if (((LinearLayout.LayoutParams) ieVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) ieVar).gravity = 16;
        }
        return ieVar;
    }

    @Override // defpackage.tj9
    public final boolean a(zj9 zj9Var) {
        return this.H.r(zj9Var, null, 0);
    }

    @Override // defpackage.vk9
    public final void b(uj9 uj9Var) {
        this.H = uj9Var;
    }

    @Override // defpackage.hv7, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ie;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // defpackage.hv7
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ gv7 generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.hv7
    /* JADX INFO: renamed from: f */
    public final gv7 generateLayoutParams(AttributeSet attributeSet) {
        return new ie(getContext(), attributeSet);
    }

    @Override // defpackage.hv7
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ gv7 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    @Override // defpackage.hv7, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.hv7, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ie(getContext(), attributeSet);
    }

    public Menu getMenu() {
        uj9 uj9Var = this.H;
        if (uj9Var != null) {
            return uj9Var;
        }
        Context context = getContext();
        uj9 uj9Var2 = new uj9(context);
        this.H = uj9Var2;
        uj9Var2.e = new vjk(this);
        ge geVar = new ge(context);
        this.L = geVar;
        geVar.D = true;
        geVar.E = true;
        geVar.w = new bgd((byte) 28);
        this.H.c(geVar, this.I);
        ge geVar2 = this.L;
        geVar2.z = this;
        uj9 uj9Var3 = geVar2.u;
        this.H = uj9Var3;
        return uj9Var3;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        ge geVar = this.L;
        fe feVar = geVar.A;
        if (feVar != null) {
            return feVar.getDrawable();
        }
        if (geVar.C) {
            return geVar.B;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.J;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean k(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof he)) {
            zB = ((he) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof he)) ? zB : zB | ((he) childAt2).c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ge geVar = this.L;
        if (geVar != null) {
            geVar.i();
            if (this.L.j()) {
                this.L.g();
                this.L.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ge geVar = this.L;
        if (geVar != null) {
            geVar.g();
            de deVar = geVar.L;
            if (deVar == null || !deVar.b()) {
                return;
            }
            deVar.i.dismiss();
        }
    }

    @Override // defpackage.hv7, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.N) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = r0j.a;
        boolean z3 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                ie ieVar = (ie) childAt.getLayoutParams();
                if (ieVar.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) ieVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) ieVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) ieVar).leftMargin) + ((LinearLayout.LayoutParams) ieVar).rightMargin;
                    k(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z3) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                ie ieVar2 = (ie) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !ieVar2.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) ieVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) ieVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            ie ieVar3 = (ie) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !ieVar3.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) ieVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = lra.e(measuredWidth4, ((LinearLayout.LayoutParams) ieVar3).rightMargin, iMax, i18);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v37 */
    @Override // defpackage.hv7, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        uj9 uj9Var;
        boolean z = this.N;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.N = z2;
        if (z != z2) {
            this.O = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.N && (uj9Var = this.H) != null && size != this.O) {
            this.O = size;
            uj9Var.q(true);
        }
        int childCount = getChildCount();
        if (!this.N || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                ie ieVar = (ie) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) ieVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) ieVar).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.P;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.Q;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                ie ieVar2 = (ie) childAt.getLayoutParams();
                ieVar2.f = false;
                ieVar2.c = 0;
                ieVar2.b = 0;
                ieVar2.d = false;
                ((LinearLayout.LayoutParams) ieVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) ieVar2).rightMargin = 0;
                ieVar2.e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = ieVar2.a ? 1 : i10;
                ie ieVar3 = (ie) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                ieVar3.d = !ieVar3.a && z6;
                ieVar3.b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (ieVar2.d) {
                    i15++;
                }
                if (ieVar2.a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                ie ieVar4 = (ie) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (ieVar4.d) {
                    int i28 = ieVar4.b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                ie ieVar5 = (ie) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && ieVar5.e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    ieVar5.b += r11;
                    ieVar5.f = r11;
                    i23--;
                } else if (ieVar5.b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((ie) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((ie) getChildAt(i31).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    ie ieVar6 = (ie) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        ieVar6.c = i32;
                        ieVar6.f = true;
                        if (i33 == 0 && !ieVar6.e) {
                            ((LinearLayout.LayoutParams) ieVar6).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (ieVar6.a) {
                        ieVar6.c = i32;
                        ieVar6.f = true;
                        ((LinearLayout.LayoutParams) ieVar6).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) ieVar6).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) ieVar6).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                ie ieVar7 = (ie) childAt4.getLayoutParams();
                if (ieVar7.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((ieVar7.b * i22) + ieVar7.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.L.I = z;
    }

    public void setOnMenuItemClickListener(je jeVar) {
        this.R = jeVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        ge geVar = this.L;
        fe feVar = geVar.A;
        if (feVar != null) {
            feVar.setImageDrawable(drawable);
        } else {
            geVar.C = true;
            geVar.B = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.K = z;
    }

    public void setPopupTheme(int i) {
        if (this.J != i) {
            this.J = i;
            if (i == 0) {
                this.I = getContext();
            } else {
                this.I = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(ge geVar) {
        this.L = geVar;
        geVar.z = this;
        this.H = geVar.u;
    }

    @Override // defpackage.hv7, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
