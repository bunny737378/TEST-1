package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.be;
import defpackage.ce;
import defpackage.d90;
import defpackage.he;
import defpackage.ppc;
import defpackage.tj9;
import defpackage.uj9;
import defpackage.uk9;
import defpackage.z6e;
import defpackage.zj9;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuItemView extends d90 implements uk9, View.OnClickListener, he {
    public zj9 A;
    public CharSequence B;
    public Drawable C;
    public tj9 D;
    public be E;
    public ce F;
    public boolean G;
    public boolean H;
    public final int I;
    public int J;
    public final int K;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.G = h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ppc.c, 0, 0);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.K = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.J = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.uk9
    public final void a(zj9 zj9Var) {
        this.A = zj9Var;
        setIcon(zj9Var.getIcon());
        setTitle(zj9Var.getTitleCondensed());
        setId(zj9Var.a);
        setVisibility(zj9Var.isVisible() ? 0 : 8);
        setEnabled(zj9Var.isEnabled());
        if (zj9Var.hasSubMenu() && this.E == null) {
            this.E = new be(this);
        }
    }

    @Override // defpackage.he
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.he
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.A.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.uk9
    public zj9 getItemData() {
        return this.A;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void i() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.B);
        if (this.C != null && ((this.A.y & 4) != 4 || (!this.G && !this.H))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.B : null);
        CharSequence charSequence = this.A.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.A.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.A.r;
        if (TextUtils.isEmpty(charSequence2)) {
            z6e.i0(this, z3 ? null : this.A.e);
        } else {
            z6e.i0(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tj9 tj9Var = this.D;
        if (tj9Var != null) {
            tj9Var.a(this.A);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.G = h();
        i();
    }

    @Override // defpackage.d90, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.J) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.I;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.C == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.C.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        be beVar;
        if (this.A.hasSubMenu() && (beVar = this.E) != null && beVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.H != z) {
            this.H = z;
            zj9 zj9Var = this.A;
            if (zj9Var != null) {
                uj9 uj9Var = zj9Var.n;
                uj9Var.k = true;
                uj9Var.q(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.C = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.K;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        i();
    }

    public void setItemInvoker(tj9 tj9Var) {
        this.D = tj9Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.J = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(ce ceVar) {
        this.F = ceVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.B = charSequence;
        i();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }
}
