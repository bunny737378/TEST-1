package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import defpackage.fsc;
import defpackage.ppc;
import defpackage.uj9;
import defpackage.uk9;
import defpackage.zj9;

/* JADX INFO: loaded from: classes2.dex */
public class ListMenuItemView extends LinearLayout implements uk9, AbsListView.SelectionBoundsAdjuster {
    public LinearLayout A;
    public final Drawable B;
    public final int C;
    public final Context D;
    public boolean E;
    public final Drawable F;
    public final boolean G;
    public LayoutInflater H;
    public boolean I;
    public zj9 q;
    public ImageView t;
    public RadioButton u;
    public TextView v;
    public CheckBox w;
    public TextView x;
    public ImageView y;
    public ImageView z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        fsc fscVarN = fsc.n(getContext(), attributeSet, ppc.r, R.attr.listMenuViewStyle);
        this.B = fscVarN.g(5);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        this.C = typedArray.getResourceId(1, -1);
        this.E = typedArray.getBoolean(7, false);
        this.D = context;
        this.F = fscVarN.g(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.G = typedArrayObtainStyledAttributes.hasValue(0);
        fscVarN.p();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.H;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.H = layoutInflaterFrom;
        return layoutInflaterFrom;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // defpackage.uk9
    public final void a(zj9 zj9Var) {
        boolean z;
        int i;
        String string;
        this.q = zj9Var;
        boolean zIsVisible = zj9Var.isVisible();
        uj9 uj9Var = zj9Var.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(zj9Var.e);
        setCheckable(zj9Var.isCheckable());
        if (uj9Var.p()) {
            if ((uj9Var.o() ? zj9Var.j : zj9Var.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        uj9Var.o();
        if (z) {
            zj9 zj9Var2 = this.q;
            uj9 uj9Var2 = zj9Var2.n;
            if (uj9Var2.p()) {
                i = (uj9Var2.o() ? zj9Var2.j : zj9Var2.h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.x;
            zj9 zj9Var3 = this.q;
            uj9 uj9Var3 = zj9Var3.n;
            Context context = uj9Var3.a;
            char c = uj9Var3.o() ? zj9Var3.j : zj9Var3.h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = uj9Var3.o() ? zj9Var3.k : zj9Var3.i;
                zj9.c(i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
                zj9.c(i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
                zj9.c(i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
                zj9.c(i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
                zj9.c(i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
                zj9.c(i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.x.getVisibility() != i) {
            this.x.setVisibility(i);
        }
        setIcon(zj9Var.getIcon());
        setEnabled(zj9Var.isEnabled());
        setSubMenuArrowVisible(zj9Var.hasSubMenu());
        setContentDescription(zj9Var.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.z;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.z.getLayoutParams();
        rect.top = this.z.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.uk9
    public zj9 getItemData() {
        return this.q;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.B);
        TextView textView = (TextView) findViewById(R.id.title);
        this.v = textView;
        int i = this.C;
        if (i != -1) {
            textView.setTextAppearance(this.D, i);
        }
        this.x = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.y = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.F);
        }
        this.z = (ImageView) findViewById(R.id.group_divider);
        this.A = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.t != null && this.E) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.t.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        if (!z && this.u == null && this.w == null) {
            return;
        }
        if ((this.q.x & 4) != 0) {
            if (this.u == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.u = radioButton;
                LinearLayout linearLayout = this.A;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.u;
            compoundButton2 = this.w;
            compoundButton3 = compoundButton2;
        } else {
            if (this.w == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.w = checkBox;
                LinearLayout linearLayout2 = this.A;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.w;
            compoundButton2 = this.u;
            compoundButton3 = compoundButton;
        }
        if (!z) {
            if (compoundButton3 != null) {
                compoundButton3.setVisibility(8);
            }
            RadioButton radioButton2 = this.u;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.q.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
            return;
        }
        compoundButton2.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.q.x & 4) != 0) {
            if (this.u == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.u = radioButton;
                LinearLayout linearLayout = this.A;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.u;
        } else {
            if (this.w == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.w = checkBox;
                LinearLayout linearLayout2 = this.A;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.w;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.I = z;
        this.E = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.z;
        if (imageView != null) {
            imageView.setVisibility((this.G || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        uj9 uj9Var = this.q.n;
        boolean z = this.I;
        if (z || this.E) {
            ImageView imageView = this.t;
            if (imageView == null && drawable == null && !this.E) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.t = imageView2;
                LinearLayout linearLayout = this.A;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.E) {
                this.t.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.t;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.t.getVisibility() != 0) {
                this.t.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.v;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.v.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.v.getVisibility() != 0) {
                this.v.setVisibility(0);
            }
        }
    }
}
