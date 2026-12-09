package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class esk extends qhk implements jsk {
    public final int J(int i, String str, String str2) {
        Parcel parcelF = f();
        parcelF.writeInt(i);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        Parcel parcelG = g(parcelF, 1);
        int i2 = parcelG.readInt();
        parcelG.recycle();
        return i2;
    }

    public final Bundle K(String str, String str2, Bundle bundle) {
        Parcel parcelF = f();
        parcelF.writeInt(9);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        int i = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        Parcel parcelG = g(parcelF, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle2;
    }

    public final Bundle L(String str, String str2, Bundle bundle) {
        Parcel parcelF = f();
        parcelF.writeInt(9);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        int i = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        Parcel parcelG = g(parcelF, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle2;
    }

    public final Bundle M(String str, String str2, String str3) {
        Parcel parcelF = f();
        parcelF.writeInt(3);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        parcelF.writeString(str3);
        parcelF.writeString(null);
        Parcel parcelG = g(parcelF, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle;
    }

    public final Bundle N(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelF = f();
        parcelF.writeInt(i);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        parcelF.writeString(str3);
        parcelF.writeString(null);
        int i2 = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        Parcel parcelG = g(parcelF, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle2;
    }

    public final Bundle O(String str, String str2, String str3) {
        Parcel parcelF = f();
        parcelF.writeInt(3);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        parcelF.writeString(str3);
        Parcel parcelG = g(parcelF, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle;
    }

    public final Bundle P(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelF = f();
        parcelF.writeInt(i);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        parcelF.writeString(str3);
        int i2 = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        Parcel parcelG = g(parcelF, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle2;
    }

    public final Bundle Q(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelF = f();
        parcelF.writeInt(i);
        parcelF.writeString(str);
        parcelF.writeString(str2);
        int i2 = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        parcelF.writeInt(1);
        bundle2.writeToParcel(parcelF, 0);
        Parcel parcelG = g(parcelF, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) ssk.a(parcelG);
        parcelG.recycle();
        return bundle3;
    }

    public final void R(String str, Bundle bundle, uuk uukVar) {
        Parcel parcelF = f();
        parcelF.writeInt(18);
        parcelF.writeString(str);
        int i = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        parcelF.writeStrongBinder(uukVar);
        H(parcelF, 1301);
    }

    public final void S(String str, Bundle bundle, yuk yukVar) {
        Parcel parcelF = f();
        parcelF.writeInt(25);
        parcelF.writeString(str);
        int i = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        parcelF.writeStrongBinder(yukVar);
        I(parcelF, 2101);
    }

    public final void T(String str, Bundle bundle, bvk bvkVar) {
        Parcel parcelF = f();
        parcelF.writeInt(12);
        parcelF.writeString(str);
        int i = ssk.a;
        parcelF.writeInt(1);
        bundle.writeToParcel(parcelF, 0);
        parcelF.writeStrongBinder(bvkVar);
        H(parcelF, 1201);
    }
}
