package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e4b implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ e4b(byte b) {
        this.a = b;
    }

    public static f4b a(Parcel parcel, ClassLoader classLoader) {
        fzf fzfVar;
        if (classLoader == null) {
            classLoader = e4b.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            fzfVar = pp6.H;
        } else if (i == 1) {
            fzfVar = ya6.L;
        } else {
            if (i != 2) {
                ds.r(tb2.k(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            fzfVar = xe8.W;
        }
        return new f4b(value, fzfVar);
    }

    public static qzf b(Parcel parcel, ClassLoader classLoader) {
        qzf qzfVar = new qzf();
        if (classLoader == null) {
            classLoader = qzf.class.getClassLoader();
        }
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            qzfVar.add(parcel.readValue(classLoader));
        }
        return qzfVar;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            default:
                return b(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f4b[i];
            default:
                return new qzf[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            default:
                return b(parcel, null);
        }
    }
}
