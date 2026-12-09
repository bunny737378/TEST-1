package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.cinopsys.movieshows.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class em extends tw2 implements DialogInterface, d70 {
    public t70 w;
    public final u70 x;
    public final cm y;

    /* JADX WARN: Type inference failed for: r2v2, types: [u70] */
    public em(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int i3 = i(contextThemeWrapper, i);
        if (i3 == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i3;
        }
        super(contextThemeWrapper, i2);
        this.x = new pd7() { // from class: u70
            @Override // defpackage.pd7
            public final boolean g(KeyEvent keyEvent) {
                return this.q.k(keyEvent);
            }
        };
        k70 k70VarE = e();
        if (i3 == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i3 = typedValue2.resourceId;
        }
        ((t70) k70VarE).j0 = i3;
        k70VarE.h();
        this.y = new cm(getContext(), this, getWindow());
    }

    public static int i(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.tw2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        t70 t70Var = (t70) e();
        t70Var.A();
        ((ViewGroup) t70Var.R.findViewById(android.R.id.content)).addView(view, layoutParams);
        t70Var.E.a(t70Var.D.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        e().i();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return lt4.u(this.x, getWindow().getDecorView(), this, keyEvent);
    }

    public final k70 e() {
        t70 t70Var = this.w;
        if (t70Var != null) {
            return t70Var;
        }
        j70 j70Var = k70.q;
        t70 t70Var2 = new t70(getContext(), getWindow(), this, this);
        this.w = t70Var2;
        return t70Var2;
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        t70 t70Var = (t70) e();
        t70Var.A();
        return t70Var.D.findViewById(i);
    }

    public final void g(Bundle bundle) {
        e().e();
        super.onCreate(bundle);
        e().h();
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        t70 t70Var = (t70) e();
        if (t70Var.F != null) {
            t70Var.D();
            t70Var.F.getClass();
            t70Var.E(0);
        }
    }

    public final void j(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().p(charSequence);
    }

    public final boolean k(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.tw2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ListAdapter listAdapter;
        View viewFindViewById;
        g(bundle);
        cm cmVar = this.y;
        cmVar.b.setContentView(cmVar.q);
        Context context = cmVar.a;
        Window window = cmVar.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupA = cm.a(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupA2 = cm.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA3 = cm.a(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        cmVar.i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        cmVar.i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(android.R.id.message);
        cmVar.m = textView;
        if (textView != null) {
            textView.setVisibility(8);
            cmVar.i.removeView(cmVar.m);
            if (cmVar.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) cmVar.i.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(cmVar.i);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(cmVar.e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupA2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupA3.findViewById(android.R.id.button1);
        cmVar.f = button;
        oc ocVar = cmVar.w;
        button.setOnClickListener(ocVar);
        cmVar.f.setVisibility(8);
        Button button2 = (Button) viewGroupA3.findViewById(android.R.id.button2);
        cmVar.g = button2;
        button2.setOnClickListener(ocVar);
        cmVar.g.setVisibility(8);
        Button button3 = (Button) viewGroupA3.findViewById(android.R.id.button3);
        cmVar.h = button3;
        button3.setOnClickListener(ocVar);
        cmVar.h.setVisibility(8);
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, new TypedValue(), true);
        viewGroupA3.setVisibility(8);
        if (cmVar.n != null) {
            viewGroupA.addView(cmVar.n, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            cmVar.k = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(cmVar.d) || !cmVar.u) {
                window.findViewById(R.id.title_template).setVisibility(8);
                cmVar.k.setVisibility(8);
                viewGroupA.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                cmVar.l = textView2;
                textView2.setText(cmVar.d);
                Drawable drawable = cmVar.j;
                if (drawable != null) {
                    cmVar.k.setImageDrawable(drawable);
                } else {
                    cmVar.l.setPadding(cmVar.k.getPaddingLeft(), cmVar.k.getPaddingTop(), cmVar.k.getPaddingRight(), cmVar.k.getPaddingBottom());
                    cmVar.k.setVisibility(8);
                }
            }
        }
        boolean z = viewGroup.getVisibility() != 8;
        int i = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z2 = viewGroupA3.getVisibility() != 8;
        if (!z2 && (viewFindViewById = viewGroupA2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i != 0) {
            NestedScrollView nestedScrollView2 = cmVar.i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = cmVar.e != null ? viewGroupA.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupA2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = cmVar.e;
        if (alertController$RecycleListView != null && (!z2 || i == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.q, alertController$RecycleListView.getPaddingRight(), z2 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.t);
        }
        if (!z) {
            View view = cmVar.e;
            if (view == null) {
                view = cmVar.i;
            }
            if (view != null) {
                int i2 = z2 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = dzi.a;
                view.setScrollIndicators(i | i2, 3);
                if (viewFindViewById11 != null) {
                    viewGroupA2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupA2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = cmVar.e;
        if (alertController$RecycleListView2 == null || (listAdapter = cmVar.o) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i3 = cmVar.p;
        if (i3 > -1) {
            alertController$RecycleListView2.setItemChecked(i3, true);
            alertController$RecycleListView2.setSelection(i3);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.y.i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.y.i;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.tw2, android.app.Dialog
    public final void onStop() {
        super.onStop();
        t70 t70Var = (t70) e();
        t70Var.D();
        b9k b9kVar = t70Var.F;
        if (b9kVar != null) {
            b9kVar.k(false);
        }
    }

    @Override // defpackage.tw2, android.app.Dialog
    public final void setContentView(int i) {
        c();
        e().l(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        j(charSequence);
        cm cmVar = this.y;
        cmVar.d = charSequence;
        TextView textView = cmVar.l;
        if (textView != null) {
            textView.setText(charSequence);
        }
        cmVar.c.setTitle(charSequence);
    }

    @Override // defpackage.tw2, android.app.Dialog
    public final void setContentView(View view) {
        c();
        e().m(view);
    }

    @Override // defpackage.tw2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().n(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        e().p(getContext().getString(i));
    }
}
