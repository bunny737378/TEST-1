package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xq5 implements Parcelable {
    public static final Parcelable.Creator<xq5> CREATOR = new ekk((byte) 11);
    public ArrayList q;
    public ArrayList t;
    public jv0[] u;
    public int v;
    public String w = null;
    public ArrayList x = new ArrayList();
    public ArrayList y = new ArrayList();
    public ArrayList z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.q);
        parcel.writeStringList(this.t);
        parcel.writeTypedArray(this.u, i);
        parcel.writeInt(this.v);
        parcel.writeString(this.w);
        parcel.writeStringList(this.x);
        parcel.writeTypedList(this.y);
        parcel.writeTypedList(this.z);
    }
}
