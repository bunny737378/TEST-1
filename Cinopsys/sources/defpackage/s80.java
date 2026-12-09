package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class s80 extends Spinner {
    public static final int[] A = {R.attr.spinnerMode};
    public final a70 q;
    public final Context t;
    public final j80 u;
    public SpinnerAdapter v;
    public final boolean w;
    public final r80 x;
    public int y;
    public final Rect z;

    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    public s80(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.cinopsys.movieshows.R.attr.spinnerStyle);
        this.z = new Rect();
        q7h.a(this, getContext());
        int[] iArr = ppc.u;
        fsc fscVarN = fsc.n(context, attributeSet, iArr, com.cinopsys.movieshows.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        this.q = new a70(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.t = new ea3(context, resourceId);
        } else {
            this.t = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A, com.cinopsys.movieshows.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        l80 l80Var = new l80(this);
                        this.x = l80Var;
                        l80Var.u = typedArray.getString(2);
                    } else if (i == 1) {
                        p80 p80Var = new p80(this, this.t, attributeSet);
                        fsc fscVarN2 = fsc.n(this.t, attributeSet, iArr, com.cinopsys.movieshows.R.attr.spinnerStyle);
                        this.y = ((TypedArray) fscVarN2.u).getLayoutDimension(3, -2);
                        p80Var.k(fscVarN2.g(1));
                        p80Var.T = typedArray.getString(2);
                        fscVarN2.p();
                        this.x = p80Var;
                        this.u = new j80(this, this, p80Var);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.cinopsys.movieshows.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    fscVarN.p();
                    this.w = true;
                    spinnerAdapter = this.v;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.v = null;
                    }
                    this.q.d(attributeSet, com.cinopsys.movieshows.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            l80 l80Var2 = new l80(this);
            this.x = l80Var2;
            l80Var2.u = typedArray.getString(2);
        } else if (i == 1) {
            p80 p80Var2 = new p80(this, this.t, attributeSet);
            fsc fscVarN3 = fsc.n(this.t, attributeSet, iArr, com.cinopsys.movieshows.R.attr.spinnerStyle);
            this.y = ((TypedArray) fscVarN3.u).getLayoutDimension(3, -2);
            p80Var2.k(fscVarN3.g(1));
            p80Var2.T = typedArray.getString(2);
            fscVarN3.p();
            this.x = p80Var2;
            this.u = new j80(this, this, p80Var2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.cinopsys.movieshows.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        fscVarN.p();
        this.w = true;
        spinnerAdapter = this.v;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.v = null;
        }
        this.q.d(attributeSet, com.cinopsys.movieshows.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.z;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        r80 r80Var = this.x;
        return r80Var != null ? r80Var.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        r80 r80Var = this.x;
        return r80Var != null ? r80Var.p() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.x != null ? this.y : super.getDropDownWidth();
    }

    public final r80 getInternalPopup() {
        return this.x;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        r80 r80Var = this.x;
        return r80Var != null ? r80Var.h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.t;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        r80 r80Var = this.x;
        return r80Var != null ? r80Var.f() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        a70 a70Var = this.q;
        if (a70Var != null) {
            return a70Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a70 a70Var = this.q;
        if (a70Var != null) {
            return a70Var.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r80 r80Var = this.x;
        if (r80Var == null || !r80Var.b()) {
            return;
        }
        r80Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.x == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        q80 q80Var = (q80) parcelable;
        super.onRestoreInstanceState(q80Var.getSuperState());
        if (!q80Var.q || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new k80(this, (byte) 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        q80 q80Var = new q80(super.onSaveInstanceState());
        r80 r80Var = this.x;
        q80Var.q = r80Var != null && r80Var.b();
        return q80Var;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j80 j80Var = this.u;
        if (j80Var == null || !j80Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        r80 r80Var = this.x;
        if (r80Var == null) {
            return super.performClick();
        }
        if (r80Var.b()) {
            return true;
        }
        r80Var.o(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.w) {
            this.v = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        r80 r80Var = this.x;
        if (r80Var != null) {
            Context context = this.t;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            m80 m80Var = new m80();
            m80Var.a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                m80Var.b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (!Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            }
            r80Var.q(m80Var);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.f(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        r80 r80Var = this.x;
        if (r80Var == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            r80Var.n(i);
            r80Var.e(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        r80 r80Var = this.x;
        if (r80Var != null) {
            r80Var.m(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.x != null) {
            this.y = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        r80 r80Var = this.x;
        if (r80Var != null) {
            r80Var.k(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(rpe.O(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        r80 r80Var = this.x;
        if (r80Var != null) {
            r80Var.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.i(mode);
        }
    }
}
