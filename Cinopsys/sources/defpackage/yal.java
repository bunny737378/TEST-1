package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class yal extends k3 {
    public static final Parcelable.Creator<yal> CREATOR = new wik((byte) 27);
    public final ArrayList q;

    public yal(ArrayList arrayList) {
        this.q = arrayList;
    }

    public static yal d(g2l... g2lVarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(g2lVarArr[0].q));
        return new yal(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        ArrayList arrayList = this.q;
        if (arrayList != null) {
            int iR1 = bn1.r0(parcel, 1);
            int size = arrayList.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(((Integer) arrayList.get(i2)).intValue());
            }
            bn1.s0(parcel, iR1);
        }
        bn1.s0(parcel, iR0);
    }
}
