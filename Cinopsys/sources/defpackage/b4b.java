package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b4b extends x5g implements Parcelable, dzf, e4a, d5g {
    public static final Parcelable.Creator<b4b> CREATOR = new in3(2);
    public azf t;

    public b4b(float f) {
        syf syfVarH = xyf.h();
        azf azfVar = new azf(f, syfVarH.g());
        if (!(syfVarH instanceof u26)) {
            azfVar.b = new azf(f, 1L);
        }
        this.t = azfVar;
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
        if (((azf) y5gVar2).c == ((azf) y5gVar3).c) {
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
        this.t = (azf) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((azf) xyf.s(this.t, this)).c;
    }

    public final void i(float f) {
        syf syfVarH;
        azf azfVar = (azf) xyf.g(this.t, this);
        if (azfVar.c == f) {
            return;
        }
        azf azfVar2 = this.t;
        synchronized (xyf.d) {
            syfVarH = xyf.h();
            ((azf) xyf.n(azfVar2, this, syfVarH, azfVar)).c = f;
        }
        xyf.l(syfVarH, this);
    }

    @Override // defpackage.e4a
    public final void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((azf) xyf.g(this.t, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(h());
    }
}
