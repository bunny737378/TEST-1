package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class a4b extends x5g implements Parcelable, dzf, d5g, e4a {
    public static final Parcelable.Creator<a4b> CREATOR = new ekk((byte) 16);
    public zyf t;

    public a4b(double d) {
        syf syfVarH = xyf.h();
        zyf zyfVar = new zyf(syfVarH.g(), d);
        if (!(syfVarH instanceof u26)) {
            zyfVar.b = new zyf(1L, d);
        }
        this.t = zyfVar;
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
        if (((zyf) y5gVar2).c == ((zyf) y5gVar3).c) {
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
        this.t = (zyf) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return Double.valueOf(h());
    }

    public final double h() {
        return ((zyf) xyf.s(this.t, this)).c;
    }

    public final void i(double d) {
        syf syfVarH;
        zyf zyfVar = (zyf) xyf.g(this.t, this);
        if (zyfVar.c == d) {
            return;
        }
        zyf zyfVar2 = this.t;
        synchronized (xyf.d) {
            syfVarH = xyf.h();
            ((zyf) xyf.n(zyfVar2, this, syfVarH, zyfVar)).c = d;
        }
        xyf.l(syfVarH, this);
    }

    @Override // defpackage.e4a
    public final void setValue(Object obj) {
        i(((Number) obj).doubleValue());
    }

    public final String toString() {
        return "MutableDoubleState(value=" + ((zyf) xyf.g(this.t, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(h());
    }
}
