package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class wjd extends RuntimeException {
    public wjd(String str, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int iDataSize = parcel.dataSize();
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
        cg5.w(iDataPosition, str, " Parcel: pos=", " size=", sb);
        sb.append(iDataSize);
        super(sb.toString());
    }
}
