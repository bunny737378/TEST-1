package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fz implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hzi t;

    public /* synthetic */ fz(hzi hziVar, byte b) {
        this.q = b;
        this.t = hziVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        hzi hziVar = this.t;
        switch (b) {
            case 0:
                kz.o(hziVar);
                return woiVar;
            case 1:
                hziVar.R.D();
                return woiVar;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                hziVar.T.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                hzi.p(hziVar);
                return woiVar;
            case 4:
                hziVar.a0.j(hziVar.T);
                return woiVar;
            default:
                hziVar.W.j(hziVar.T);
                return woiVar;
        }
    }
}
