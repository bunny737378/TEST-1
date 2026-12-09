package defpackage;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hz implements wa9 {
    public final /* synthetic */ hzi a;
    public final /* synthetic */ ci7 b;

    public hz(hzi hziVar, ci7 ci7Var) {
        this.a = hziVar;
        this.b = ci7Var;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        hzi hziVar = this.a;
        ViewGroup.LayoutParams layoutParams = hziVar.getLayoutParams();
        layoutParams.getClass();
        hziVar.measure(0, kz.m(0, i, layoutParams.height));
        return hziVar.getMeasuredWidth();
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        hzi hziVar = this.a;
        int childCount = hziVar.getChildCount();
        np4 np4Var = np4.q;
        if (childCount == 0) {
            return ab9Var.a0(g63.j(j), g63.i(j), np4Var, new mh((byte) 22));
        }
        if (g63.j(j) != 0) {
            hziVar.getChildAt(0).setMinimumWidth(g63.j(j));
        }
        if (g63.i(j) != 0) {
            hziVar.getChildAt(0).setMinimumHeight(g63.i(j));
        }
        int iJ = g63.j(j);
        int iH = g63.h(j);
        ViewGroup.LayoutParams layoutParams = hziVar.getLayoutParams();
        layoutParams.getClass();
        int iM = kz.m(iJ, iH, layoutParams.width);
        int i = g63.i(j);
        int iG = g63.g(j);
        ViewGroup.LayoutParams layoutParams2 = hziVar.getLayoutParams();
        layoutParams2.getClass();
        hziVar.measure(iM, kz.m(i, iG, layoutParams2.height));
        return ab9Var.a0(hziVar.getMeasuredWidth(), hziVar.getMeasuredHeight(), np4Var, new dz(hziVar, this.b, (byte) 2));
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        hzi hziVar = this.a;
        ViewGroup.LayoutParams layoutParams = hziVar.getLayoutParams();
        layoutParams.getClass();
        hziVar.measure(0, kz.m(0, i, layoutParams.height));
        return hziVar.getMeasuredWidth();
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        hzi hziVar = this.a;
        ViewGroup.LayoutParams layoutParams = hziVar.getLayoutParams();
        layoutParams.getClass();
        hziVar.measure(kz.m(0, i, layoutParams.width), 0);
        return hziVar.getMeasuredHeight();
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        hzi hziVar = this.a;
        ViewGroup.LayoutParams layoutParams = hziVar.getLayoutParams();
        layoutParams.getClass();
        hziVar.measure(kz.m(0, i, layoutParams.width), 0);
        return hziVar.getMeasuredHeight();
    }
}
