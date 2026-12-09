package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes2.dex */
public final class l80 implements r80, DialogInterface.OnClickListener {
    public em q;
    public m80 t;
    public CharSequence u;
    public final /* synthetic */ s80 v;

    public l80(s80 s80Var) {
        this.v = s80Var;
    }

    @Override // defpackage.r80
    public final boolean b() {
        em emVar = this.q;
        if (emVar != null) {
            return emVar.isShowing();
        }
        return false;
    }

    @Override // defpackage.r80
    public final int c() {
        return 0;
    }

    @Override // defpackage.r80
    public final void dismiss() {
        em emVar = this.q;
        if (emVar != null) {
            emVar.dismiss();
            this.q = null;
        }
    }

    @Override // defpackage.r80
    public final void e(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.r80
    public final CharSequence f() {
        return this.u;
    }

    @Override // defpackage.r80
    public final Drawable h() {
        return null;
    }

    @Override // defpackage.r80
    public final void i(CharSequence charSequence) {
        this.u = charSequence;
    }

    @Override // defpackage.r80
    public final void k(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.r80
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.r80
    public final void n(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.r80
    public final void o(int i, int i2) {
        if (this.t == null) {
            return;
        }
        s80 s80Var = this.v;
        dm dmVar = new dm(s80Var.getPopupContext());
        zl zlVar = (zl) dmVar.b;
        CharSequence charSequence = this.u;
        if (charSequence != null) {
            zlVar.d = charSequence;
        }
        m80 m80Var = this.t;
        int selectedItemPosition = s80Var.getSelectedItemPosition();
        zlVar.g = m80Var;
        zlVar.h = this;
        zlVar.j = selectedItemPosition;
        zlVar.i = true;
        em emVarD = dmVar.d();
        this.q = emVarD;
        AlertController$RecycleListView alertController$RecycleListView = emVarD.y.e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.q.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        s80 s80Var = this.v;
        s80Var.setSelection(i);
        if (s80Var.getOnItemClickListener() != null) {
            s80Var.performItemClick(null, i, this.t.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.r80
    public final int p() {
        return 0;
    }

    @Override // defpackage.r80
    public final void q(ListAdapter listAdapter) {
        this.t = (m80) listAdapter;
    }
}
