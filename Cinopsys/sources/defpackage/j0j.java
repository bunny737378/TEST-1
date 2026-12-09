package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public interface j0j extends ytf {
    static s74 d(int i, int i2, int i3) {
        if (i == -2) {
            return k74.a;
        }
        int i4 = i - i3;
        if (i4 > 0) {
            j74.a(i4);
            return new j74(i4);
        }
        int i5 = i2 - i3;
        if (i5 <= 0) {
            return null;
        }
        j74.a(i5);
        return new j74(i5);
    }

    @Override // defpackage.ytf
    default Object b(ja3 ja3Var) {
        wsf size = getSize();
        if (size != null) {
            return size;
        }
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        ViewTreeObserver viewTreeObserver = ((nzc) this).a().getViewTreeObserver();
        i0j i0jVar = new i0j(this, viewTreeObserver, fy1Var);
        viewTreeObserver.addOnPreDrawListener(i0jVar);
        fy1Var.y(new zf1(this, viewTreeObserver, i0jVar, (byte) 4));
        return fy1Var.t();
    }

    default wsf getSize() {
        nzc nzcVar = (nzc) this;
        ViewGroup.LayoutParams layoutParams = nzcVar.a().getLayoutParams();
        s74 s74VarD = d(layoutParams != null ? layoutParams.width : -1, nzcVar.a().getWidth(), nzcVar.a().getPaddingRight() + nzcVar.a().getPaddingLeft());
        if (s74VarD == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = nzcVar.a().getLayoutParams();
        s74 s74VarD2 = d(layoutParams2 != null ? layoutParams2.height : -1, nzcVar.a().getHeight(), nzcVar.a().getPaddingBottom() + nzcVar.a().getPaddingTop());
        if (s74VarD2 == null) {
            return null;
        }
        return new wsf(s74VarD, s74VarD2);
    }
}
