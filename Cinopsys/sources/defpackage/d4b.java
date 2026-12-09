package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d4b extends x5g implements Parcelable, dzf, e4a, d5g {
    public static final Parcelable.Creator<d4b> CREATOR = new in3((byte) 4);
    public czf t;

    public d4b(long j) {
        syf syfVarH = xyf.h();
        czf czfVar = new czf(syfVarH.g(), j);
        if (!(syfVarH instanceof u26)) {
            czfVar.b = new czf(1L, j);
        }
        this.t = czfVar;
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
        if (((czf) y5gVar2).c == ((czf) y5gVar3).c) {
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
        this.t = (czf) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return Long.valueOf(h());
    }

    public final long h() {
        return ((czf) xyf.s(this.t, this)).c;
    }

    public final void i(long j) {
        syf syfVarH;
        czf czfVar = (czf) xyf.g(this.t, this);
        if (czfVar.c != j) {
            czf czfVar2 = this.t;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                ((czf) xyf.n(czfVar2, this, syfVarH, czfVar)).c = j;
            }
            xyf.l(syfVarH, this);
        }
    }

    @Override // defpackage.e4a
    public final void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((czf) xyf.g(this.t, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(h());
    }
}
