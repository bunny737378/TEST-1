package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class hzi extends kz {
    public final View T;
    public final s8a U;
    public gkd V;
    public gt5 W;
    public gt5 a0;
    public gt5 b0;

    public hzi(Context context, gt5 gt5Var, su5 su5Var, hkd hkdVar, int i, t0b t0bVar) {
        View view = (View) gt5Var.j(context);
        s8a s8aVar = new s8a();
        super(context, su5Var, i, s8aVar, view, t0bVar);
        this.T = view;
        this.U = s8aVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objE = hkdVar != null ? hkdVar.e(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objE instanceof SparseArray ? (SparseArray) objE : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (hkdVar != null) {
            setSavableRegistryEntry(hkdVar.a(new fz(this, (byte) 2), strValueOf));
        }
        mh mhVar = wpa.a;
        this.W = mhVar;
        this.a0 = mhVar;
        this.b0 = mhVar;
    }

    public static final void p(hzi hziVar) {
        hziVar.b0.j(hziVar.T);
        hziVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(gkd gkdVar) {
        gkd gkdVar2 = this.V;
        if (gkdVar2 != null) {
            ((fsc) gkdVar2).t();
        }
        this.V = gkdVar;
    }

    public final s8a getDispatcher() {
        return this.U;
    }

    public final gt5 getReleaseBlock() {
        return this.b0;
    }

    public final gt5 getResetBlock() {
        return this.a0;
    }

    public /* bridge */ /* synthetic */ o0 getSubCompositionView() {
        return null;
    }

    public final gt5 getUpdateBlock() {
        return this.W;
    }

    public final void setReleaseBlock(gt5 gt5Var) {
        this.b0 = gt5Var;
        setRelease(new fz(this, (byte) 3));
    }

    public final void setResetBlock(gt5 gt5Var) {
        this.a0 = gt5Var;
        setReset(new fz(this, (byte) 4));
    }

    public final void setUpdateBlock(gt5 gt5Var) {
        this.W = gt5Var;
        setUpdate(new fz(this, (byte) 5));
    }

    public View getViewRoot() {
        return this;
    }
}
