package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class jv0 implements Parcelable {
    public static final Parcelable.Creator<jv0> CREATOR = new ekk((byte) 3);
    public final CharSequence A;
    public final int B;
    public final CharSequence C;
    public final ArrayList D;
    public final ArrayList E;
    public final boolean F;
    public final int[] q;
    public final ArrayList t;
    public final int[] u;
    public final int[] v;
    public final int w;
    public final String x;
    public final int y;
    public final int z;

    public jv0(iv0 iv0Var) {
        int size = iv0Var.a.size();
        this.q = new int[size * 6];
        if (!iv0Var.g) {
            ds.r("Not on back stack");
            throw null;
        }
        this.t = new ArrayList(size);
        this.u = new int[size];
        this.v = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            gr5 gr5Var = (gr5) iv0Var.a.get(i2);
            int i3 = i + 1;
            this.q[i] = gr5Var.a;
            ArrayList arrayList = this.t;
            iq5 iq5Var = gr5Var.b;
            arrayList.add(iq5Var != null ? iq5Var.w : null);
            int[] iArr = this.q;
            iArr[i3] = gr5Var.c ? 1 : 0;
            iArr[i + 2] = gr5Var.d;
            iArr[i + 3] = gr5Var.e;
            int i4 = i + 5;
            iArr[i + 4] = gr5Var.f;
            i += 6;
            iArr[i4] = gr5Var.g;
            this.u[i2] = gr5Var.h.ordinal();
            this.v[i2] = gr5Var.i.ordinal();
        }
        this.w = iv0Var.f;
        this.x = iv0Var.h;
        this.y = iv0Var.r;
        this.z = iv0Var.i;
        this.A = iv0Var.j;
        this.B = iv0Var.k;
        this.C = iv0Var.l;
        this.D = iv0Var.m;
        this.E = iv0Var.n;
        this.F = iv0Var.o;
    }

    public final iv0 a(wq5 wq5Var) {
        iv0 iv0Var = new iv0(wq5Var);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.q;
            boolean z = true;
            if (i2 >= iArr.length) {
                break;
            }
            gr5 gr5Var = new gr5();
            int i4 = i2 + 1;
            gr5Var.a = iArr[i2];
            if (wq5.F(2)) {
                Log.v("FragmentManager", "Instantiate " + iv0Var + " op #" + i3 + " base fragment #" + iArr[i4]);
            }
            gr5Var.h = ds7.values()[this.u[i3]];
            gr5Var.i = ds7.values()[this.v[i3]];
            int i5 = i2 + 2;
            if (iArr[i4] == 0) {
                z = false;
            }
            gr5Var.c = z;
            int i6 = iArr[i5];
            gr5Var.d = i6;
            int i7 = iArr[i2 + 3];
            gr5Var.e = i7;
            int i8 = i2 + 5;
            int i9 = iArr[i2 + 4];
            gr5Var.f = i9;
            i2 += 6;
            int i10 = iArr[i8];
            gr5Var.g = i10;
            iv0Var.b = i6;
            iv0Var.c = i7;
            iv0Var.d = i9;
            iv0Var.e = i10;
            iv0Var.c(gr5Var);
            i3++;
        }
        iv0Var.f = this.w;
        iv0Var.h = this.x;
        iv0Var.g = true;
        iv0Var.i = this.z;
        iv0Var.j = this.A;
        iv0Var.k = this.B;
        iv0Var.l = this.C;
        iv0Var.m = this.D;
        iv0Var.n = this.E;
        iv0Var.o = this.F;
        iv0Var.r = this.y;
        while (true) {
            ArrayList arrayList = this.t;
            if (i >= arrayList.size()) {
                iv0Var.d(1);
                return iv0Var;
            }
            String str = (String) arrayList.get(i);
            if (str != null) {
                ((gr5) iv0Var.a.get(i)).b = wq5Var.c.r(str);
            }
            i++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.q);
        parcel.writeStringList(this.t);
        parcel.writeIntArray(this.u);
        parcel.writeIntArray(this.v);
        parcel.writeInt(this.w);
        parcel.writeString(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        TextUtils.writeToParcel(this.A, parcel, 0);
        parcel.writeInt(this.B);
        TextUtils.writeToParcel(this.C, parcel, 0);
        parcel.writeStringList(this.D);
        parcel.writeStringList(this.E);
        parcel.writeInt(this.F ? 1 : 0);
    }

    public jv0(Parcel parcel) {
        this.q = parcel.createIntArray();
        this.t = parcel.createStringArrayList();
        this.u = parcel.createIntArray();
        this.v = parcel.createIntArray();
        this.w = parcel.readInt();
        this.x = parcel.readString();
        this.y = parcel.readInt();
        this.z = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.A = (CharSequence) creator.createFromParcel(parcel);
        this.B = parcel.readInt();
        this.C = (CharSequence) creator.createFromParcel(parcel);
        this.D = parcel.createStringArrayList();
        this.E = parcel.createStringArrayList();
        this.F = parcel.readInt() != 0;
    }
}
