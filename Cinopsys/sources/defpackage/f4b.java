package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class f4b extends x5g implements Parcelable, dzf {
    public static final Parcelable.Creator<f4b> CREATOR = new e4b(0);
    public final fzf t;
    public ezf u;

    public f4b(Object obj, fzf fzfVar) {
        this.t = fzfVar;
        syf syfVarH = xyf.h();
        ezf ezfVar = new ezf(syfVarH.g(), obj);
        if (!(syfVarH instanceof u26)) {
            ezfVar.b = new ezf(1L, obj);
        }
        this.u = ezfVar;
    }

    @Override // defpackage.w5g
    public final y5g b() {
        return this.u;
    }

    @Override // defpackage.dzf
    public final fzf c() {
        return this.t;
    }

    @Override // defpackage.w5g
    public final y5g d(y5g y5gVar, y5g y5gVar2, y5g y5gVar3) {
        if (this.t.k(((ezf) y5gVar2).c, ((ezf) y5gVar3).c)) {
            return y5gVar2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.w5g
    public final void f(y5g y5gVar) {
        this.u = (ezf) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return ((ezf) xyf.s(this.u, this)).c;
    }

    @Override // defpackage.e4a
    public final void setValue(Object obj) {
        syf syfVarH;
        ezf ezfVar = (ezf) xyf.g(this.u, this);
        if (this.t.k(ezfVar.c, obj)) {
            return;
        }
        ezf ezfVar2 = this.u;
        synchronized (xyf.d) {
            syfVarH = xyf.h();
            ((ezf) xyf.n(ezfVar2, this, syfVarH, ezfVar)).c = obj;
        }
        xyf.l(syfVarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((ezf) xyf.g(this.u, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        pp6 pp6Var = pp6.H;
        fzf fzfVar = this.t;
        if (e77.i(fzfVar, pp6Var)) {
            i2 = 0;
        } else if (e77.i(fzfVar, ya6.L)) {
            i2 = 1;
        } else {
            if (!e77.i(fzfVar, xe8.W)) {
                ds.r("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
