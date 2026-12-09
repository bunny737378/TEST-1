package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class jzf implements Parcelable.ClassLoaderCreator {
    public static kzf a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = jzf.class.getClassLoader();
        }
        int i = parcel.readInt();
        hyd hydVar = new hyd((Object) parcel, (Object) classLoader, (byte) 14);
        if (i == 0) {
            return new kzf();
        }
        meb mebVarM = evf.t.m();
        for (int i2 = 0; i2 < i; i2++) {
            mebVarM.add(hydVar.j(Integer.valueOf(i2)));
        }
        return new kzf(mebVarM.f());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new kzf[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
