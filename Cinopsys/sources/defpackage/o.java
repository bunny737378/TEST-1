package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ o(byte b) {
        this.a = b;
    }

    public static z3b a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = z3b.class.getClassLoader();
        }
        int i = parcel.readInt();
        y3a y3aVar = new y3a(i);
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            if (string != null) {
                Object value = parcel.readValue(classLoader);
                value.getClass();
                y3aVar.m(string, (List) value);
            }
        }
        fk8 fk8Var = y3aVar.f;
        if (fk8Var == null) {
            fk8Var = new fk8(y3aVar);
            y3aVar.f = fk8Var;
        }
        return new z3b(fk8Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return p.t;
                }
                ds.r("superState must be null");
                return null;
            case 1:
                return a(parcel, classLoader);
            default:
                return new uph(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new p[i];
            case 1:
                return new z3b[i];
            default:
                return new uph[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return p.t;
                }
                ds.r("superState must be null");
                return null;
            case 1:
                return a(parcel, null);
            default:
                return new uph(parcel, null);
        }
    }
}
