package defpackage;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
public final class as extends ur0 implements x7e, rj5 {
    public boolean A;
    public final ajb q;
    public final f8e t;
    public final gt u;
    public final c1d v;
    public final String w;
    public final Rect x = new Rect();
    public final AutofillId y;
    public final b3a z;

    public as(ajb ajbVar, f8e f8eVar, gt gtVar, c1d c1dVar, String str) {
        this.q = ajbVar;
        this.t = f8eVar;
        this.u = gtVar;
        this.v = c1dVar;
        this.w = str;
        gtVar.setImportantForAutofill(1);
        tr0 tr0VarW = bv3.w(gtVar);
        AutofillId autofillId = tr0VarW != null ? (AutofillId) tr0VarW.a : null;
        if (autofillId == null) {
            throw lra.g("Required value was null.");
        }
        this.y = autofillId;
        this.z = new b3a();
    }

    @Override // defpackage.rj5
    public final void a(lk5 lk5Var, lk5 lk5Var2) {
        ci7 ci7VarS;
        w7e w7eVarX;
        ci7 ci7VarS2;
        w7e w7eVarX2;
        gt gtVar = this.u;
        ajb ajbVar = this.q;
        if (lk5Var != null && (ci7VarS2 = rn3.S(lk5Var)) != null && (w7eVarX2 = ci7VarS2.x()) != null && qt.I(w7eVarX2)) {
            ajbVar.e(gtVar, ci7VarS2.t);
        }
        if (lk5Var2 == null || (ci7VarS = rn3.S(lk5Var2)) == null || (w7eVarX = ci7VarS.x()) == null || !qt.I(w7eVarX)) {
            return;
        }
        int i = ci7VarS.t;
        c1d c1dVar = this.v;
        ci7 ci7Var = (ci7) c1dVar.a.b(i);
        if (ci7Var == null || ci7Var.y == -4) {
            return;
        }
        px6 px6Var = c1dVar.c;
        int iD = c1dVar.d(ci7Var);
        long[] jArr = (long[]) px6Var.c;
        long j = jArr[iD];
        long j2 = jArr[iD + 1];
        ajbVar.d(gtVar, i, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }

    public final void b(SparseArray sparseArray) {
        w7e w7eVarX;
        gt5 gt5Var;
        gt5 gt5Var2;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValueI = z4.i(sparseArray.get(iKeyAt));
            ci7 ci7Var = (ci7) this.t.c.b(iKeyAt);
            if (ci7Var != null && (w7eVarX = ci7Var.x()) != null) {
                y3a y3aVar = w7eVarX.q;
                Object objG = y3aVar.g(u7e.g);
                if (objG == null) {
                    objG = null;
                }
                k4 k4Var = (k4) objG;
                if (k4Var != null && (gt5Var2 = (gt5) k4Var.b) != null) {
                }
                Object objG2 = y3aVar.g(u7e.h);
                k4 k4Var2 = (k4) (objG2 != null ? objG2 : null);
                if (k4Var2 != null && (gt5Var = (gt5) k4Var2.b) != null) {
                }
            }
        }
    }
}
