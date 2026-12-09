package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c4b extends x5g implements Parcelable, dzf, e4a, d5g {
    public static final Parcelable.Creator<c4b> CREATOR = new in3((byte) 3);
    public bzf t;

    public c4b(int i) {
        syf syfVarH = xyf.h();
        bzf bzfVar = new bzf(i, syfVarH.g());
        if (!(syfVarH instanceof u26)) {
            bzfVar.b = new bzf(i, 1L);
        }
        this.t = bzfVar;
    }

    @Override // defpackage.w5g
    public final y5g b() {
        return this.t;
    }

    @Override // defpackage.dzf
    public final fzf c() {
        return ya6.L;
    }

    @Override // defpackage.w5g
    public final y5g d(y5g y5gVar, y5g y5gVar2, y5g y5gVar3) {
        if (((bzf) y5gVar2).c == ((bzf) y5gVar3).c) {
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
        this.t = (bzf) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((bzf) xyf.s(this.t, this)).c;
    }

    public final void i(int i) {
        syf syfVarH;
        bzf bzfVar = (bzf) xyf.g(this.t, this);
        if (bzfVar.c != i) {
            bzf bzfVar2 = this.t;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                ((bzf) xyf.n(bzfVar2, this, syfVarH, bzfVar)).c = i;
            }
            xyf.l(syfVarH, this);
        }
    }

    @Override // defpackage.e4a
    public final void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return bjb.i(((bzf) xyf.g(this.t, this)).c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(h());
    }
}
