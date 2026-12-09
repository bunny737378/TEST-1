package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class qdg extends uj9 implements SubMenu {
    public final zj9 A;
    public final uj9 z;

    public qdg(Context context, uj9 uj9Var, zj9 zj9Var) {
        super(context);
        this.z = uj9Var;
        this.A = zj9Var;
    }

    @Override // defpackage.uj9
    public final boolean e(zj9 zj9Var) {
        return this.z.e(zj9Var);
    }

    @Override // defpackage.uj9
    public final boolean f(uj9 uj9Var, MenuItem menuItem) {
        return super.f(uj9Var, menuItem) || this.z.f(uj9Var, menuItem);
    }

    @Override // defpackage.uj9
    public final boolean g(zj9 zj9Var) {
        return this.z.g(zj9Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.uj9
    public final String k() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return bjb.C(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.uj9
    public final uj9 l() {
        return this.z.l();
    }

    @Override // defpackage.uj9
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.uj9
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.uj9
    public final boolean p() {
        return this.z.p();
    }

    @Override // defpackage.uj9, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.uj9, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // defpackage.uj9
    public final void v(sj9 sj9Var) {
        throw null;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        w(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        w(i, null, 0, null, null);
        return this;
    }
}
